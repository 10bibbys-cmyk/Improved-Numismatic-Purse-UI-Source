#!/usr/bin/env python3
"""Validate the public source snapshot. No network or Minecraft runtime needed."""
from pathlib import Path
import json
import re
import sys
import xml.etree.ElementTree as ET

root = Path(__file__).resolve().parents[1]
errors = []
def require(test, message):
    if not test:
        errors.append(message)

def read_json(path):
    try:
        return json.loads(path.read_text(encoding="utf-8"))
    except (OSError, ValueError) as exc:
        errors.append(f"{path}: {exc}")
        return {}

metadata = read_json(root / "src/main/resources/fabric.mod.json")
require(metadata.get("id") == "improved_numismatic_purse_ui", "Wrong mod ID")
require(metadata.get("environment") == "client", "Addon must be client-side")
require(metadata.get("version") == "1.0.1.1", "Wrong stable release version")
deps = metadata.get("depends", {})
require(deps.get("minecraft") == "1.20.1", "Minecraft target must be 1.20.1")
require(deps.get("numismatic-overhaul") == "0.2.18+1.20", "Wrong Numismatic Overhaul dependency")
require(deps.get("owo") == "0.11.2+1.20", "Wrong owo-lib dependency")
require("improved_numismatic_purse_ui.mixins.json" in metadata.get("mixins", []), "Missing Mixin configuration")

gradle = (root / "build.gradle").read_text(encoding="utf-8")
m = re.search(r"(?m)^\s*version\s*=\s*['\"]([^'\"]+)['\"]", gradle)
require(m is not None and m.group(1) == metadata.get("version"),
        "Gradle version and Fabric metadata mismatch")

mixin = read_json(root / "src/main/resources/improved_numismatic_purse_ui.mixins.json")
require("PurseLayerElementMixin" in mixin.get("client", []), "Missing client purse Mixin")
require(not mixin.get("mixins") and not mixin.get("server"), "Unexpected common/server Mixins")

java_file = root / "src/main/java/com/improvednumismaticpurseui/mixin/PurseLayerElementMixin.java"
require(java_file.is_file(), "Missing purse Mixin implementation")
if java_file.is_file():
    source = java_file.read_text(encoding="utf-8")
    for symbol in ("PurseLayerElement.class", "ScreenEvents.AfterRender",
                   "CurrencyResolver.splitValues", "inpu$lastBalance", "WeakReference"):
        require(symbol in source, f"Missing expected implementation: {symbol}")

xml_path = root / "src/main/resources/assets/improved_numismatic_purse_ui/owo_ui/purse.xml"
try:
    layout = ET.parse(xml_path).getroot()
    ids = {v.attrib["id"] for v in layout.iter() if "id" in v.attrib}
    for name in ("available-gold-count", "available-silver-count", "available-bronze-count",
                 "gold-increment", "gold-decrement", "silver-increment", "silver-decrement",
                 "bronze-increment", "bronze-decrement", "extract-button"):
        require(name in ids, f"Missing purse XML control: {name}")
except (OSError, ET.ParseError) as exc:
    errors.append(f"Invalid purse XML: {exc}")

for name in ("README.md", "LICENSE", "NOTICE.md", "BUILDING.md", "CHANGELOG.md"):
    require((root / name).is_file(), f"Missing public documentation: {name}")
for bad in root.rglob("*.class"):
    if "build" not in bad.parts and ".gradle" not in bad.parts:
        errors.append(f"Committed compiled class: {bad}")

if errors:
    for e in errors:
        print("ERROR:", e)
    sys.exit(1)
print("Public 1.0.1.1 source snapshot validation: PASS")
