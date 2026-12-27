# Getting started with meta-acadia

## Prerequisites

- A Yocto build environment; use Acadia-OS, which provides one in Docker.

## Build

Not applicable: the layer is not built on its own (`make build` is a no-op). Build an image from Acadia-OS:

```bash
make build rpi5
```

## Run

Not applicable: a Yocto layer has nothing to run. Flash the image from Acadia-OS.

## Test

Not applicable: this repository has no test target. Acadia-OS runs the layer's bats tests with `make test-target` against a booted image.

## Troubleshooting

No known issues recorded.
