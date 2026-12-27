# meta-acadia

## Overview

meta-acadia is the Yocto layer for Acadia on Raspberry Pi 5. It contains the image recipes, system services, SWUpdate configuration and partition layout.

## How it fits

![How meta-acadia fits in](docs/diagrams/system.drawio.svg)

Acadia-OS pulls this layer in through kas. Its recipes build Acadia-HAL, Acadia-Client, Acadia-Configuration and Acadia-Instrumentation.

## Getting started

See [Getting started](docs/getting-started.md).

More detail: [overview](docs/overview.md).

## License

Dual licensed: AGPL-3.0-only (see [LICENSE](LICENSE)), or a production license for closed-source products (contact info@soccentric.com). Third-party code keeps its own license.
