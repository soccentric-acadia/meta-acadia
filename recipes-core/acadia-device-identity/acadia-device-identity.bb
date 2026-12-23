SUMMARY = "Acadia persistent device identity"
DESCRIPTION = "Creates a stable device identity from the Raspberry Pi device-tree serial and machine-id for telemetry and attestation workflows."
LICENSE = "AGPL-3.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/AGPL-3.0-only;md5=73f1eb20517c55bf9493b7dd6e480788"

SRC_URI = " \
    file://acadia-device-identity.service \
    file://acadia-device-identity.sh \
"

inherit allarch systemd

RDEPENDS:${PN} = "coreutils openssl systemd"

SYSTEMD_SERVICE:${PN} = "acadia-device-identity.service"
SYSTEMD_AUTO_ENABLE:${PN} = "enable"

do_install() {
    install -d ${D}${sbindir}
    install -m 0755 ${WORKDIR}/acadia-device-identity.sh \
        ${D}${sbindir}/acadia-device-identity

    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/acadia-device-identity.service \
        ${D}${systemd_system_unitdir}/acadia-device-identity.service
}

FILES:${PN} = " \
    ${sbindir}/acadia-device-identity \
    ${systemd_system_unitdir}/acadia-device-identity.service \
"
