#!/usr/bin/env python3
"""Screen check seed for Plenty Mail: adds the debug build's demo account (demo@example.com, which only debug builds
know: it never touches the network), so the mail screen, Folders, Accounts and the account settings are drawn with
something in them. Run by plenty-apps' tools/screens.py after first open, with adb on hand and PLENTY_PKG set."""
import os
import re
import subprocess
import time
import xml.etree.ElementTree as ET

PKG = os.environ.get("PLENTY_PKG", "org.plentysoftware.mail.debug")


def adb(*args, timeout=60):
    return subprocess.run(["adb", *args], capture_output=True, text=True, timeout=timeout).stdout


def shell(cmd):
    return adb("shell", cmd)


def dump():
    shell("uiautomator dump /sdcard/seed.xml >/dev/null 2>&1")
    xml = adb("shell", "cat /sdcard/seed.xml")
    try:
        return ET.fromstring(xml[xml.find("<"):])
    except Exception:
        return None


def nodes(root):
    return [] if root is None else list(root.iter("node"))


def centre(n):
    m = re.findall(r"\d+", n.get("bounds", ""))
    if len(m) != 4:
        return None
    a, b, c, d = map(int, m)
    return (a + c) // 2, (b + d) // 2


def tap(n):
    p = centre(n)
    if p:
        shell(f"input tap {p[0]} {p[1]}")
        time.sleep(2)


def find(root, *texts):
    """The first of [texts] on screen, preferring something that can be tapped (a title can say the same words)."""
    for t in texts:
        found = [n for n in nodes(root) if (n.get("text") or n.get("content-desc") or "").strip().lower() == t.lower()]
        if found:
            return next((n for n in found if n.get("clickable") == "true"), found[-1])
    return None


SHOTS = os.path.join(os.getcwd(), "out", "shots")
shots = 0


def shot():
    """A screenshot of each step of adding the account (the setup screens aren't in the screen check otherwise)."""
    global shots
    shots += 1
    os.makedirs(SHOTS, exist_ok=True)
    with open(os.path.join(SHOTS, f"900-seed-step-{shots:02d}.png"), "wb") as f:
        f.write(subprocess.run(["adb", "exec-out", "screencap", "-p"], capture_output=True, timeout=60).stdout)


def main():
    # only debug builds have the demo account: a release build is checked as a new person sees it
    if not PKG.endswith(".debug"):
        print("seed: a release build has no demo account; checked as a new person sees it")
        return
    shell(f"monkey -p {PKG} -c android.intent.category.LAUNCHER 1 >/dev/null 2>&1")
    time.sleep(4)
    done = set()
    for _ in range(24):
        shot()
        root = dump()
        text = " ".join((n.get("text") or "") for n in nodes(root)).lower()
        if "search mail" in text or ("folders" in text and "accounts" in text and "settings" in text):
            print("seed: demo account added")
            return
        button = find(root, "Set up your first account")
        if button is not None:
            tap(button)
            continue
        # fill in each empty box once: the address, any password (the demo server takes any), your name
        filled = False
        for n in nodes(root):
            if not n.get("class", "").endswith("EditText"):
                continue
            label = " ".join((c.get("text") or "") + " " + (c.get("content-desc") or "") for c in n.iter("node")).lower()
            label += " " + (n.get("hint") or "").lower()
            value = None
            if "email address" in label or ("@" not in label and "email" in label and "signature" not in label):
                value = "demo@example.com"
            elif "password" in label or n.get("password") == "true":
                value = "demo1234"
            elif "your name" in label:
                value = "Demo"
            if value is None or value in done:
                continue
            tap(n)
            shell("input text " + value)
            time.sleep(1)
            done.add(value)
            shell("input keyevent KEYCODE_BACK")  # the keyboard away, so Next is reachable
            time.sleep(1)
            filled = True
            break
        if filled:
            continue
        step = find(root, "Next", "Continue", "Done", "Finish", "Sign in", "Allow", "Don't allow", "Not now", "Skip", "OK")
        if step is not None:
            tap(step)
            continue
        time.sleep(2)
    print("seed: couldn't add the demo account")
    raise SystemExit(1)


if __name__ == "__main__":
    main()
