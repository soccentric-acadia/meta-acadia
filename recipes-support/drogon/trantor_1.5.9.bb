SUMMARY = "Trantor — a non-blocking I/O C++ library"
DESCRIPTION = "An event-loop and network library, the networking core of Drogon \
(used by the Acadia WebConfig daemon)."
HOMEPAGE = "https://github.com/an-tao/trantor"
SECTION = "devel"
LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=3be7b8b182ccd96e48989b4e57311193"

# Pinned tag; matches the trantor submodule Drogon v1.9.11 pins.
SRCREV = "7df176cb51844c742dbde5d896dce9d40b4a4a90"
SRC_URI = "git://github.com/an-tao/trantor.git;protocol=https;nobranch=1;destsuffix=trantor"
PV = "1.5.9"
S = "${WORKDIR}/trantor"

inherit cmake pkgconfig

DEPENDS = "libuuid zlib openssl"
RDEPENDS:${PN} = "libuuid zlib openssl"

EXTRA_OECMAKE = "\
    -DBUILD_SHARED_LIBS=ON \
    -DBUILD_TESTING=OFF \
"

BBCLASSEXTEND = "native"
