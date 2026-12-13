"""Плитки, нарисованные вручную построчно (16x16), палитра из гайда пользователя.
Каждый символ - один пиксель. Подменяют плитки его атласа с тем же номером (см. gen_giant_forge.atlas_image)."""
from PIL import Image

PAL = {
    '.': (27, 26, 30), 'd': (36, 35, 41), 'p': (45, 44, 51), 'l': (67, 66, 75), 's': (87, 86, 97), 'h': (122, 121, 133),
    'r': (170, 170, 180), 'n': (36, 27, 31), 'm': (55, 42, 46), 'M': (74, 58, 62),
    'b': (74, 46, 27), 'B': (140, 90, 50), 'c': (184, 125, 75), 'C': (212, 158, 106),
    'u': (112, 58, 36), 'U': (178, 100, 60), 'v': (214, 134, 84), 'V': (240, 172, 112),
    'g': (122, 86, 38), 'G': (192, 148, 66), 'H': (230, 188, 98), 'J': (250, 222, 142),
    'x': (150, 48, 18), 'y': (214, 96, 26), 'z': (244, 150, 42), 'w': (255, 214, 98),
    'o': (70, 26, 28), 'O': (94, 35, 35), 'q': (125, 50, 46), 'W': (222, 224, 216),
}


def parse(rows):
    assert len(rows) == 16, len(rows)
    im = Image.new('RGBA', (16, 16))
    for y, row in enumerate(rows):
        assert len(row) == 16, (y, row, len(row))
        for x, ch in enumerate(row):
            im.putpixel((x, y), PAL[ch] + (255,))
    return im


def slot_rows():
    """лавовые щели двери: по строкам r5..r13, 3 щели по 2 пикселя и 2 прутка"""
    cols = ['dd', 'oo', 'oo', 'xx', 'xy', 'yy', 'yz', 'zz', 'zw']
    cols2 = ['dd', 'oq', 'oo', 'xx', 'yx', 'yy', 'zy', 'zz', 'wz']
    cols3 = ['dd', 'oo', 'qo', 'xy', 'xx', 'yz', 'yy', 'zw', 'zz']
    out = []
    for a, b, c in zip(cols, cols2, cols3):
        out.append(a + 'p' + b + 'p' + c)
    return out


def door():
    sl = slot_rows()
    rows = [
        "................",
        ".MMMMMMMMMMMMMMn",
        ".mmmmbBBBBbmmmmn",
        ".mmbBBccccBBbmmn",
        ".mbBcddddddbBbmn",
    ]
    for r in sl:
        rows.append(".mbB" + r + "Bbmn")
    rows += [".mbBccccccccBbmn", ".nnnnnnnnnnnnnn."]
    return parse(rows)


def panel():
    rows = [
        "................",
        ".cccccccccccccb.",
        ".cBBBBBBBBBBBBb.",
        ".cBJJJJJJJJJJgb.",
        ".cBJgggGHGHGHgb.",
        ".cBJgWWqGgHgHgb.",
        ".cBJgWWWGHgqgGb.",
        ".cBJgggGGGHGGgb.",
        ".cBJGGGGGGGGGgb.",
        ".cBJOOOOOOOOOgb.",
        ".cBJOHHOqOHHOgb.",
        ".cBJOHOOHOOHOgb.",
        ".cBJOOOOOOOOOgb.",
        ".cBgggggggggggb.",
        ".bBBBBBBBBBBBBb.",
        "................",
    ]
    return parse(rows)


def plinth():
    rows = [
        "................",
        ".ssssssssssssss.",
        ".llllllllllllll.",
        ".llrdllllllrdll.",
        ".lllllllllllsll.",
        ".pppppppppppppp.",
        ".dddddddddddddd.",
        "................",
        ".MMMMMMMMMMMMMM.",
        ".mmrdmmmmMmrdmm.",
        ".mmmmmmmmMMmmmm.",
        ".mmmmmmmmmmmmmm.",
        ".mmrdmmmmmmrdmm.",
        ".nnnnnnnnnnnnnn.",
        ".llllllllllllll.",
        "................",
    ]
    return parse(rows)


def slab():
    rows = [
        "................",
        ".hhhhhhhhhhhhhh.",
        ".ssssssssssssss.",
        ".sssssdddssssrd.",
        ".sssssdddsssss..",
        ".sssssssssssssl.",
        ".sllllllllllllp.",
        ".pppppppppppppp.",
        "................",
        ".hhhhhhhhhhhhhh.",
        ".ssssssssssssss.",
        ".ssssssssssssss.",
        ".ssssssssssssss.",
        ".ssssssssssssss.",
        ".llllllllllllll.",
        "................",
    ]
    return parse(rows)


def pipe():
    rows = ["................"] * 16
    rows = [list(r) for r in rows]
    for y in range(16):
        for x in range(16):
            rows[y][x] = 'd' if y in (0, 15) else 'p'
    shade = {4: 'd', 5: 'V', 6: 'v', 7: 'v', 8: 'U', 9: 'U', 10: 'u', 11: 'b', 12: 'd'}
    for y, ch in shade.items():
        for x in range(16):
            rows[y][x] = ch
    ring = {4: 'b', 5: 'C', 6: 'C', 7: 'c', 8: 'c', 9: 'B', 10: 'B', 11: 'b', 12: 'b'}
    for y, ch in ring.items():
        for x in (1, 2, 13, 14):
            rows[y][x] = ch
        rows[y][0] = rows[y][0] if y in (4, 12) else rows[y][0]
    for y in range(5, 12):
        rows[y][1] = {5: 'J', 6: 'C', 7: 'C', 8: 'c', 9: 'c', 10: 'B', 11: 'b'}[y]
        rows[y][13] = {5: 'J', 6: 'C', 7: 'C', 8: 'c', 9: 'c', 10: 'B', 11: 'b'}[y]
    return parse([''.join(r) for r in rows])


TILES = {8: door, 9: panel, 0: plinth, 19: slab, 36: pipe}


def overlay(atlas):
    for idx, fn in TILES.items():
        atlas.paste(fn(), ((idx % 8) * 16, (idx // 8) * 16))
    return atlas
