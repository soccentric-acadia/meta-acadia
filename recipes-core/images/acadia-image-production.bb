SUMMARY = "Acadia OS production image"
DESCRIPTION = "Acadia platform base with HAL, WebConfig and Instrumentation (where the board supports it). No validation client."
LICENSE = "AGPL-3.0-only"

ACADIA_VALIDATION_PACKAGES = ""

require recipes-core/images/acadia-image.bb

IMAGE_INSTALL:append = " \
    webconfigd webconfig-static webconfig-schemas webconfig-manifest \
"
IMAGE_INSTALL:append:raspberrypi4-64 = " instrumentation"
IMAGE_INSTALL:append:raspberrypi5 = " instrumentation"
IMAGE_INSTALL:append:raspberrypi-cm5-io-board = " instrumentation"
