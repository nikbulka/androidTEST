#!/usr/bin/env python3
"""Download the three published shield illustrations without exposing credentials."""
import json
from pathlib import Path
import struct
import urllib.parse
import urllib.request

from code_connect import token_from_local_env

ROOT = Path(__file__).resolve().parents[1]
FILE_KEY = "5HW8rx9QIgAseR8ayXZcN7"
STATES = {"ok": "60858:5219", "warning": "60858:5224", "error": "60858:5228"}


def main():
    token = token_from_local_env()
    if not token:
        raise SystemExit("Set FIGMA_ACCESS_TOKEN in .env.local")
    query = urllib.parse.urlencode({
        "ids": ",".join(STATES.values()),
        "format": "png",
        "scale": "1",
        "use_absolute_bounds": "true",
    })
    request = urllib.request.Request(
        f"https://api.figma.com/v1/images/{FILE_KEY}?{query}",
        headers={"X-Figma-Token": token},
    )
    with urllib.request.urlopen(request, timeout=60) as response:
        exports = json.load(response)
    if exports.get("err"):
        raise SystemExit("Figma image export failed; no resources updated")
    downloaded = {}
    for state, node_id in STATES.items():
        url = exports.get("images", {}).get(node_id)
        if not url:
            raise SystemExit(f"No image returned for {state}; no resources updated")
        with urllib.request.urlopen(url, timeout=60) as response:
            data = response.read()
        if data[:8] != b"\x89PNG\r\n\x1a\n" or struct.unpack(">II", data[16:24]) != (248, 276):
            raise SystemExit(f"Unexpected image format or dimensions for {state}")
        downloaded[state] = data
    for state, data in downloaded.items():
        for directory in ("design/assets/main_shield", "app/src/main/res/drawable-nodpi"):
            destination = ROOT / directory / f"main_shield_{state}.png"
            destination.parent.mkdir(parents=True, exist_ok=True)
            destination.write_bytes(data)
        print(f"Exported {state}: 248x276, {len(data)} bytes")


if __name__ == "__main__":
    main()
