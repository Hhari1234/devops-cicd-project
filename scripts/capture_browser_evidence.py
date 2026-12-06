"""Capture allow-listed, unauthenticated browser evidence as genuine PNGs."""

import argparse
import os
import struct
import sys
import time
from pathlib import Path

from playwright.sync_api import TimeoutError as PlaywrightTimeoutError
from playwright.sync_api import sync_playwright


ROOT = Path(__file__).resolve().parents[1]
VIEWPORT = {"width": 1440, "height": 1000}

CAPTURES = {
    "prometheus-targets": {
        "url": "http://localhost:19090/targets",
        "output": "docs/screenshots/14-prometheus/prometheus-targets.png",
        "render_wait_ms": 1500,
        "ready_texts": (
            "Targets",
            'instance="node-exporter:9100"',
            "UP",
        ),
    },
    "grafana-dashboard": {
        "url": (
            "http://localhost:13000/d/devops-infrastructure-auto/"
            "devops-infrastructure-monitoring-automated"
            "?orgId=1&from=now-5m&to=now&var-instance=$__all&refresh=0"
        ),
        "output": "docs/screenshots/15-grafana/grafana-dashboard.png",
        "viewport": {"width": 1440, "height": 1700},
        "render_wait_ms": 12000,
        "full_page": False,
        "ready_texts": (
            "CPU usage",
            "Memory usage",
            "Available memory",
            "Total memory",
            "Disk usage",
            "Disk available space",
            "Network receive",
            "Network transmit",
            "System uptime",
            "Node Exporter health",
            "Prometheus target health",
            "node-exporter:9100",
            "eth0",
            "UP",
        ),
    },
    "grafana-cpu-memory": {
        "url": (
            "http://localhost:13000/d/devops-infrastructure-auto/"
            "devops-infrastructure-monitoring-automated"
            "?orgId=1&from=now-5m&to=now&var-instance=$__all&refresh=0"
        ),
        "output": "docs/screenshots/15-grafana/grafana-cpu-memory.png",
        "render_wait_ms": 12000,
        "ready_texts": (
            "CPU usage",
            "Memory usage",
            "Available memory",
            "Total memory",
            "node-exporter:9100",
            "UP",
        ),
    },
    "grafana-disk-network": {
        "url": (
            "http://localhost:13000/d/devops-infrastructure-auto/"
            "devops-infrastructure-monitoring-automated"
            "?orgId=1&from=now-5m&to=now&var-instance=$__all&refresh=0"
        ),
        "output": "docs/screenshots/15-grafana/grafana-disk-network.png",
        "viewport": {"width": 1440, "height": 1700},
        "render_wait_ms": 12000,
        "ready_texts": (
            "Disk usage",
            "Disk available space",
            "Network receive",
            "Network transmit",
            "Prometheus target health",
            "eth0",
            "UP",
        ),
        "full_page": False,
    },
    "github-actions": {
        "url": (
            "https://github.com/Hhari1234/devops-cicd-project/actions/"
            "runs/47642492346"
        ),
        "output": "docs/screenshots/04-github-actions/github-actions-success.png",
        "render_wait_ms": 8000,
        "ready_texts": (
            "Run details",
            "Status",
            "Build Java Application",
            "Run Tests and Security Scan",
            "Build, Scan and Push Docker Image",
            "Success",
        ),
    },
    "dockerhub-image": {
        "url": "https://hub.docker.com/r/hhmystic/java-devops-app",
        "output": "docs/screenshots/08-dockerhub/dockerhub-published-image.png",
        "render_wait_ms": 8000,
        "ready_texts": (
            "hhmystic/java-devops-app",
            "latest",
        ),
    },
}


def edge_executable():
    candidates = []
    program_files_x86 = os.environ.get("PROGRAMFILES(X86)")
    program_files = os.environ.get("PROGRAMFILES")
    local_app_data = os.environ.get("LOCALAPPDATA")
    if program_files_x86:
        candidates.append(
            Path(program_files_x86)
            / "Microsoft/Edge/Application/msedge.exe"
        )
    if program_files:
        candidates.append(
            Path(program_files) / "Microsoft/Edge/Application/msedge.exe"
        )
    if local_app_data:
        candidates.append(
            Path(local_app_data)
            / "Microsoft/Edge/Application/msedge.exe"
        )

    for candidate in candidates:
        if candidate.is_file():
            return candidate

    raise FileNotFoundError(
        "Microsoft Edge was not found. Install no browser automatically; "
        "configure an already-installed browser executable first."
    )


def verify_png(path):
    with path.open("rb") as image_file:
        header = image_file.read(24)
    if len(header) != 24 or header[:8] != b"\x89PNG\r\n\x1a\n":
        raise ValueError(f"Screenshot is not a valid PNG: {path}")

    width, height = struct.unpack(">II", header[16:24])
    if width < 800 or height < 500 or path.stat().st_size < 4096:
        raise ValueError(f"Screenshot is unexpectedly small: {path}")

    return width, height


def capture(playwright, name, spec, browser_executable):
    browser = playwright.chromium.launch(
        executable_path=str(browser_executable),
        headless=True,
    )
    try:
        page = browser.new_page(
            viewport=spec.get("viewport", VIEWPORT),
            device_scale_factor=1,
        )
        response = page.goto(
            spec["url"],
            wait_until="domcontentloaded",
            timeout=45000,
        )
        if response is None or response.status < 200 or response.status >= 400:
            status = response.status if response else "no response"
            raise RuntimeError(f"{name}: page returned HTTP {status}")

        if spec.get("render_wait_ms"):
            page.wait_for_timeout(spec["render_wait_ms"])
        if spec.get("scroll_to_bottom"):
            page.evaluate("window.scrollTo(0, document.body.scrollHeight)")
        if spec.get("post_scroll_wait_ms"):
            page.wait_for_timeout(spec["post_scroll_wait_ms"])

        deadline = time.monotonic() + 45
        missing_text = list(spec["ready_texts"])
        while missing_text and time.monotonic() < deadline:
            visible_text = page.locator("body").inner_text()
            missing_text = [
                text
                for text in spec["ready_texts"]
                if text not in visible_text
            ]
            if missing_text:
                page.wait_for_timeout(1000)

        if missing_text:
            raise RuntimeError(
                f"{name}: page content was incomplete; missing "
                f"{', '.join(missing_text)}. No screenshot was accepted."
            )

        output = ROOT / spec["output"]
        output.parent.mkdir(parents=True, exist_ok=True)
        page.screenshot(
            path=str(output),
            full_page=spec.get("full_page", True),
        )
        width, height = verify_png(output)
        print(
            f"CAPTURED {name}: {spec['output']} "
            f"({width}x{height}, {output.stat().st_size} bytes)"
        )
    except PlaywrightTimeoutError as error:
        raise RuntimeError(
            f"{name}: expected visible page content did not load; "
            f"no screenshot was accepted. Playwright detail: {error}"
        ) from error
    finally:
        browser.close()


def main():
    parser = argparse.ArgumentParser(
        description=(
            "Capture allow-listed public/local browser pages. "
            "This tool does not capture desktop or terminal windows."
        )
    )
    parser.add_argument(
        "--capture",
        action="append",
        choices=sorted(CAPTURES),
        help="Capture one browser page; repeat to capture several sequentially.",
    )
    args = parser.parse_args()
    selected = args.capture or list(CAPTURES)

    try:
        executable = edge_executable()
        with sync_playwright() as playwright:
            for name in selected:
                capture(playwright, name, CAPTURES[name], executable)
    except (FileNotFoundError, RuntimeError, OSError, ValueError) as error:
        print(f"Capture failed: {error}", file=sys.stderr)
        return 1

    return 0


if __name__ == "__main__":
    sys.exit(main())
