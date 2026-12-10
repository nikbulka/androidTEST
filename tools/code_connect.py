#!/usr/bin/env python3
"""Parse, validate or publish Compose component mappings. Credentials stay local."""
import argparse
import json
import os
from pathlib import Path
import subprocess
import sys
import tempfile

ROOT = Path(__file__).resolve().parents[1]


def token_from_local_env():
    token = os.environ.get("FIGMA_ACCESS_TOKEN", "").strip()
    path = ROOT / ".env.local"
    if not token and path.exists():
        for line in path.read_text().splitlines():
            key, separator, value = line.partition("=")
            if separator and key.strip() == "FIGMA_ACCESS_TOKEN":
                return value.strip().strip('"').strip("'")
    return token


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("action", choices=("parse", "check", "publish"), nargs="?", default="check")
    parser.add_argument("--file", action="append", dest="files", help="Template basename; repeat to select specific mappings")
    args = parser.parse_args()
    templates = sorted((ROOT / "figma").glob("*.figma.ts"))
    if args.files:
        requested = set(args.files)
        templates = [path for path in templates if path.name in requested]
        if {path.name for path in templates} != requested:
            print("Unknown template. Use a basename from figma/*.figma.ts.")
            return 2
    package = ROOT / "figma/node_modules/@figma/code-connect"
    if not (package / "package.json").exists():
        print("Install tooling first: npm --prefix figma ci")
        return 2
    metadata = json.loads((package / "package.json").read_text())
    executable = metadata["bin"]
    if isinstance(executable, dict):
        executable = executable["figma"]

    token = token_from_local_env()
    if args.action != "parse" and not token:
        print("Set FIGMA_ACCESS_TOKEN in .env.local; do not send it in chat.")
        return 2
    environment = os.environ.copy()
    environment["npm_config_cache"] = "/private/tmp/android-ai-figma-npm-cache"
    if args.action != "parse":
        environment["FIGMA_ACCESS_TOKEN"] = token
    else:
        environment.pop("FIGMA_ACCESS_TOKEN", None)

    command = [
        "npx", "--yes", "--package=node@22.23.5", "--", "node",
        str(package / executable), "connect",
        "parse" if args.action == "parse" else "publish",
        "--config", str(ROOT / "figma.config.json"),
        "--file", *[str(path) for path in templates],
        "--skip-update-check",
    ]
    if args.action == "check":
        command.append("--dry-run")

    with tempfile.TemporaryDirectory(prefix="android-ai-code-connect-", dir="/private/tmp") as scratch:
        parsed = Path(scratch) / "parsed.json"
        if args.action == "parse":
            command.extend(["--outFile", str(parsed)])
        result = subprocess.run(
            command, cwd=ROOT, env=environment,
            stdout=subprocess.PIPE, stderr=subprocess.STDOUT,
            text=True, timeout=180,
        )
        output = result.stdout.replace(token, "[REDACTED]") if token else result.stdout
        print(output)
        if result.returncode == 0 and args.action == "parse":
            documents = json.loads(parsed.read_text())
            print("Parsed documents:", len(documents))
            for doc in documents:
                print(json.dumps({key: doc.get(key) for key in
                                  ("figmaNode", "label", "language", "component", "source")}))
        return result.returncode


if __name__ == "__main__":
    try:
        sys.exit(main())
    except subprocess.TimeoutExpired:
        print("CLI timed out. Check remote state before retrying a publication.")
        sys.exit(3)
