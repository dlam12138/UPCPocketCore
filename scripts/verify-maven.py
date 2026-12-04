#!/usr/bin/env python3
"""Check ten publications and write a portable checksum manifest."""
import hashlib
import sys
import xml.etree.ElementTree as ET
from pathlib import Path
from zipfile import ZipFile

root = Path(sys.argv[1]).resolve()
version = Path("VERSION").read_text(encoding="utf-8").strip()
license_bytes = Path("LICENSE").read_bytes()
group = "io.github.dlam12138.upcpocket"
repo = root / "maven" / Path(*group.split("."))
ns = {"p": "http://maven.apache.org/POM/4.0.0"}
for module in ("classroom", "schedule"):
    for suffix in ("", "-jvm", "-iosarm64", "-iossimulatorarm64", "-iosx64"):
        name = module + suffix
        prefix = repo / name / version / f"{name}-{version}"
        def artifact(extension):
            path = Path(str(prefix) + extension)
            if not path.is_file():
                raise SystemExit(f"Missing {path}")
            return path
        pom = ET.parse(artifact(".pom")).getroot()
        expected = {"groupId": group, "artifactId": name, "version": version,
                    "licenses/license/name": "MIT License",
                    "licenses/license/url": "https://opensource.org/license/mit"}
        for field, value in expected.items():
            query = "/".join("p:" + part for part in field.split("/"))
            if pom.findtext(query, namespaces=ns) != value:
                raise SystemExit(f"Invalid {field} in {prefix}.pom")
        artifact(".module")
        if artifact("-license.txt").read_bytes() != license_bytes:
            raise SystemExit(f"Incorrect license: {prefix}")
        jars = [artifact("-sources.jar")]
        if suffix in ("", "-jvm"):
            jars.append(artifact(".jar"))
        else:
            artifact(".klib")
        for jar in jars:
            with ZipFile(jar) as archive:
                if "META-INF/LICENSE" not in archive.namelist() or archive.read("META-INF/LICENSE") != license_bytes:
                    raise SystemExit(f"Incorrect JAR license: {jar}")
files = sorted(p for p in root.rglob("*") if p.is_file() and p.name != "SHA256SUMS")
with (root / "SHA256SUMS").open("w", encoding="utf-8", newline="\n") as out:
    for path in files:
        out.write(f"{hashlib.sha256(path.read_bytes()).hexdigest()}  {path.relative_to(root).as_posix()}\n")
print("Verified 10 publications and wrote SHA256SUMS")
