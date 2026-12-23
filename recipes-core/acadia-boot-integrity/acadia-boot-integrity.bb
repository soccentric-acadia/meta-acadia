SUMMARY = "Acadia boot integrity status"
DESCRIPTION = "Reports Raspberry Pi secure-boot state, dm-verity mappings, and EEPROM update status without mutating boot media."
LICENSE = "AGPL-3.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/AGPL-3.0-only;md5=73f1eb20517c55bf9493b7dd6e480788"

SRC_URI = " \
    file://acadia-boot-integrity.service \
    file://acadia-boot-integrity.sh \
"

inherit allarch systemd

RDEPENDS:${PN} = "util-linux systemd"

SYSTEMD_SERVICE:${PN} = "acadia-boot-integrity.service"
SYSTEMD_AUTO_ENABLE:${PN} = "enable"

do_install() {
    install -d ${D}${sbindir}
    install -m 0755 ${WORKDIR}/acadia-boot-integrity.sh \
        ${D}${sbindir}/acadia-boot-integrity

    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/acadia-boot-integrity.service \
        ${D}${systemd_system_unitdir}/acadia-boot-integrity.service
}

FILES:${PN} = " \
    ${sbindir}/acadia-boot-integrity \
    ${systemd_system_unitdir}/acadia-boot-integrity.service \
"
