# meta-acadia

Yocto layer for Acadia on Raspberry Pi 5 and Compute Module 5.

Acadia-OS adds this layer to its build to create flashable Linux images and update packages. The layer holds the image recipes, board changes, system services and update scripts. Most users should build through [Acadia-OS](https://github.com/soccentric-acadia/Acadia-OS) and come here to change what goes into an image.

## Features

- Production, validation and 20 market-specific images
- Raspberry Pi kernel 6.6 with the PREEMPT_RT real-time patch
- A/B updates through SWUpdate: signed packages, no downgrades, one-time trial boot and rollback
- Hardened defaults: closed firewall except SSH and WebConfig, SSH keys only, no root login
- First-boot services for device identity, factory provisioning, factory reset and persistent storage
- Disk, temperature and watchdog services; an optional camera service that is off by default

## Status

Known gaps:

- **No results recorded.** No build, boot or update result for this layer on real hardware is recorded here. Treat images as development builds.
- **Target tests need a board.** They are not run by any build.
- **`swupdate/README.md` is partly outdated.** It still describes an older `cmdline.txt` method and a web page for updates.

## Requirements

| Item | Value |
|---|---|
| Yocto series | `scarthgap` |
| Layers needed | `core`, `raspberrypi` |
| Yocto machine | `raspberrypi5`, `raspberrypi-cm5-io-board` |
| Layer priority | 10 |

The names are the ones in `conf/layer.conf`. Acadia-OS fetches all of these layers for you.

## Quick start

You need a Linux host with Docker, GNU Make, Git and curl. A Yocto build can take 100 GB of disk space or more and some hours.

```bash
git clone https://github.com/soccentric-acadia/Acadia-OS.git
cd Acadia-OS
make setup
make build rpi5
```

Find your card or disk with `lsblk`, then write the image to it. **This erases the device.**

```bash
make flash rpi5 DEVICE=/dev/sdX
```

To work on the layer itself, clone it:

```bash
git clone https://github.com/soccentric-acadia/meta-acadia.git
```

Acadia-OS checks the layer out to `meta/meta-acadia`, as set in its `kas/repos/meta-acadia.yaml`. That file pins a commit: to build your own changes, change the commit there.

## Images

| Image | Use |
|---|---|
| `acadia-image` | Base system with Acadia-HAL and Acadia-Client; the other images build on it |
| `acadia-image-production` | For products: Acadia-HAL and WebConfig, without Acadia-Client |
| `acadia-image-ivv` | Production plus Acadia-Client, for verification and validation |

There are 20 more images for specific markets, such as `acadia-image-robotics` and `acadia-image-medical`. They are all in `recipes-core/images/`. They keep the validation client by default. Use the production image as the starting point for products.

Acadia-OS builds the production and validation images by default.

### Logging in

The `rpi` and `operator` accounts are locked and have no password. Add an SSH key to log in.

### Disk layout

- `wic/sdimage-rpi5.wks`: used for both boards

| Label | Size | Purpose |
|---|---|---|
| `boot` | 256 MiB | Firmware, kernel and boot files for both slots |
| `rootfs-a` | 8 GiB | System slot A |
| `rootfs-b` | 8 GiB | System slot B |
| `pst` | 1 GiB | Persistent device data |
| `home` | 512 MiB | User data; grows on first boot |

## Updates

1. `pre-install.sh` finds the inactive slot.
2. SWUpdate writes the new system to that slot.
3. `post-install.sh` puts the new kernel and device tree in `/boot/A` or `/boot/B` and asks the firmware to try that slot once.
4. After the reboot, `swupdate-bootcheck` checks services and network. It confirms the slot, or goes back to the old one.

Build an update package with `make swu rpi5` in Acadia-OS. Its README explains signing keys. Never commit a private key.

More detail: [swupdate/README.md](swupdate/README.md).

## Configuration

Set these in the kas configuration or `local.conf`:

| Variable | Default | Purpose |
|---|---|---|
| `ACADIA_ENABLE_DEBUG` | `0` | `1` adds debug tools to the image |
| `ACADIA_HQ_CA_FILE` | empty | CA certificate to include in the image |
| `ACADIA_HQ_CONFIG_PUBKEY_FILE` | empty | Public key for fleet configuration |

The firewall rules in `recipes-core/acadia-hardening/files/acadia-default.nft` open TCP 22 (SSH) and TCP 8443 (WebConfig).

Wi-Fi is not configured by default. Add your network in `recipes-connectivity/rpi5-connectivity/files/wpa_supplicant-wlan0.conf`.

## Commands

These run in this repository:

| Command | Purpose |
|---|---|
| `make help` | List the targets |
| `make ci` | Run `bootstrap.sh`, which runs the stages in `.basecamp.yml` |

`make build`, `make clean`, `make setup`, `make test` and `make lint` only print a message.

## Testing

Bats tests sit next to their recipes, in `tests/` folders. To run the network and update tests, install `bats` and use Acadia-OS after the layer is checked out:

```bash
make test-target
```

These tests are meant for a booted image. Without `bats` the command skips them.

## Repository layout

| Path | Contents |
|---|---|
| `conf/` | Layer configuration |
| `recipes-bsp/` | Board support, HAL and client recipes |
| `recipes-connectivity/` | Network setup |
| `recipes-core/` | Images, package groups and system services |
| `recipes-extended/` | Changes to extended system packages |
| `recipes-instrumentation/` | Instrumentation recipe |
| `recipes-kernel/` | Kernel settings and patches |
| `recipes-multimedia/` | Camera and multimedia recipes |
| `recipes-support/` | Support libraries and SWUpdate build settings |
| `recipes-swupdate/` | Update configuration and boot checks for the device |
| `swupdate/` | Update package description and install scripts |
| `wic/` | Disk layouts |
| `docs/` | Overview, getting started, system diagram |

## How it fits

![How meta-acadia fits in](docs/diagrams/system.drawio.svg)

Acadia-OS pulls this layer in through kas. Its recipes build Acadia-HAL, Acadia-Client, Acadia-Configuration and Acadia-Instrumentation.

## Documentation

- [Overview](docs/overview.md)
- [Getting started](docs/getting-started.md)
- [Changelog](CHANGELOG.md)

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md). Report security problems as described in [SECURITY.md](SECURITY.md).

## License

Dual licensed: AGPL-3.0-only ([LICENSE](LICENSE)) or a [proprietary license](LICENSE-PROPRIETARY.md). Third-party code keeps its own license.
