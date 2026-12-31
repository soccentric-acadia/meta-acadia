#!/bin/sh
set -eu

ROOT=${ACADIA_ROOT:-}
IDENTITY_DIR=${ROOT}/pst/acadia
IDENTITY_FILE=${IDENTITY_DIR}/device-id
# Backward-compatible runtime view consumed by Acadia-Client. The canonical
# record above is persistent; this mirror is recreated on each boot so an A/B
# rootfs switch cannot change the identity.
COMPAT_IDENTITY_DIR=${ROOT}/var/lib/acadia
COMPAT_IDENTITY_FILE=${COMPAT_IDENTITY_DIR}/device-id
FACTORY_IDENTITY=${ROOT}/pst/factory/identity/identity.yaml
SERIAL_FILE=${ROOT}/sys/firmware/devicetree/base/serial-number

# The factory record is write-once and survives both OTA slots. It is the
# canonical source for every component; device-tree serial is only a
# pre-provisioning fallback.
serial=""
if [ -r "${FACTORY_IDENTITY}" ]; then
    serial=$(sed -n 's/^serial:[[:space:]]*//p' "${FACTORY_IDENTITY}" | head -n1 | tr -d '[:space:]')
elif [ -r "${SERIAL_FILE}" ]; then
    serial=$(tr -d '\000[:space:]' < "${SERIAL_FILE}")
fi
if [ -z "${serial}" ]; then
    logger -t acadia-device-identity "factory and device-tree serial are unavailable" || true
    exit 0
fi

mkdir -p "${IDENTITY_DIR}"
chmod 0750 "${IDENTITY_DIR}"

if [ ! -s "${IDENTITY_FILE}" ]; then
    temporary="${IDENTITY_FILE}.new"
    printf '%s\n' "acadia-${serial}" > "${temporary}"
    chmod 0640 "${temporary}"
    mv -f "${temporary}" "${IDENTITY_FILE}"
fi

mkdir -p "${COMPAT_IDENTITY_DIR}"
chmod 0750 "${COMPAT_IDENTITY_DIR}"
temporary="${COMPAT_IDENTITY_FILE}.new"
cat "${IDENTITY_FILE}" > "${temporary}"
chmod 0640 "${temporary}"
mv -f "${temporary}" "${COMPAT_IDENTITY_FILE}"

# IVV-011: per-device HalService auth token (shared by PySDK/SDK callers).
# Generated once and kept on the persistent pst partition; the runtime copy is
# a mirror like device-id.
TOKEN_DIR=${ROOT}/pst/acadia
TOKEN_FILE=${TOKEN_DIR}/hal-service-token
COMPAT_TOKEN_FILE=${COMPAT_IDENTITY_DIR}/hal-service-token
mkdir -p "${TOKEN_DIR}"
chmod 0750 "${TOKEN_DIR}"
if [ ! -s "${TOKEN_FILE}" ]; then
    temporary="${TOKEN_FILE}.new"
    if command -v openssl >/dev/null 2>&1; then
        openssl rand -hex 32 > "${temporary}"
    else
        (cat /proc/sys/kernel/random/uuid; cat /proc/sys/kernel/random/uuid) > "${temporary}"
    fi
    chmod 0600 "${temporary}"
    mv -f "${temporary}" "${TOKEN_FILE}"
fi
temporary="${COMPAT_TOKEN_FILE}.new"
cat "${TOKEN_FILE}" > "${temporary}"
chmod 0640 "${temporary}"
mv -f "${temporary}" "${COMPAT_TOKEN_FILE}"

logger -t acadia-device-identity "device identity initialized" || true
