SUMMARY = "Acadia robotics and hardware integration package group"
DESCRIPTION = "Hardware abstraction, middleware, camera and video pipelines, buses, sensors, audio, and diagnostics for Acadia robotics deployments."
HOMEPAGE = "https://github.com/soccentric-acadia/Acadia-OS"
LICENSE = "AGPL-3.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/AGPL-3.0-only;md5=73f1eb20517c55bf9493b7dd6e480788"

inherit packagegroup

PACKAGES = "${PN}"
ALLOW_EMPTY:${PN} = "1"

RDEPENDS:${PN} = " \
    acadia-hal \
    acadia-services \
    acadia-camera \
    packagegroup-acadia-middleware \
    libcamera \
    libcamera-apps \
    gstreamer1.0-plugins-base \
    gstreamer1.0-plugins-good \
    gstreamer1.0-plugins-bad \
    gstreamer1.0-libav \
    ffmpeg \
    i2c-tools \
    python3-smbus \
    python3-smbus2 \
    python3-spidev \
    libgpiod-tools \
    python3-gpiod \
    can-utils \
    gpsd \
    gps-utils \
    python3-gpsd-py3 \
    v4l-utils \
    alsa-utils \
    evtest \
    python3-pyserial \
    python3-periphery \
    openocd \
"
