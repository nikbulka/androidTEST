#!/usr/bin/env python3
"""Read Chips through Code Connect CLI; never publish or print credentials."""
import json
import os
from pathlib import Path
import subprocess
import sys
import tempfile

ROOT = Path(__file__).resolve().parents[1]
NODE_URL = "https://www.figma.com/design/5HW8rx9QIgAseR8ayXZcN7/Android-Ui-Kit?node-id=60305-14358"


def main():
    token = os.environ.get("FIGMA_ACCESS_TOKEN", "").strip()
    local_env = ROOT / ".env.local"
    if not token and local_env.exists():
        for line in local_env.read_text().splitlines():
            key, separator, value = line.partition("=")
            if separator and key.strip() == "FIGMA_ACCESS_TOKEN":
                token = value.strip().strip('"').strip("'")
                break
    if not token:
        print("CLI authorization missing: set FIGMA_ACCESS_TOKEN in .env.local.")
        print("Do not send the token in chat.")
        return 2

    environment = os.environ.copy()
    environment["FIGMA_ACCESS_TOKEN"] = token
    environment["npm_config_cache"] = "/private/tmp/android-ai-figma-npm-cache"
    with tempfile.TemporaryDirectory(prefix="android-ai-code-connect-", dir="/private/tmp") as scratch:
        directory = Path(scratch)
        config = directory / "figma.config.json"
        config.write_text(json.dumps({
            "codeConnect": {"label": "Compose", "language": "kotlin", "include": ["*.figma.ts"]}
        }))
        command = [
            "npx", "--yes", "--package=node@22.23.5",
            "--package=@figma/code-connect@2.2.0", "--",
            "figma", "connect", "create", NODE_URL,
            "--config", str(config), "--outDir", scratch,
            "--skip-update-check",
        ]
        # Credentials stay in the subprocess environment, never command arguments.
        result = subprocess.run(
            command, cwd=scratch, env=environment,
            stdout=subprocess.PIPE, stderr=subprocess.STDOUT,
            text=True, timeout=180,
        )
        print(result.stdout.replace(token, "[REDACTED]"))
        if result.returncode == 0:
            print("CLI read succeeded. Temporary boilerplate was removed.")
            print("No Code Connect mappings were published; publish permission remains untested.")
        return result.returncode


if __name__ == "__main__":
    try:
        sys.exit(main())
    except subprocess.TimeoutExpired:
        print("Code Connect CLI timed out; no publication was attempted.")
        sys.exit(3)
