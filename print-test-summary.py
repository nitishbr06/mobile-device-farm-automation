
import xml.etree.ElementTree as ET
from pathlib import Path
import re

report = (
        Path(__file__).resolve().parent
        / "target/surefire-reports/TEST-TestSuite.xml"
)
if not report.exists():
    raise SystemExit("ERROR: Maven test report not found.")

root = ET.parse(report).getroot()

tests = int(root.attrib.get("tests", 0))
failures = int(root.attrib.get("failures", 0))
errors = int(root.attrib.get("errors", 0))
skipped = int(root.attrib.get("skipped", 0))
duration = float(root.attrib.get("time", 0))

passed = tests - failures - errors - skipped

device_details = {
    "SM-A066B": {
        "model": "Samsung Galaxy A06",
        "android": "16"
    },
    "Google Pixel 8": {
        "model": "Google Pixel 8",
        "android": "14.0"
    },
    "Google Pixel 7": {
        "model": "Google Pixel 7",
        "android": "13.0"
    },
    "Samsung Galaxy S23": {
        "model": "Samsung Galaxy S23",
        "android": "13.0"
    },
    "Google Pixel 9": {
        "model": "Google Pixel 9",
        "android": "15.0"
    }
}

devices = {}

# Extract device execution results from TestNG XML
for case in root.findall(".//testcase"):

    if "DeviceAwareHomePageTest" not in case.attrib.get("classname", ""):
        continue

    output = case.find("system-out")

    if output is None or not output.text:
        continue

    match = re.search(
        r"PARALLEL CHECK\s*\|\s*Device:\s*(.*?)\s*\|\s*Type:\s*(.*?)\s*\|",
        output.text
    )

    if not match:
        continue

    device_name = match.group(1).strip()
    device_type = match.group(2).strip()

    device = devices.setdefault(device_name, {
        "type": device_type,
        "passed": 0,
        "failed": 0,
        "skipped": 0
    })

    if case.find("failure") is not None or case.find("error") is not None:
        device["failed"] += 1
    elif case.find("skipped") is not None:
        device["skipped"] += 1
    else:
        device["passed"] += 1

if failures > 0 or errors > 0:
    status = "FAILED"
elif skipped > 0:
    status = "SUCCESS WITH SKIPS"
else:
    status = "SUCCESS"
# Print overall test summary
print()
print("=" * 62)
print("             MOBILE DEVICE FARM - TEST SUMMARY")
print("=" * 62)

print(f"  Total Tests       : {tests}")
print(f"  Passed            : {passed}")
print(f"  Failed            : {failures}")
print(f"  Errors            : {errors}")
print(f"  Skipped           : {skipped}")

# Print device coverage
print("-" * 62)
print("  DEVICE EXECUTION COVERAGE")
print("-" * 62)

for name, details in devices.items():

    info = device_details.get(name, {})

    model = info.get("model", name)
    android = info.get("android", "Not specified")

    execution = (
        "Local" if details["type"] == "LOCAL"
        else "BrowserStack" if details["type"] == "BROWSERSTACK"
        else details["type"]
    )

    print(f"  Device            : {model}")
    print(f"  Device ID         : {name}")
    print(f"  Execution Type    : {execution}")
    print(f"  Android Version   : {android}")
    print(f"  Passed            : {details['passed']}")
    print(f"  Failed            : {details['failed']}")
    print(f"  Skipped           : {details['skipped']}")
    print("-" * 62)

# Final execution details
print(f"  Execution Time    : {duration:.2f} seconds")
print(f"  Build Status      : {status}")
print("=" * 62)
print()
