#!/usr/bin/env python3
"""Import the original two-colour 40 dp card avatar SVGs without changing paths."""
import argparse
from pathlib import Path
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]
ANDROID = "http://schemas.android.com/apk/res/android"
ET.register_namespace("android", ANDROID)

def converted(source):
    root = ET.parse(source).getroot()
    assert root.attrib["viewBox"] == "0 0 40 40"
    vector = ET.Element("vector", {f"{{{ANDROID}}}width": "40dp", f"{{{ANDROID}}}height": "40dp",
                                  f"{{{ANDROID}}}viewportWidth": "40", f"{{{ANDROID}}}viewportHeight": "40"})
    for node in root.iter():
        kind = node.tag.split("}")[-1]
        assert "transform" not in node.attrib
        if kind in ("svg", "g"):
            continue
        if kind == "rect":
            assert {k: v for k, v in node.attrib.items() if k != "fill"} == {"width": "40", "height": "40", "rx": "20"}
            data = "M0,20 A20,20 0,1 0,40 20 A20,20 0,1 0,0 20 Z"
        else:
            assert kind == "path"
            data = node.attrib["d"]
        ET.SubElement(vector, "path", {f"{{{ANDROID}}}pathData": data,
                                      f"{{{ANDROID}}}fillColor": node.attrib["fill"],
                                      f"{{{ANDROID}}}fillType": "evenOdd" if node.attrib.get("fill-rule") == "evenodd" else "nonZero"})
    ET.indent(vector)
    return '<?xml version="1.0" encoding="utf-8"?>\n<!-- Original card SVG geometry; Compose supplies semantic colours at runtime. -->\n' + ET.tostring(vector, encoding="unicode") + "\n"

def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--check", action="store_true")
    args = parser.parse_args()
    for name in ("avatar", "check"):
        result = converted(ROOT / f"design/assets/cards/{name}.svg")
        target = ROOT / f"app/src/main/res/drawable/card_avatar_{name}.xml"
        if args.check:
            assert target.read_text() == result, target
        else:
            target.write_text(result)
    print("Verified card avatar geometry" if args.check else "Imported card avatar geometry")

if __name__ == "__main__":
    main()
