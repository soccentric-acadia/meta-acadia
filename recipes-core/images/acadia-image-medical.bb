SUMMARY = "Acadia Medical Devices image"
DESCRIPTION = "Acadia production image for medical-device edge systems with networking, hardware integration, diagnostics, and middleware."
LICENSE = "AGPL-3.0-only"

require ${THISDIR}/acadia-image.bb

IMAGE_INSTALL:append = " packagegroup-acadia-industry"
