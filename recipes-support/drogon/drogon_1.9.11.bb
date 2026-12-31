SUMMARY = "Drogon — a fast C++17 HTTP application framework"
DESCRIPTION = "Drogon is a cross-platform, high-performance C++17 web framework \
used by the Acadia WebConfig daemon (webconfigd)."
HOMEPAGE = "https://github.com/drogonframework/drogon"
SECTION = "devel"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=7c71438272f01c6d2953c9d598d080ff"

# Pinned: 1.9.11 has the async stream response the SSE endpoint needs
# (Debian's 1.9.0 lacks it).
SRCREV = "a22956b82b6b221ceeff83913c3014ce0d048555"
SRC_URI = "git://github.com/drogonframework/drogon.git;protocol=https;nobranch=1;destsuffix=drogon"
PV = "1.9.11"
S = "${WORKDIR}/drogon"

inherit cmake pkgconfig

DEPENDS = "trantor jsoncpp libuuid zlib openssl c-ares brotli"
RDEPENDS:${PN} = "trantor jsoncpp libuuid zlib openssl c-ares brotli"

# Drogon's build normally pulls trantor as a git submodule; the layer supplies
# trantor as its own recipe (trantor_1.5.9.bb) and links the system library.
EXTRA_OECMAKE = "\
    -DBUILD_CTL=OFF \
    -DBUILD_EXAMPLES=OFF \
    -DBUILD_ORM=OFF \
    -DBUILD_YAML_CONFIG=OFF \
    -DBUILD_REDIS=OFF \
    -DBUILD_SHARED_LIBS=ON \
    -DDROGON_USE_FETCHCONTENT=OFF \
"

BBCLASSEXTEND = "native"
