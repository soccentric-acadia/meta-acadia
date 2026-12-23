SUMMARY = "Acadia Transportation & Rail image"
DESCRIPTION = "Acadia production image for transportation and rail edge systems with networking, hardware integration, diagnostics, and middleware."
LICENSE = "AGPL-3.0-only"

require ${THISDIR}/acadia-image.bb

IMAGE_INSTALL:append = " packagegroup-acadia-industry"
