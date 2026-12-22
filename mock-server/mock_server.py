#!/usr/bin/env python3
"""Unproved local mock server for Proofed Bank json-render screens.

The server returns json-render JSON. The client draws Stack, Overlay,
Text, Image, Button, List, Field, and Slider. A new component is a JSON
arrangement of those primitives. The mock server and the network are
not proved.
"""

from __future__ import annotations

import json
import os
import subprocess
import threading
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from pathlib import Path
from urllib.parse import urlparse

ROOT = Path(__file__).resolve().parents[1]
HOST = os.environ.get("MOCK_HOST", "0.0.0.0")
PORT = int(os.environ.get("MOCK_PORT", "8765"))

TEXT_TYPES = {"Heading", "Text", "Badge", "Progress", "Separator"}
STACK_TYPES = {"Stack", "Grid", "Card", "Video", "Alert"}
PRIMITIVES = {"Stack", "Overlay", "Text", "Image", "Button", "List", "Field", "Slider"}

NOTICE_TAP = 22
BROKEN_TAP = 90
NOTICE_SLIDER = 3
BACK_TAP = 6


class BankHost:
    def __init__(self) -> None:
        classpath = os.environ.get(
            "MOCK_CLASSPATH",
            str(ROOT / "mock-server" / "out")
            + os.pathsep
            + str(ROOT / "app" / "libs" / "DafnyRuntime.jar"),
        )
        self.proc = subprocess.Popen(
            ["java", "-cp", classpath, "ScreenHost"],
            stdin=subprocess.PIPE,
            stdout=subprocess.PIPE,
            stderr=subprocess.PIPE,
            text=True,
        )
        self.lock = threading.Lock()
        self.notice = False
        self.notice_value = 7
        self.broken = False

    def command(self, line: str) -> str:
        with self.lock:
            assert self.proc.stdin and self.proc.stdout
            self.proc.stdin.write(line + "\n")
            self.proc.stdin.flush()
            reply = self.proc.stdout.readline()
            if not reply:
                err = self.proc.stderr.read() if self.proc.stderr else ""
                raise RuntimeError("ScreenHost exited: " + err)
            return reply.strip()

    def screen_json(self) -> str:
        if self.broken:
            self.broken = False
            return json.dumps(broken_screen(), separators=(",", ":"), ensure_ascii=False)
        if self.notice:
            return json.dumps(notice_screen(self.notice_value), separators=(",", ":"), ensure_ascii=False)
        raw = json.loads(self.command("SCREEN"))
        expanded = expand_screen(raw)
        inject_home_notice(expanded)
        widen_bonus_slider(expanded)
        return json.dumps(expanded, separators=(",", ":"), ensure_ascii=False)

    def event(self, payload: dict) -> str:
        kind = payload.get("kind")
        if kind == "tap":
            tap_id = int(payload["tapId"])
            if tap_id == NOTICE_TAP:
                self.notice = True
                return self.screen_json()
            if tap_id == BROKEN_TAP:
                self.broken = True
                return self.screen_json()
            if tap_id == BACK_TAP and self.notice:
                self.notice = False
                return self.screen_json()
            self.notice = False
            self.command(f"TAP {tap_id}")
            return self.screen_json()
        if kind == "edit":
            field_id = int(payload["fieldId"])
            text = str(payload.get("text", ""))
            self.command(f"EDIT {field_id} {text}")
            return self.screen_json()
        if kind == "slide":
            slider_id = int(payload["sliderId"])
            value = int(payload["value"])
            if slider_id == NOTICE_SLIDER:
                self.notice_value = value
                self.notice = True
                return self.screen_json()
            self.command(f"SLIDE {slider_id} {value}")
            return self.screen_json()
        raise ValueError("unknown event kind")


def expand_screen(spec: dict) -> dict:
    elements = {}
    extra = {}
    for element_id, element in spec["elements"].items():
        converted, added = expand_element(element_id, element)
        elements[element_id] = converted
        extra.update(added)
    elements.update(extra)
    return {"root": spec["root"], "elements": elements}


def expand_element(element_id: str, element: dict) -> tuple[dict, dict]:
    typ = element.get("type", "Stack")
    props = dict(element.get("props") or {})
    children = list(element.get("children") or [])
    on = element.get("on")
    added = {}

    if typ == "Button":
        disabled = bool(props.get("disabled", False))
        quiet = props.get("variant") == "secondary" or props.get("style") == "quiet"
        out = {
            "type": "Button",
            "props": {
                "label": props.get("label", ""),
                "style": "quiet" if quiet else "primary",
                "enabled": (not disabled) and props.get("enabled", True),
            },
            "children": [],
        }
        if on:
            out["on"] = on
        return out, added

    if typ in {"Input", "Field"}:
        out = {
            "type": "Field",
            "props": {
                "value": props.get("value", ""),
                "placeholder": props.get("placeholder") or props.get("label") or "",
            },
            "children": [],
        }
        if on:
            out["on"] = on
        return out, added

    if typ == "Slider":
        # A typed Field is not a slider. The bank range controls stay Slider.
        out = {
            "type": "Slider",
            "props": {
                "value": props.get("value", 0),
                "label": props.get("label") or "Value",
                "min": props.get("min", 0),
                "max": props.get("max", 0),
                "step": props.get("step", 1),
            },
            "children": [],
        }
        if on:
            out["on"] = on
        return out, added

    if typ in PRIMITIVES:
        out = {"type": typ, "props": props, "children": children}
        if on:
            out["on"] = on
        return out, added

    if typ in TEXT_TYPES:
        style = "title" if typ == "Heading" else "caption" if typ in {"Badge", "Separator"} else "body"
        return {"type": "Text", "props": {"text": text_for(typ, props), "style": style}, "children": []}, added

    if typ == "Drawer":
        stack_children = list(children)
        title = props.get("title")
        if title:
            title_id = element_id + "-title"
            added[title_id] = {"type": "Text", "props": {"text": str(title), "style": "title"}, "children": []}
            stack_children = [title_id] + stack_children
        body_id = element_id + "-body"
        added[body_id] = {
            "type": "Stack",
            "props": {"direction": "vertical", "gap": "md", "style": "plain"},
            "children": stack_children,
        }
        return {"type": "Overlay", "props": {}, "children": [body_id]}, added

    stack_children = list(children)
    title = props.get("title") or props.get("text") or props.get("poster")
    if title:
        title_id = element_id + "-title"
        added[title_id] = {"type": "Text", "props": {"text": str(title), "style": "title"}, "children": []}
        stack_children = [title_id] + stack_children
    message = props.get("message") or props.get("description") or props.get("overlay")
    if message:
        message_id = element_id + "-message"
        added[message_id] = {"type": "Text", "props": {"text": str(message), "style": "body"}, "children": []}
        stack_children = stack_children + [message_id]
    direction = "vertical" if typ == "Grid" else props.get("direction", "vertical")
    style = "plain" if typ in {"Card", "Alert"} else props.get("style", "")
    out_props = {"direction": direction, "gap": props.get("gap", "md")}
    if style:
        out_props["style"] = style
    out = {"type": "Stack", "props": out_props, "children": stack_children}
    if on:
        out["on"] = on
    return out, added


def text_for(typ: str, props: dict) -> str:
    if typ == "Progress":
        return f"{props.get('label', 'Progress')}: {props.get('value', 0)} / {props.get('max', 0)}"
    if typ == "Separator":
        return "—"
    return str(props.get("text") or props.get("label") or props.get("title") or "")


def inject_home_notice(spec: dict) -> None:
    root = spec["elements"].get(spec["root"])
    if not root:
        return
    texts = [
        element.get("props", {}).get("text", "")
        for element in spec["elements"].values()
        if element.get("type") == "Text"
    ]
    if "Accounts" not in texts and not any(text.startswith("Day ") for text in texts):
        return
    spec["elements"]["notice-btn"] = {
        "type": "Button",
        "props": {"label": "Notice", "style": "quiet", "enabled": True},
        "children": [],
        "on": {"press": {"action": "tap", "params": {"tapId": NOTICE_TAP}}},
    }
    root.setdefault("children", []).append("notice-btn")


def widen_bonus_slider(spec: dict) -> None:
    for element in spec["elements"].values():
        change = ((element.get("on") or {}).get("change") or {})
        params = change.get("params") or {}
        if change.get("action") == "slide" and params.get("sliderId") == 1:
            props = element.setdefault("props", {})
            props["max"] = 100


def notice_screen(value: int) -> dict:
    return {
        "root": "page",
        "elements": {
            "page": {
                "type": "Stack",
                "props": {"direction": "vertical", "gap": "md"},
                "children": ["title", "notice", "intro", "slider", "back", "broken", "unknown"],
            },
            "title": {
                "type": "Text",
                "props": {"text": "Proofed Bank", "style": "title"},
                "children": [],
            },
            "notice": {
                "type": "Stack",
                "props": {"direction": "vertical", "gap": "sm", "style": "plain"},
                "children": ["notice-title", "notice-body"],
            },
            "notice-title": {
                "type": "Text",
                "props": {"text": "Notice", "style": "title"},
                "children": [],
            },
            "notice-body": {
                "type": "Text",
                "props": {
                    "text": "This Notice component exists only in the mock server JSON. It is a Stack of Text primitives. Dafny and the client did not change.",
                    "style": "body",
                },
                "children": [],
            },
            "intro": {
                "type": "Text",
                "props": {
                    "text": "The notice-period control arrived from the mock server as a Slider.",
                    "style": "body",
                },
                "children": [],
            },
            "slider": {
                "type": "Slider",
                "props": {
                    "value": value,
                    "label": "Notice period",
                    "min": 0,
                    "max": 14,
                    "step": 1,
                },
                "children": [],
                "on": {"change": {"action": "slide", "params": {"sliderId": NOTICE_SLIDER}}},
            },
            "back": {
                "type": "Button",
                "props": {"label": "Back", "style": "quiet", "enabled": True},
                "children": [],
                "on": {"press": {"action": "tap", "params": {"tapId": BACK_TAP}}},
            },
            "broken": {
                "type": "Button",
                "props": {"label": "Broken screen", "style": "quiet", "enabled": True},
                "children": [],
                "on": {"press": {"action": "tap", "params": {"tapId": BROKEN_TAP}}},
            },
            "unknown": {
                "type": "Badge",
                "props": {"text": "Unknown Badge is skipped"},
                "children": [],
            },
        },
    }


def broken_screen() -> dict:
    return {
        "root": "page",
        "elements": {
            "page": {
                "type": "Stack",
                "props": {"direction": "vertical", "gap": "md"},
                "children": ["missing-child"],
            }
        },
    }


HOST_STATE: BankHost | None = None


class Handler(BaseHTTPRequestHandler):
    def log_message(self, format: str, *args) -> None:
        print("[mock]", format % args)

    def _send(self, code: int, body: str, content_type: str = "application/json") -> None:
        data = body.encode("utf-8")
        self.send_response(code)
        self.send_header("Content-Type", content_type)
        self.send_header("Content-Length", str(len(data)))
        self.send_header("Access-Control-Allow-Origin", "*")
        self.end_headers()
        self.wfile.write(data)

    def do_GET(self) -> None:
        path = urlparse(self.path).path
        assert HOST_STATE is not None
        if path in ("/", "/health"):
            self._send(200, json.dumps({"ok": True, "unproved": True}))
            return
        if path == "/reset":
            HOST_STATE.notice = False
            HOST_STATE.broken = False
            HOST_STATE.notice_value = 7
            HOST_STATE.command("RESET")
            self._send(200, HOST_STATE.screen_json())
            return
        if path == "/screen":
            self._send(200, HOST_STATE.screen_json())
            return
        self._send(404, json.dumps({"error": "not found"}))

    def do_POST(self) -> None:
        path = urlparse(self.path).path
        assert HOST_STATE is not None
        length = int(self.headers.get("Content-Length", "0"))
        raw = self.rfile.read(length).decode("utf-8") if length else "{}"
        if path != "/event":
            self._send(404, json.dumps({"error": "not found"}))
            return
        try:
            payload = json.loads(raw)
            self._send(200, HOST_STATE.event(payload))
        except Exception as exc:  # noqa: BLE001
            self._send(400, json.dumps({"error": str(exc)}))


def main() -> None:
    global HOST_STATE
    HOST_STATE = BankHost()
    server = ThreadingHTTPServer((HOST, PORT), Handler)
    print(f"Mock server listening on http://{HOST}:{PORT}", flush=True)
    print("The mock server and the network are unproved.", flush=True)
    server.serve_forever()


if __name__ == "__main__":
    main()
