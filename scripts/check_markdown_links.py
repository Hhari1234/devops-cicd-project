import os, re, pathlib
root = pathlib.Path('.')
md_files = [p for p in root.rglob('*.md') if 'oracleJdk' not in str(p)]
link_re = re.compile(r'\[[^\]]*\]\(([^)]+)\)')
broken = []
external = 0
checked = 0
for md in md_files:
    text = md.read_text(encoding='utf-8', errors='ignore')
    for m in link_re.finditer(text):
        target = m.group(1).strip()
        if target.startswith('http://') or target.startswith('https://') or target.startswith('mailto:'):
            external += 1
            continue
        # strip fragment
        path_part = target.split('#')[0].split('?')[0]
        if not path_part:
            continue
        checked += 1
        resolved = (md.parent / path_part).resolve()
        if not resolved.exists():
            broken.append((str(md), target))
print(f"checked={checked} external={external} broken={len(broken)}")
for f, t in broken:
    print(f"BROKEN: {f} -> {t}")
