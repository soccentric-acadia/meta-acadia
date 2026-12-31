SUMMARY = "SOCCENTRIC on-device WebConfig daemon and UI"
DESCRIPTION = "Fetches, builds, and installs the WebConfig daemon (C++17/Drogon), frontend, schemas, and Acadia board manifest."
HOMEPAGE = "https://github.com/soccentric-acadia/Acadia-Configuration"
LICENSE = "AGPL-3.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/AGPL-3.0-only;md5=73f1eb20517c55bf9493b7dd6e480788"

PV = "0.1.0+git${SRCPV}"
# Follow the upstream repository's default branch.
SRC_URI = "git://github.com/soccentric-acadia/Acadia-Configuration.git;protocol=https;branch=master"
# C++17/Drogon baseline with the restored AgentLink client, pairing routes
# (/api/v1/pairing) and the signed config bridge (hq_bridge). Bump deliberately
# on release; keep comments on their own line (BitBake cannot parse trailing #).
SRCREV = "9715c423a8a06509ac37756332b622608e450fbd"
S = "${WORKDIR}/git"
B = "${S}"

PACKAGES = "${PN} webconfig-static webconfig-schemas webconfig-manifest"

inherit cmake pkgconfig systemd useradd

# Target libs. Drogon is built from source (Debian's 1.9.0 lacks the async
# stream response the SSE endpoint needs; the recipe pins v1.9.11 as a native
# dependency supplied by the layer).
DEPENDS = "drogon grpc protobuf libsystemd openssl sqlite3 yaml-cpp \
           jsoncpp libargon2 nlohmann-json spdlog protobuf-native grpc-native"
DEPENDS:append:class-target = " polkit"

EXTRA_OECMAKE = "\
    -DCMAKE_BUILD_TYPE=Release \
    -DWEBCONFIG_TESTS=OFF \
"

# The AgentLink gRPC stubs are generated from proto/acadiahq/agent.proto by
# protoc + grpc_cpp_plugin; both come from the native protobuf/grpc deps.
export PROTOC = "${STAGING_BINDIR_NATIVE}/protoc"
export GRPC_CPP_PLUGIN = "${STAGING_BINDIR_NATIVE}/grpc_cpp_plugin"

WEBCONFIG_USER = "webconfig"
WEBCONFIG_GROUP = "webconfig"
USERADD_PACKAGES = "${PN}"
# polkitd is declared too (identical to polkit_124.bb) so do_install can
# chown the rules.d directory to it (OS-072).
USERADD_PARAM:${PN} = "-r -M -d /var/lib/webconfig -s /usr/sbin/nologin -g ${WEBCONFIG_GROUP} ${WEBCONFIG_USER}; --system --no-create-home --user-group --home-dir ${sysconfdir}/polkit-1 --shell /bin/nologin polkitd"
GROUPADD_PARAM:${PN} = "-r ${WEBCONFIG_GROUP}"

do_install:append() {
    install -d ${D}${bindir}
    install -m 0755 ${B}/daemon/webconfigd ${D}${bindir}/webconfigd

    install -d -o ${WEBCONFIG_USER} -g ${WEBCONFIG_GROUP} ${D}/var/lib/webconfig

    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${S}/packaging/files/webconfigd.service \
        ${D}${systemd_system_unitdir}/webconfigd.service
    install -d ${D}${sysconfdir}/default
    install -m 0644 ${S}/packaging/files/webconfigd.env \
        ${D}${sysconfdir}/default/webconfigd
    # T-P27: OTA bundle staging on the rootfs (/pst is too small).
    install -d ${D}${nonarch_libdir}/tmpfiles.d
    install -m 0644 ${S}/packaging/files/webconfig-ota.tmpfiles.conf \
        ${D}${nonarch_libdir}/tmpfiles.d/webconfig-ota.conf

    # OS-072: the rules.d directory must match polkit's own packaging
    # (0700 polkitd:root, polkit_124.bb) or RPM refuses the rootfs with a
    # directory conflict — same pattern as oe's polkit-group-rule.inc.
    install -m 0700 -d ${D}${datadir}/polkit-1/rules.d
    chown polkitd:root ${D}${datadir}/polkit-1/rules.d
    install -m 0644 ${S}/packaging/files/50-webconfigd.polkit.rules \
        ${D}${datadir}/polkit-1/rules.d/50-webconfigd.rules

    install -d ${D}/usr/share/webconfig/static
    cp -a --no-preserve=ownership ${S}/frontend/. ${D}/usr/share/webconfig/static/
    install -d ${D}/usr/share/webconfig/schemas
    install -m 0644 ${S}/schemas/*.schema.json ${D}/usr/share/webconfig/schemas/
    install -d ${D}/usr/share/webconfig
    install -m 0644 ${S}/board-manifests/acadia.json \
        ${D}/usr/share/webconfig/board-manifest.json
}

SYSTEMD_SERVICE:${PN} = "webconfigd.service"
SYSTEMD_AUTO_ENABLE:${PN} = "enable"

RDEPENDS:${PN} = "ca-certificates polkit"
RRECOMMENDS:${PN} = "systemd"
# The Release build is stripped already; opt out of Yocto's QA re-strip check.
INSANE_SKIP:${PN} = "already-stripped"

FILES:${PN} = "${bindir}/webconfigd /var/lib/webconfig ${systemd_system_unitdir}/webconfigd.service ${sysconfdir}/default/webconfigd ${nonarch_libdir}/tmpfiles.d/webconfig-ota.conf ${datadir}/polkit-1/rules.d/50-webconfigd.rules"
FILES:webconfig-static = "/usr/share/webconfig/static"
FILES:webconfig-schemas = "/usr/share/webconfig/schemas"
FILES:webconfig-manifest = "/usr/share/webconfig/board-manifest.json"

RDEPENDS:webconfig-static = "${PN}"
RDEPENDS:webconfig-schemas = "${PN}"
RDEPENDS:webconfig-manifest = "${PN}"
