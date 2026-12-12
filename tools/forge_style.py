"""Стиль кузни v5 - по гайду пользователя и картинке «со всех сторон»: приглушённая палитра (графит #2D2C33, бронза #8C5A32,
бордо #5E2323), БЕЗ шума, чёткие фаски, заклёпки, бронзовые угловые накладки, стальные трубы, медные решётки.
python3 tools/forge_style.py --apply   - записать плитки и модели малых блоков (кузню/горн строят gen_giant_forge и gen_summon_furnace)"""
import json, math, os, sys
from PIL import Image

# ---- палитра по гайду ----
K = (27, 26, 30); PD = (36, 35, 41); P = (45, 44, 51); PL = (67, 66, 75); PS = (87, 86, 97); PH = (122, 121, 133)
RV = (158, 158, 168)                                   # заклёпка (светлая точка)
MR0 = (36, 27, 31); MR1 = (55, 42, 46); MR2 = (74, 58, 62)   # тёплый «ржавый графит» плит печи и основания
BR0 = (74, 46, 27); BR1 = (140, 90, 50); BR2 = (184, 125, 75); BR3 = (212, 158, 106)  # бронза
RD0 = (70, 26, 28); RD1 = (94, 35, 35); RD2 = (125, 50, 46)                          # бордо
CU0 = (112, 58, 36); CU1 = (178, 100, 60); CU2 = (214, 134, 84); CU3 = (240, 172, 112)  # медь
G0 = (122, 86, 38); G1 = (192, 148, 66); G2 = (230, 188, 98); G3 = (250, 222, 142)    # золото панелей
LV0 = (150, 48, 18); LV1 = (214, 96, 26); LV2 = (244, 150, 42); LV3 = (255, 214, 98)  # лава/огонь
SP0 = (92, 92, 104); SP1 = (136, 136, 148); SP2 = (178, 178, 190)                    # стальные трубы
WH = (222, 224, 216)


class Cv:
    def __init__(self, w=16, h=16):
        self.w, self.h = w, h
        self.im = Image.new('RGBA', (w, h), (0, 0, 0, 255))

    def dot(self, x, y, c):
        if 0 <= x < self.w and 0 <= y < self.h:
            self.im.putpixel((x, y), tuple(c) + (255,))

    def rect(self, x0, y0, x1, y1, c):
        for y in range(y0, y1 + 1):
            for x in range(x0, x1 + 1):
                self.dot(x, y, c)

    def bevel(self, x0, y0, x1, y1, hi, lo):
        self.rect(x0, y0, x1, y0, hi); self.rect(x0, y0, x0, y1, hi)
        self.rect(x0, y1, x1, y1, lo); self.rect(x1, y0, x1, y1, lo)

    def rivet(self, x, y):
        self.dot(x, y, RV); self.dot(x + 1, y, PD); self.dot(x, y + 1, PD)

    def circle(self, cx, cy, r, c):
        for y in range(self.h):
            for x in range(self.w):
                if (x - cx) ** 2 + (y - cy) ** 2 <= r * r + 0.5:
                    self.dot(x, y, c)

    def slice(self, i):
        return self.im.crop((i * 16, 0, i * 16 + 16, 16))


def plate_bronze(cv, x0, y0, x1, y1):
    """угловая бронзовая накладка с заклёпками"""
    cv.rect(x0, y0, x1, y1, BR1)
    cv.rect(x0, y0, x1, y0, BR2); cv.rect(x0, y0, x0, y1, BR2)
    cv.rect(x0, y1, x1, y1, BR0); cv.rect(x1, y0, x1, y1, BR0)
    cv.dot(x0 + 1, y0 + 1, BR3); cv.dot(x1 - 1, y1 - 1, BR0)


def plate_gold(cv, x0, y0, x1, y1):
    cv.rect(x0, y0, x1, y1, G1)
    cv.rect(x0, y0, x1, y0, G3); cv.rect(x0, y0, x0, y1, G2)
    cv.rect(x0, y1, x1, y1, G0); cv.rect(x1, y0, x1, y1, G0)
    cv.dot(x0 + 1, y0 + 1, G0); cv.dot(x1 - 1, (y0 + y1) // 2, G0)


def lava_slot(cv, x0, x1, y0, y1):
    n = y1 - y0
    for y in range(y0, y1 + 1):
        t = (y - y0) / max(1, n)
        for x in range(x0, x1 + 1):
            c = LV0 if t < 0.2 else LV1 if t < 0.55 else LV2 if t < 0.85 else LV3
            if (x + y) % 5 == 0 and 0.25 < t < 0.85:
                c = LV1 if t < 0.55 else LV2
            cv.dot(x, y, c)


def maroon(cv, x0=0, y0=0, x1=15, y1=15):
    cv.rect(x0, y0, x1, y1, MR1)
    cv.rect(x0, y0, x1, y0, K); cv.rect(x0, y1, x1, y1, K)
    cv.rect(x0 + 1, y0 + 1, x1 - 1, y0 + 1, MR2); cv.rect(x0 + 1, y0 + 1, x0 + 1, y1 - 1, MR2)
    cv.rect(x0 + 1, y1 - 1, x1 - 1, y1 - 1, MR0); cv.rect(x1 - 1, y0 + 1, x1 - 1, y1 - 1, MR0)
    cv.rect(x0, y0, x0, y1, K); cv.rect(x1, y0, x1, y1, K)


def graphite(cv, base=P, hi=PL, lo=PD):
    cv.rect(0, 0, 15, 15, base)
    cv.rect(0, 0, 15, 0, K); cv.rect(0, 15, 15, 15, K); cv.rect(0, 0, 0, 15, K); cv.rect(15, 0, 15, 15, K)
    cv.rect(1, 1, 14, 1, hi); cv.rect(1, 1, 1, 14, hi)
    cv.rect(1, 14, 14, 14, lo); cv.rect(14, 1, 14, 14, lo)


def steel_pipe_v(cv, x0, x1, y0, y1):
    w = x1 - x0 + 1
    for x in range(x0, x1 + 1):
        t = (x - x0) / max(1, w - 1)
        c = SP0 if t < 0.2 else SP1 if t < 0.45 else SP2 if t < 0.6 else SP1 if t < 0.85 else SP0
        cv.rect(x, y0, x, y1, c)


def steel_pipe_h(cv, x0, x1, y0, y1):
    h = y1 - y0 + 1
    for y in range(y0, y1 + 1):
        t = (y - y0) / max(1, h - 1)
        c = SP0 if t < 0.2 else SP1 if t < 0.45 else SP2 if t < 0.6 else SP1 if t < 0.85 else SP0
        cv.rect(x0, y, x1, y, c)


def flange(cv, x0, y0, x1, y1):
    cv.rect(x0, y0, x1, y1, SP1); cv.bevel(x0, y0, x1, y1, SP2, SP0)
    cx, cy = (x0 + x1) // 2, (y0 + y1) // 2
    cv.dot(cx, cy, PD); cv.dot(cx + 1, cy, PD)


def vent(cv, x0, y0, x1, y1, frame=SP1):
    cv.rect(x0, y0, x1, y1, frame); cv.bevel(x0, y0, x1, y1, SP2, SP0)
    for x in range(x0 + 1, x1):
        cv.rect(x, y0 + 1, x, y1 - 1, K if (x - x0) % 2 else frame)


def cu_window(cv, x0, y0, x1, y1):
    cv.rect(x0, y0, x1, y1, CU1); cv.bevel(x0, y0, x1, y1, CU3, CU0)
    for x in range(x0 + 1, x1):
        c = K if (x - x0) % 2 == 0 else CU2
        for y in range(y0 + 1, y1):
            cv.dot(x, y, c)
    cv.rect(x0 + 1, y1 - 1, x1 - 1, y1 - 1, CU1)


# ---------------- плитки ----------------
def make(name):
    """возвращает Image 16x16"""
    cv = Cv()
    if name == 'plinth':
        cv.rect(0, 0, 15, 15, K)
        cv.rect(0, 1, 15, 5, PL); cv.rect(0, 1, 15, 1, PS); cv.rect(0, 5, 15, 5, P)
        cv.rect(0, 7, 15, 13, MR1); cv.rect(0, 7, 15, 7, MR2); cv.rect(0, 13, 15, 13, MR0)
        cv.rect(0, 14, 15, 14, PL); cv.rect(0, 15, 15, 15, K)
        for x in (3, 11):
            cv.rivet(x, 3); cv.rivet(x, 10)
    elif name == 'plinth_vent':
        cv = Cv(); cv.im = make('plinth')
        cv.rect(3, 7, 12, 13, K)
        cv.rect(4, 8, 11, 12, PS)
        for x in range(4, 12):
            if (x - 4) % 2:
                cv.rect(x, 8, x, 12, K)
        cv.rect(4, 8, 11, 8, PH)
    elif name == 'plate_top':
        cv.rect(0, 0, 15, 15, PD); cv.bevel(0, 0, 15, 15, PL, K)
        cv.rect(7, 1, 8, 14, P); cv.rect(1, 7, 14, 8, P)
        cv.rect(7, 1, 7, 14, K); cv.rect(1, 7, 14, 7, K)
        for x, y in ((3, 3), (11, 3), (3, 11), (11, 11)):
            cv.rivet(x, y)
    elif name == 'bronze':
        cv.rect(0, 0, 15, 15, K)
        cv.rect(1, 1, 14, 14, BR1)
        cv.rect(1, 1, 14, 1, BR2); cv.rect(1, 1, 1, 14, BR2)
        cv.rect(2, 14, 14, 14, BR0); cv.rect(14, 2, 14, 14, BR0)
        cv.rect(6, 6, 9, 9, BR0); cv.rect(7, 7, 8, 8, BR1); cv.dot(7, 7, BR3)
        cv.dot(3, 3, BR3); cv.dot(12, 12, BR0)
    elif name == 'body':
        maroon(cv)
        cv.rect(7, 2, 7, 13, MR0); cv.rect(8, 2, 8, 13, MR2)
        cv.rect(2, 7, 13, 7, MR0); cv.rect(2, 8, 13, 8, MR2)
        for x, y in ((3, 3), (11, 3), (3, 11), (11, 11)):
            cv.rivet(x, y)
    elif name == 'cu_window':
        maroon(cv); cu_window(cv, 2, 3, 13, 12)
    elif name == 'door1':
        maroon(cv)
        cv.rect(1, 2, 14, 14, PS); cv.rect(2, 3, 13, 13, K)
        for x0 in (3, 7, 10):
            lava_slot(cv, x0, x0 + 1, 4, 12)
        lava_slot(cv, 12, 12, 4, 12)
        cv.rect(1, 2, 14, 3, PL)
    elif name == 'st_vent':
        maroon(cv); vent(cv, 3, 4, 12, 11)
        cv.rivet(2, 13); cv.rivet(12, 13)
    elif name == 'panel1':
        maroon(cv)
        cv.rect(1, 2, 14, 13, CU1); cv.bevel(1, 2, 14, 13, CU3, CU0)
        cv.rect(2, 3, 13, 12, G1); cv.bevel(2, 3, 13, 12, G3, G0)
        cv.rect(4, 6, 11, 9, (40, 14, 12))
        for x, y in ((5, 7), (6, 7), (8, 6), (8, 8), (9, 7), (10, 8)):
            cv.dot(x, y, RD2)
    elif name == 'hearth':
        graphite(cv, base=PS, hi=PH, lo=PL)
        cv.rect(7, 2, 7, 13, PL)
        cv.rect(6, 7, 8, 8, PD); cv.dot(6, 7, K); cv.rivet(3, 3); cv.rivet(11, 11)
    elif name == 'hearth_front':
        graphite(cv)
        cv.rect(2, 3, 13, 12, CU1); cv.bevel(2, 3, 13, 12, CU3, CU0)
        for x in range(3, 13):
            c = LV1 if (x - 3) % 3 != 2 else CU0
            cv.rect(x, 4, x, 11, c)
        cv.rect(3, 4, 12, 4, LV2)
    elif name == 'hearth_top':
        cv.rect(0, 0, 15, 15, CU1); cv.bevel(0, 0, 15, 15, CU3, CU0)
        cv.rect(2, 2, 13, 13, K)
        cv.rect(3, 9, 12, 12, LV0); cv.rect(5, 11, 10, 12, LV1); cv.dot(7, 12, LV2); cv.dot(8, 12, LV3)
    elif name == 'basket':
        cv.rect(0, 0, 15, 15, G1)
        for x in range(16):
            if x % 5 in (0, 1):
                cv.rect(x, 2, x, 15, G0)
            elif x % 5 == 2:
                cv.rect(x, 2, x, 15, G2)
        cv.rect(0, 0, 15, 1, G3); cv.rect(0, 2, 15, 2, G0)
    elif name == 'basket_top':
        cv.rect(0, 0, 15, 15, G1); cv.bevel(0, 0, 15, 15, G3, G0)
        for x in range(2, 14, 3):
            cv.rect(x, 2, x, 13, G0); cv.rect(x + 1, 2, x + 1, 13, G2)
    elif name == 'slab':
        cv.rect(0, 0, 15, 15, PS)
        cv.rect(0, 0, 15, 0, K); cv.rect(0, 0, 0, 15, K); cv.rect(15, 0, 15, 15, K)
        cv.rect(1, 1, 14, 1, PH); cv.rect(1, 1, 1, 14, PH)
        cv.rect(6, 3, 8, 4, PD); cv.dot(6, 3, K); cv.dot(11, 2, RV); cv.dot(12, 2, PD)
        cv.rect(14, 1, 14, 14, PL)
    elif name == 'slab_top':
        cv.rect(0, 0, 15, 15, PS); cv.bevel(0, 0, 15, 15, PH, PL)
        cv.rect(7, 1, 7, 14, PL); cv.rect(8, 1, 8, 14, PH)
    elif name == 'hot':
        cv.rect(0, 0, 15, 15, LV2)
        cv.rect(0, 0, 15, 5, LV3); cv.rect(0, 11, 15, 15, LV1)
    elif name == 'copper_stub':
        cv.rect(0, 0, 15, 15, CU1)
        cv.rect(0, 0, 15, 2, CU3); cv.rect(0, 3, 15, 5, CU2)
        cv.rect(0, 7, 15, 8, G2); cv.rect(0, 7, 15, 7, G3)
        cv.rect(0, 10, 15, 12, CU1); cv.rect(0, 13, 15, 15, CU0)
    elif name == 'copper_cap':
        cv.rect(0, 0, 15, 15, CU2); cv.bevel(0, 0, 15, 15, CU3, CU0)
        cv.rect(3, 3, 12, 12, CU1); cv.bevel(3, 3, 12, 12, CU0, CU3)
        cv.rect(6, 6, 9, 9, BR1); cv.dot(6, 6, BR3)
    elif name == 'copper_rib':
        for x in range(16):
            c = CU2 if x % 3 == 0 else CU1 if x % 3 == 1 else CU0
            cv.rect(x, 0, x, 15, c)
        cv.rect(0, 0, 15, 0, CU3)
    elif name == 'chimney_black':
        cv.rect(0, 0, 15, 15, (30, 30, 36)); cv.bevel(0, 0, 15, 15, P, K)
    elif name == 'pillar':
        cv.rect(0, 0, 15, 15, PL); cv.rect(0, 0, 0, 15, K); cv.rect(15, 0, 15, 15, K)
        cv.rect(1, 0, 1, 15, PH); cv.rect(14, 0, 14, 15, P)
        cv.rivet(6, 2); cv.rivet(6, 12); cv.rect(0, 7, 15, 8, PD)
    elif name == 'pipe_steel':
        steel_pipe_v(cv, 0, 15, 0, 15)
    elif name == 'mesh':
        cv.rect(0, 0, 15, 15, PD); cv.bevel(0, 0, 15, 15, PL, K)
        for x in range(2, 14, 2):
            for y in range(2, 14, 2):
                cv.dot(x, y, K)
        cv.dot(11, 3, LV2); cv.dot(13, 3, RD2)
    elif name == 'lava':
        cv.rect(0, 0, 15, 15, LV1)
        for y in range(16):
            for x in range(16):
                t = (x * 3 + y * 5) % 11
                cv.dot(x, y, LV3 if t == 0 else LV2 if t < 4 else LV1 if t < 8 else LV0)
    # ----- правый бок печи (вид справа: слева «зад», справа «перёд») -----
    elif name == 'rs_bt':       # задний верх: медная решётка
        maroon(cv); cu_window(cv, 2, 3, 12, 11)
    elif name == 'rs_bb':       # задний низ: окошко с лавой в стальной раме
        maroon(cv)
        cv.rect(2, 4, 12, 13, SP1); cv.bevel(2, 4, 12, 13, SP2, SP0)
        cv.rect(4, 6, 10, 12, K)
        for x in (4, 7, 9):
            lava_slot(cv, x, x + 1 if x != 9 else x, 7, 12)
        cv.rect(12, 8, 14, 9, SP1); cv.rect(12, 8, 14, 8, SP2)
    elif name == 'rs_ft':       # передний верх: труба идёт от края и вниз
        maroon(cv)
        steel_pipe_h(cv, 0, 9, 4, 6); steel_pipe_v(cv, 8, 10, 4, 15)
        flange(cv, 6, 2, 12, 8)
    elif name == 'rs_fb':       # передний низ: конец трубы с фланцем
        maroon(cv)
        steel_pipe_v(cv, 8, 10, 0, 10); flange(cv, 5, 9, 13, 14)
    # ----- задняя стенка печи (вид сзади: слева +x) -----
    elif name == 'bk_lt':
        maroon(cv); steel_pipe_v(cv, 2, 4, 0, 15); flange(cv, 0, 6, 7, 11)
    elif name == 'bk_lb':
        maroon(cv); steel_pipe_v(cv, 2, 4, 0, 15); flange(cv, 0, 4, 7, 9)
        steel_pipe_h(cv, 7, 15, 6, 7); vent(cv, 9, 4, 15, 11)
    elif name == 'bk_rt':
        maroon(cv)
        for y in (3, 8):
            steel_pipe_h(cv, 2, 13, y, y + 1); flange(cv, 0, y - 1, 3, y + 2); flange(cv, 12, y - 1, 15, y + 2)
    elif name == 'bk_rb':
        maroon(cv); cv.rivet(3, 3); cv.rivet(11, 11)
        cv.rect(7, 2, 7, 13, MR0)
    # ----- 2 клетки двери и панели: рисуем на 32x16 -----
    elif name in ('door_l', 'door_r', 'panel_l', 'panel_r'):
        wide = Cv(32, 16)
        for i in (0, 1):
            tmp = Cv(); maroon(tmp); wide.im.paste(tmp.im, (i * 16, 0))
        if name.startswith('door'):
            # стальной короб двери: тёмная рама, козырёк, узкие лавовые щели между чёрными прутьями
            wide.rect(6, 1, 25, 15, PS); wide.bevel(6, 1, 25, 15, PH, PL)
            wide.rect(7, 2, 24, 3, PL); wide.rect(7, 2, 24, 2, PH)
            wide.rect(8, 4, 23, 14, K)
            for x0 in (9, 13, 17, 21):
                lava_slot(wide, x0, x0 + 1, 5, 14)
            for x in (11, 12, 15, 16, 19, 20):
                wide.rect(x, 4, x, 14, PD if x % 4 in (3, 0) else P)
            wide.rect(8, 4, 23, 4, PD)
            # ручки
            wide.rect(3, 7, 5, 8, PS); wide.rect(26, 7, 28, 8, PS)
            plate_gold(wide, 1, 11, 6, 15); plate_gold(wide, 25, 11, 30, 15)
            plate_gold(wide, 4, 0, 9, 3); plate_gold(wide, 22, 0, 27, 3)
        else:
            wide.rect(2, 1, 29, 15, BR1); wide.bevel(2, 1, 29, 15, BR2, BR0)
            wide.rect(3, 2, 28, 14, G1); wide.bevel(3, 2, 28, 14, G2, G0)
            # верх: циферблат слева, шашечки, окошки
            wide.circle(8, 5, 2, G0); wide.circle(8, 5, 1, WH); wide.dot(9, 4, RD2)
            for x in range(13, 21):
                for y in (3, 4):
                    wide.dot(x, y, G2 if (x + y) % 2 == 0 else G0)
            wide.rect(22, 3, 25, 6, G0); wide.rect(23, 4, 24, 5, WH)
            # низ: бордовая вставка с золотым узором
            wide.rect(4, 8, 27, 13, RD1); wide.bevel(4, 8, 27, 13, RD2, RD0)
            for (a, b) in ((5, 11), (20, 26)):
                wide.rect(a, 9, b, 12, G2); wide.rect(a + 1, 10, b - 1, 11, RD0)
            wide.rect(13, 9, 18, 9, G1); wide.rect(12, 11, 19, 11, G1); wide.rect(14, 10, 17, 10, G2)
            wide.rect(13, 12, 14, 12, G1); wide.rect(17, 12, 18, 12, G1)
            plate_gold(wide, 0, 0, 5, 4); plate_gold(wide, 26, 0, 31, 4)
        return wide.slice(1 if name.endswith('_r') else 0)
    else:
        raise KeyError(name)
    return cv.im if isinstance(cv.im, Image.Image) else cv.im


def tile(name):
    im = make(name)
    return im


MATS = ['plinth', 'plinth_vent', 'plate_top', 'bronze', 'body', 'cu_window', 'door1', 'st_vent', 'panel1',
        'hearth', 'hearth_front', 'hearth_top', 'basket', 'basket_top', 'slab', 'slab_top', 'hot',
        'copper_stub', 'copper_cap', 'copper_rib', 'chimney_black', 'pipe_steel', 'mesh', 'lava', 'pillar',
        'rs_bt', 'rs_bb', 'rs_ft', 'rs_fb', 'bk_lt', 'bk_lb', 'bk_rt', 'bk_rb',
        'door_l', 'door_r', 'panel_l', 'panel_r']
ATLAS = 128   # 8x8 плиток


# ---------- боксы (зритель спереди: x слева направо, y вверх, z вглубь; перед z=0) ----------
def corners(x0, x1, y0, y1, z0, z1, s=5):
    out = []
    for x in (x0, x1 - s):
        for y in (y0, y1 - s):
            for z in (z0, z1 - s):
                out.append((x, x + s, y, y + s, z, z + s, 'bronze', 'bronze'))
    return out


FORGE_BOXES = [
    # --- основание: стальной пояс, бордовая плита, решётка спереди, бронзовые уголки ---
    (52, 80, 0, 16, 1, 48, 'plinth', 'plate_top'),
    (0, 52, 0, 16, 1, 44, 'plinth', 'plate_top'),
    (32, 48, 0, 16, 0, 1, 'plinth_vent', 'plinth_vent'),
    # длинная медная труба вдоль задней стенки основания
    (20, 44, 5, 11, 44, 48, 'copper_stub', 'copper_stub'),
    (14, 20, 3, 13, 44, 48, 'copper_cap', 'copper_cap'), (44, 50, 3, 13, 44, 48, 'copper_cap', 'copper_cap'),
] + [
    (0, 6, 0, 6, 0, 6, 'bronze', 'bronze'), (74, 80, 0, 6, 0, 6, 'bronze', 'bronze'),
    (0, 6, 10, 16, 0, 6, 'bronze', 'bronze'), (74, 80, 10, 16, 0, 6, 'bronze', 'bronze'),
    (0, 6, 0, 6, 38, 44, 'bronze', 'bronze'), (74, 80, 0, 6, 42, 48, 'bronze', 'bronze'),
    (0, 6, 10, 16, 38, 44, 'bronze', 'bronze'), (74, 80, 10, 16, 42, 48, 'bronze', 'bronze'),
    # --- печь ---
    (48, 79, 16, 48, 14, 47, 'body', 'plate_top'),
    (48, 64, 16, 32, 12, 14, 'door_l', 'plate_top'), (64, 80, 16, 32, 12, 14, 'door_r', 'plate_top'),
    (48, 64, 32, 48, 12, 14, 'panel_l', 'plate_top'), (64, 80, 32, 48, 12, 14, 'panel_r', 'plate_top'),
    (48, 51, 16, 48, 11, 14, 'pillar', 'pillar'), (77, 80, 16, 48, 11, 14, 'pillar', 'pillar'),
    # правая стенка: z 16..32 (перёд) / 32..48 (зад)
    (79, 80, 16, 32, 14, 32, 'rs_bb', 'plate_top'), (79, 80, 32, 48, 14, 32, 'rs_bt', 'plate_top'),
    (79, 80, 16, 32, 32, 48, 'rs_fb', 'plate_top'), (79, 80, 32, 48, 32, 48, 'rs_ft', 'plate_top'),
    # задняя стенка
    (64, 80, 16, 32, 47, 48, 'bk_lb', 'plate_top'), (64, 80, 32, 48, 47, 48, 'bk_lt', 'plate_top'),
    (48, 64, 16, 32, 47, 48, 'bk_rb', 'plate_top'), (48, 64, 32, 48, 47, 48, 'bk_rt', 'plate_top'),
    # верх: медное ребристое кольцо, труба, стальные трубы сзади
    (50, 78, 48, 52, 22, 46, 'copper_rib', 'copper_rib'),
    (56, 72, 52, 64, 26, 42, 'chimney_black', 'chimney_black'),
    (76, 79, 48, 60, 42, 45, 'pipe_steel', 'pipe_steel'),
    (58, 79, 57, 60, 42, 45, 'pipe_steel', 'pipe_steel'),
    (54, 58, 55, 60, 41, 46, 'copper_cap', 'copper_cap'),
    # --- горн и наковальня ---
    (10, 38, 16, 32, 10, 38, 'hearth', 'hearth_top'),
    (16, 32, 16, 32, 9, 10, 'hearth_front', 'hearth_front'),
    (14, 34, 32, 36, 14, 34, 'basket', 'basket_top'),
    (16, 18, 36, 40, 16, 18, 'hearth', 'hearth'), (30, 32, 36, 40, 16, 18, 'hearth', 'hearth'),
    (16, 18, 36, 40, 30, 32, 'hearth', 'hearth'), (30, 32, 36, 40, 30, 32, 'hearth', 'hearth'),
    (6, 44, 40, 48, 12, 36, 'slab', 'slab_top'),
    (14, 36, 48, 50, 18, 30, 'hot', 'hot'),
    (44, 48, 43, 48, 20, 25, 'copper_stub', 'copper_stub'),
    (38, 48, 20, 25, 24, 29, 'copper_stub', 'copper_stub'),
]

# горн призыва 3x3x3 (в ячейке (1,0,1) стоит Сердце кузни)
FURNACE_BOXES = [
    (0, 48, 0, 16, 1, 48, 'plinth', 'plate_top'),
    (16, 32, 0, 16, 0, 1, 'plinth_vent', 'plinth_vent'),
    (0, 5, 0, 5, 0, 5, 'bronze', 'bronze'), (43, 48, 0, 5, 0, 5, 'bronze', 'bronze'),
    (0, 5, 11, 16, 0, 5, 'bronze', 'bronze'), (43, 48, 11, 16, 0, 5, 'bronze', 'bronze'),
    (2, 46, 16, 44, 6, 46, 'body', 'plate_top'),
    (0, 16, 16, 32, 4, 6, 'cu_window', 'plate_top'), (16, 32, 16, 32, 4, 6, 'door1', 'plate_top'),
    (32, 48, 16, 32, 4, 6, 'st_vent', 'plate_top'),
    (0, 16, 32, 48, 4, 6, 'body', 'plate_top'), (16, 32, 32, 48, 4, 6, 'panel1', 'plate_top'),
    (32, 48, 32, 48, 4, 6, 'body', 'plate_top'),
    (0, 48, 44, 48, 0, 48, 'copper_rib', 'plate_top'),
    (0, 5, 40, 48, 0, 5, 'bronze', 'bronze'), (43, 48, 40, 48, 0, 5, 'bronze', 'bronze'),
    (0, 5, 40, 48, 43, 48, 'bronze', 'bronze'), (43, 48, 40, 48, 43, 48, 'bronze', 'bronze'),
]
FURNACE_BOXES = [b for b in FURNACE_BOXES if b[5] <= 48 and b[3] <= 48]


# ---------- малые блоки (горнило, сердце) в том же стиле ----------
def small_front(kind):
    cv = Cv()
    graphite(cv)
    if kind == 'crucible_front':
        cv.rect(0, 0, 15, 15, K); cv.rect(1, 1, 14, 14, P)
        cv.rect(1, 1, 14, 1, PL); cv.rect(1, 1, 1, 14, PL); cv.rect(1, 14, 14, 14, PD); cv.rect(14, 1, 14, 14, PD)
        cv.circle(5, 6, 2, G0); cv.circle(5, 6, 1, WH); cv.dot(6, 5, RD2)
        cv.rect(9, 4, 13, 7, K); cv.rect(9, 4, 13, 4, G1); cv.rect(10, 5, 12, 6, (40, 14, 12)); cv.dot(10, 5, RD2); cv.dot(12, 6, RD2)
        cv.rect(4, 10, 12, 13, CU1); cv.bevel(4, 10, 12, 13, CU3, CU0)
        for x in range(6, 12, 2):
            cv.rect(x, 11, x, 12, K)
    elif kind == 'crucible_side':
        cv.rect(5, 5, 10, 10, CU1); cv.bevel(5, 5, 10, 10, CU3, CU0); cv.rect(6, 6, 9, 9, PD)
        cv.rivet(3, 3); cv.rivet(11, 11)
    elif kind in ('heart_dormant', 'heart_active', 'heart_broken'):
        cv.rect(3, 3, 12, 12, BR1); cv.bevel(3, 3, 12, 12, BR2, BR0)
        cv.rect(4, 4, 11, 11, K)
        if kind == 'heart_dormant':
            cv.rect(5, 5, 10, 10, RD0); cv.rect(6, 6, 9, 9, RD1); cv.dot(6, 6, RD2); cv.dot(7, 6, RD2)
        elif kind == 'heart_broken':
            cv.rect(5, 5, 10, 10, PD)
            for x, y in ((5, 5), (6, 6), (7, 7), (8, 8), (9, 9), (10, 10), (8, 7), (7, 9)):
                cv.dot(x, y, RD0)
    return cv.im


def apply_small_blocks():
    R = 'src/main/resources/assets/echoes/'
    T = R + 'textures/block/'
    small_front('crucible_front').save(T + 'forge_crucible_front.png')
    small_front('crucible_side').save(T + 'forge_crucible_side.png')
    make('mesh').save(T + 'forge_crucible_top.png')
    make('bronze').save(T + 'forge_cap.png')
    small_front('heart_dormant').save(T + 'forge_heart_dormant.png')
    small_front('heart_broken').save(T + 'forge_heart_broken.png')
    frames = Image.new('RGBA', (16, 16 * 8))
    for f in range(8):
        cv = Cv(); graphite(cv)
        cv.rect(3, 3, 12, 12, BR1); cv.bevel(3, 3, 12, 12, BR2, BR0); cv.rect(4, 4, 11, 11, K)
        k = [0, 1, 2, 3, 3, 2, 1, 0][f]
        cv.rect(5, 5, 10, 10, LV0); cv.rect(6, 6, 9, 9, LV1)
        cv.rect(7, 7, 8, 8, LV2 if k < 2 else LV3)
        if k >= 2:
            cv.rect(6, 6, 9, 6, LV2); cv.rect(6, 9, 9, 9, LV2)
        frames.paste(cv.im, (0, 16 * f))
    frames.save(T + 'forge_heart_active.png')

    def cap_el(x, y, z):
        o = 0.5
        f = {d: {'uv': [3, 3, 13, 13], 'texture': '#cap'} for d in ('north', 'south', 'east', 'west', 'up', 'down')}
        return {'from': [x - o, y - o, z - o], 'to': [x + 4 - o, y + 4 - o, z + 4 - o], 'faces': f}
    caps = [cap_el(x, y, z) for x in (0.5, 11.5) for y in (0.5, 11.5) for z in (0.5, 11.5)]

    def body_el(faces):
        return {'from': [0, 0, 0], 'to': [16, 16, 16],
                'faces': {d: {'uv': [0, 0, 16, 16], 'texture': t} for d, t in faces.items()}}
    mdl = R + 'models/block/'
    for name in ('forge_heart_dormant', 'forge_heart_active', 'forge_heart_broken'):
        faces = {d: '#t' for d in ('north', 'south', 'east', 'west', 'up', 'down')}
        json.dump({'textures': {'t': 'echoes:block/' + name, 'cap': 'echoes:block/forge_cap', 'particle': 'echoes:block/' + name},
                   'elements': [body_el(faces)] + (caps if name != 'forge_heart_broken' else caps[:5])},
                  open(mdl + name + '.json', 'w'))
    faces = {'north': '#front', 'south': '#side', 'east': '#side', 'west': '#side', 'up': '#top', 'down': '#side'}
    json.dump({'textures': {'front': 'echoes:block/forge_crucible_front', 'side': 'echoes:block/forge_crucible_side',
                            'top': 'echoes:block/forge_crucible_top', 'cap': 'echoes:block/forge_cap',
                            'particle': 'echoes:block/forge_crucible_side'},
               'elements': [body_el(faces)] + caps}, open(mdl + 'forge_crucible.json', 'w'))
    print('small blocks ok')


if __name__ == '__main__' and '--apply' in sys.argv:
    apply_small_blocks()
