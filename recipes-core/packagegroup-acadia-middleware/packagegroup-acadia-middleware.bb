SUMMARY = "Acadia middleware package group — gRPC, Protobuf, and messaging support"
DESCRIPTION = "Meta-package pulling in the gRPC/Protobuf middleware stack \
               used by Acadia-HAL and Acadia-Client. Add this single \
               package group to IMAGE_INSTALL instead of listing the \
               individual middleware packages so the set stays consistent \
               across every per-industry Acadia image (feature.txt §6: \
               'Middleware package group support')."
HOMEPAGE = "https://github.com/soccentric-acadia/Acadia-OS"
LICENSE = "AGPL-3.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/AGPL-3.0-only;md5=73f1eb20517c55bf9493b7dd6e480788"

# Machine-specific: this packagegroup pulls in protobuf/grpc which are
# auto-renamed to SONAME-based names (libprotobuf25.8.0). An allarch
# packagegroup cannot depend on dynamically-renamed packages, so pin the
# packagegroup architecture to the machine. Must be set BEFORE inheriting
# packagegroup (the class snapshots PACKAGE_ARCH at inherit time).
PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

PACKAGES = "${PN}"
ALLOW_EMPTY:${PN} = "1"

RDEPENDS:${PN} = " \
    protobuf \
    protobuf-lite \
    grpc \
    python3-grpcio \
    python3-protobuf \
"
