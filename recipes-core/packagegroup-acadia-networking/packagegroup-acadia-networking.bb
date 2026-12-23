SUMMARY = "Acadia networking and edge connectivity package group"
DESCRIPTION = "Networking, wireless, Bluetooth, diagnostics, time synchronisation, and cloud transport for Acadia edge deployments."
HOMEPAGE = "https://github.com/soccentric-acadia/Acadia-OS"
LICENSE = "AGPL-3.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/AGPL-3.0-only;md5=73f1eb20517c55bf9493b7dd6e480788"

inherit packagegroup

PACKAGES = "${PN}"
ALLOW_EMPTY:${PN} = "1"

RDEPENDS:${PN} = " \
    rpi5-connectivity \
    packagegroup-acadia-cloud \
    iw \
    rfkill \
    bluez5 \
    bluez5-dev \
    ethtool \
    usbutils \
    curl \
    wget \
    openssh \
"
