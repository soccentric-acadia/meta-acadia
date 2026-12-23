SUMMARY = "Acadia industrial and embedded product platform package group"
DESCRIPTION = "Common networking, edge, robotics, hardware integration, diagnostics, and middleware capabilities for Acadia industry images."
HOMEPAGE = "https://github.com/soccentric-acadia/Acadia-OS"
LICENSE = "AGPL-3.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/AGPL-3.0-only;md5=73f1eb20517c55bf9493b7dd6e480788"

inherit packagegroup

PACKAGES = "${PN}"
ALLOW_EMPTY:${PN} = "1"

RDEPENDS:${PN} = " \
    packagegroup-acadia-networking \
    packagegroup-acadia-robotics \
"
