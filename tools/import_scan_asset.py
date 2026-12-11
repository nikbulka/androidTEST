#!/usr/bin/env python3
"""Preserve the Figma scan screen's original 40 dp glyph as a VectorDrawable."""
from pathlib import Path
import xml.etree.ElementTree as ET
ROOT = Path(__file__).resolve().parents[1]
A = "http://schemas.android.com/apk/res/android"
S = "http://www.w3.org/2000/svg"
ET.register_namespace("android", A)
source = ROOT / "design/assets/scan/scan_refresh.svg"
svg = ET.parse(source).getroot()
assert svg.tag == f"{{{S}}}svg"
assert svg.attrib["width"] == svg.attrib["height"] == "40"
assert svg.attrib["viewBox"] == "0 0 40 40" and svg.attrib["fill"] == "none"
assert len(svg) == 1 and svg[0].tag == f"{{{S}}}g"
assert set(svg[0].attrib) == {"id"}
paths = list(svg[0])
assert paths and all(p.tag == f"{{{S}}}path" for p in paths)
vector = ET.Element("vector", {
    f"{{{A}}}width": "40dp", f"{{{A}}}height": "40dp",
    f"{{{A}}}viewportWidth": "40", f"{{{A}}}viewportHeight": "40",
})
for path in paths:
    assert set(path.attrib) == {"d", "id", "stroke", "stroke-width", "stroke-linecap", "stroke-linejoin"}
    ET.SubElement(vector, "path", {
        f"{{{A}}}pathData": path.attrib["d"],
        f"{{{A}}}strokeColor": path.attrib["stroke"],
        f"{{{A}}}strokeWidth": path.attrib["stroke-width"],
        f"{{{A}}}strokeLineCap": path.attrib["stroke-linecap"],
        f"{{{A}}}strokeLineJoin": path.attrib["stroke-linejoin"],
    })
ET.indent(vector)
destination = ROOT / "app/src/main/res/drawable/scan_refresh.xml"
destination.write_text('<?xml version="1.0" encoding="utf-8"?>\n'
    '<!-- Imported from design/assets/scan/scan_refresh.svg; original geometry preserved. -->\n'
    + ET.tostring(vector, encoding="unicode") + "\n")
print("Imported original 40 dp scan glyph:", len(paths), "paths")
