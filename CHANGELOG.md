# Changelog

Notable changes to this repository, newest first.

## Unreleased

- Add the proprietary license notice, contributing guide, security policy and this changelog.
- acadia-client: install /etc/acadia/modules.yaml; bump Client/HAL SRCREVs to current master (IVV-001, IVV-002, IVV-003, IVV-049)
- acadia-device-identity: generate per-device hal-service-token (IVV-011)

## 2026-12-27

- Standardise README and add getting started guide and system diagram

## 2026-12-23

- Write the company name as SOCCENTRIC
- Switch license from MIT to AGPL-3.0, with a production license option

## 2026-12-06

- images: production and IV&V variants, following the Zion layout

## 2026-12-04

- acadia-hal: drop security.md, which was never published
- build: re-pin recipes to commits that exist upstream
- ci: basecamp pipeline runs only make build (no-op, no sudo)

## 2026-12-02

- chore: add Makefile with build and clean targets

## 2026-12-01

- Initial public release of meta-acadia
