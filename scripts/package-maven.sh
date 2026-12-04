#!/bin/bash
set -euo pipefail
# Run from a clean checkout. The destination must not already exist.
dest=${1:?usage: package-maven.sh /absolute/new/distribution-directory}
case "$dest" in /*) ;; *) echo 'Destination must be absolute' >&2; exit 1;; esac
[ ! -e "$dest" ] || { echo 'Destination already exists' >&2; exit 1; }
[ -z "$(git status --porcelain)" ] || { echo 'Source checkout is not clean' >&2; exit 1; }
mkdir -p "$dest/maven"
sha=$(git rev-parse HEAD)
version=$(cat VERSION)
tag="v$version"
tag_status=not-verified
if tag_sha=$(git rev-parse --verify --quiet "refs/tags/$tag^{commit}"); then
  if [ "$tag_sha" = "$sha" ]; then tag_status=verified; fi
fi
if [ "${GITHUB_REF_TYPE:-}" = tag ]; then
  [ "${GITHUB_REF_NAME:-}" = "$tag" ] || { echo 'Unexpected release tag' >&2; exit 1; }
  [ "$tag_status" = verified ] || { echo 'Tag does not point to source SHA' >&2; exit 1; }
fi
printf 'source_sha=%s\nsource_tag=%s\nsource_tag_status=%s\n' "$sha" "$tag" "$tag_status" > "$dest/SOURCE.txt"
sh ./gradlew :classroom:jvmTest :schedule:jvmTest :campus:jvmTest \
  :classroom:iosSimulatorArm64Test :schedule:iosSimulatorArm64Test :campus:iosSimulatorArm64Test \
  :classroom:publishAllPublicationsToLocalCandidateRepository \
  :schedule:publishAllPublicationsToLocalCandidateRepository \
  :campus:publishAllPublicationsToLocalCandidateRepository "-PcoreMavenDir=$dest/maven" --no-daemon
python3 scripts/verify-maven.py "$dest"
