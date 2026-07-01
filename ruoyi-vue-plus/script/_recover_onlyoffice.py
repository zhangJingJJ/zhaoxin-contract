#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Recover the OnlyOffice backend (com.ruoyi.onlyoffice.* + com.ruoyi.wps.*) from git
commit 4558ec5^ (the state before '去掉无用功能' deletion).

Git paths are prefixed with 'ruoyi-vue-plus/'; disk paths are relative to workspace root.
"""
import io
import os
import subprocess

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
REF = "4558ec5^"
GIT_PREFIX = "ruoyi-vue-plus/"

# list files at REF under the two packages within zxcm-contract
def git(args):
    return subprocess.run(["git"] + args, cwd=ROOT, capture_output=True, text=True, encoding="utf-8")

res = git(["show", REF, "--name-only", "--pretty=format:"])
all_files = [l.strip() for l in res.stdout.splitlines() if l.strip()]

targets = [f for f in all_files if (
    f.startswith(GIT_PREFIX + "zxcm-contract/src/main/java/com/ruoyi/onlyoffice/")
    or f.startswith(GIT_PREFIX + "zxcm-contract/src/main/java/com/ruoyi/wps/")
)]

print(f"recovering {len(targets)} files...")
recovered = 0
for gitpath in targets:
    diskrel = gitpath[len(GIT_PREFIX):]  # zxcm-contract/...
    diskpath = os.path.join(ROOT, diskrel.replace("/", os.sep))
    content = git(["show", f"{REF}:{gitpath}"])
    if content.returncode != 0:
        print("  SKIP (not found): " + gitpath)
        continue
    os.makedirs(os.path.dirname(diskpath), exist_ok=True)
    with io.open(diskpath, "w", encoding="utf-8", newline="\n") as f:
        f.write(content.stdout)
    recovered += 1
print(f"recovered {recovered} files.")
