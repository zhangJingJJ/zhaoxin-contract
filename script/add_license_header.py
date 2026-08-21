#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
为后端 Java 源码批量添加/更新统一版权头（幂等）。
Adds or refreshes a unified copyright header on backend Java sources. Idempotent.

策略 / Strategy:
- 头部文本读自 license-header.txt（UTF-8）。
- 若文件已含本公司版权块（以 ASCII 标记识别），先精确移除旧块再写入新块。
- 版权块统一置于文件最顶部（行业惯例，避免与已有注释/包声明冲突）。
"""
import os
import re

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
HEADER_PATH = os.path.join(os.path.dirname(os.path.abspath(__file__)), "license-header.txt")

# 编码无关的 ASCII 标记，用于识别本公司版权块
MARKER = "Shanxi Zhaoxin Technology"

MODULES = [
    "ruoyi-admin", "ruoyi-framework", "ruoyi-system", "ruoyi-generator",
    "ruoyi-common", "ruoyi-tenant", "zxcm-contract", "zxcm-form",
    "zxcm-notify", "zxcm-workflow", "zxcm-third",
]


def load_header():
    with open(HEADER_PATH, "r", encoding="utf-8") as f:
        return f.read().replace("\r\n", "\n").rstrip("\n")


def strip_existing_header(text):
    """移除文件开头由本脚本写入的版权块（/* ... */，且块内含 MARKER）。"""
    m = re.match(r"\s*/\*.*?\*/\s*", text, flags=re.DOTALL)
    if m and MARKER in m.group(0):
        return text[m.end():]
    return text


def process_file(path, header):
    with open(path, "r", encoding="utf-8") as f:
        text = f.read().replace("\r\n", "\n")

    text = strip_existing_header(text)

    # 统一置于文件最顶部，避免与已有顶部注释或 package 声明位置冲突
    new_text = header + "\n\n" + text.lstrip("\n")

    with open(path, "w", encoding="utf-8", newline="\n") as f:
        f.write(new_text)


def main():
    header = load_header()
    count = 0
    for module in MODULES:
        mod_path = os.path.join(ROOT, module)
        if not os.path.isdir(mod_path):
            continue
        for dirpath, dirnames, filenames in os.walk(mod_path):
            if "target" in dirpath.split(os.sep):
                continue
            for name in filenames:
                if name.endswith(".java"):
                    process_file(os.path.join(dirpath, name), header)
                    count += 1
    print(f"Processed {count} Java files.")


if __name__ == "__main__":
    main()
