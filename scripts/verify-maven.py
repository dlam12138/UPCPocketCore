#!/usr/bin/env python3
"""Check fifteen publications and write a portable checksum manifest."""
import hashlib
import json
import sys
import xml.etree.ElementTree as ET
from pathlib import Path
from zipfile import ZipFile

root = Path(sys.argv[1]).resolve()
version = Path("VERSION").read_text(encoding="utf-8").strip()
license_bytes = Path("LICENSE").read_bytes()
upstream_license_bytes = Path("UPCPocket-Android-MIT.txt").read_bytes()
group = "io.github.dlam12138.upcpocket"
repo = root / "maven" / Path(*group.split("."))
ns = {"p": "http://maven.apache.org/POM/4.0.0"}
modules = ("classroom", "schedule", "campus")
for module in modules:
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
                    "licenses/license/name": "GNU Affero General Public License v3.0 only",
                    "licenses/license/url": "https://www.gnu.org/licenses/agpl-3.0.html"}
        for field, value in expected.items():
            query = "/".join("p:" + part for part in field.split("/"))
            if pom.findtext(query, namespaces=ns) != value:
                raise SystemExit(f"Invalid {field} in {prefix}.pom")
        artifact(".module")
        if artifact("-license.txt").read_bytes() != license_bytes:
            raise SystemExit(f"Incorrect license: {prefix}")
        if artifact("-upstream-mit-license.txt").read_bytes() != upstream_license_bytes:
            raise SystemExit(f"Incorrect upstream license: {prefix}")
        jars = [artifact("-sources.jar")]
        if suffix in ("", "-jvm"):
            jars.append(artifact(".jar"))
        else:
            artifact(".klib")
        for jar in jars:
            with ZipFile(jar) as archive:
                if "META-INF/LICENSE" not in archive.namelist() or archive.read("META-INF/LICENSE") != license_bytes:
                    raise SystemExit(f"Incorrect JAR license: {jar}")
                if "META-INF/UPCPocket-Android-MIT.txt" not in archive.namelist() or archive.read("META-INF/UPCPocket-Android-MIT.txt") != upstream_license_bytes:
                    raise SystemExit(f"Incorrect JAR upstream license: {jar}")
# Gradle variant components refer to the root module, not the variant coordinate.
for base in modules:
    names = [base] + [f"{base}-{target}" for target in ("jvm", "iosarm64", "iossimulatorarm64", "iosx64")]
    for name in names:
        metadata = repo / name / version / f"{name}-{version}.module"
        content = json.loads(metadata.read_text(encoding="utf-8"))
        identity = content["component"]
        if (identity["group"], identity["module"], identity["version"]) != (group, base, version):
            raise SystemExit(f"Invalid component: {metadata}")
        root_metadata = repo / base / version / f"{base}-{version}.module"
        if name != base and (metadata.parent / identity["url"]).resolve() != root_metadata:
            raise SystemExit(f"Invalid root reference: {metadata}")
        publications = set()
        for variant in content["variants"]:
            if "available-at" in variant:
                available = variant["available-at"]
                target = available["module"]
                target_path = repo / target / version / f"{target}-{version}.module"
                if (
                    (available["group"], available["version"]) != (group, version)
                    or target not in names[1:]
                    or (metadata.parent / available["url"]).resolve() != target_path
                    or not target_path.is_file()
                ):
                    raise SystemExit(f"Invalid variant reference: {metadata}")
                publications.add(target)
            for spec in variant.get("files", []):
                path = (metadata.parent / spec["url"]).resolve()
                if (
                    not path.is_relative_to(repo)
                    or not path.is_file()
                    or path.stat().st_size != spec["size"]
                    or hashlib.sha256(path.read_bytes()).hexdigest() != spec["sha256"]
                ):
                    raise SystemExit(f"Invalid metadata file: {path}")
        if name == base and publications != set(names[1:]):
            raise SystemExit(f"Incomplete variants: {metadata}")
files = sorted(p for p in root.rglob("*") if p.is_file() and p.name != "SHA256SUMS")
with (root / "SHA256SUMS").open("w", encoding="utf-8", newline="\n") as out:
    for path in files:
        out.write(f"{hashlib.sha256(path.read_bytes()).hexdigest()}  {path.relative_to(root).as_posix()}\n")
print("Verified 15 publications and wrote SHA256SUMS")
