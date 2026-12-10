#!/usr/bin/env python3
"""Import the downloaded home-story assets and preserve the logo's SVG path."""
from pathlib import Path
import struct
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "design/assets/home"
ANDROID = "http://schemas.android.com/apk/res/android"
SVG = "http://www.w3.org/2000/svg"
ET.register_namespace("android", ANDROID)

for name in ("story_subscription", "story_discount", "story_license", "story_subscription_alt"):
    data = (SOURCE / f"{name}.png").read_bytes()
    assert data[:8] == bytes.fromhex("89504e470d0a1a0a")
    assert all(value > 0 for value in struct.unpack(">II", data[16:24]))
    (ROOT / f"app/src/main/res/drawable-nodpi/{name}.png").write_bytes(data)

svg = ET.parse(SOURCE / "drweb_logo.svg").getroot()
assert len(svg) == 1 and svg[0].tag == f"{{{SVG}}}path"
path = svg[0]
assert path.attrib["fill"] == "white" and path.attrib["fill-rule"] == "evenodd"
width, height = svg.attrib["width"], svg.attrib["height"]
assert svg.attrib["viewBox"] == f"0 0 {width} {height}"
vector = ET.Element("vector", {
    f"{{{ANDROID}}}width": f"{width}dp", f"{{{ANDROID}}}height": f"{height}dp",
    f"{{{ANDROID}}}viewportWidth": width, f"{{{ANDROID}}}viewportHeight": height,
})
ET.SubElement(vector, "path", {
    f"{{{ANDROID}}}pathData": path.attrib["d"],
    f"{{{ANDROID}}}fillColor": "#FFFFFF", f"{{{ANDROID}}}fillType": "evenOdd",
})
ET.indent(vector)
destination = ROOT / "app/src/main/res/drawable/drweb_logo.xml"
destination.write_text(
    '<?xml version="1.0" encoding="utf-8"?>\n'
    '<!-- Imported from design/assets/home/drweb_logo.svg; original path preserved. -->\n'
    + ET.tostring(vector, encoding="unicode") + "\n"
)
print("Imported four story images and the original Dr.Web logo.")
