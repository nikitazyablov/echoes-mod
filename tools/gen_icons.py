"""Иконки предметов 16x16. Запуск из корня: python3 tools/gen_icons.py [preview.png]"""
import sys
from PIL import Image

K = {'o':(20,14,30),'d':(44,33,62),'m':(63,48,86),'l':(92,72,118),'h':(128,100,158),
     'W':(232,224,206),'w':(188,176,162),'v':(128,114,112),
     'k':(120,36,150),'c':(200,64,214),'p':(240,130,240),'C':(255,222,255),
     'A':(222,255,252),'B':(148,240,238),'s':(52,132,190),'n':(42,38,92),
     '1':(58,8,80),'2':(108,20,136),'3':(160,36,186),'4':(210,70,220),'5':(244,138,240),'6':(255,226,255),
     'a':(28,20,38),'b':(52,40,70),'e':(86,68,110),'f':(130,106,156),'x':(112,90,92),'y':(176,154,140),
     't':(92,206,222),'u':(100,92,186),'z':(236,224,200),'r':(34,26,48)}

def mirror(half):
    return [r + r[::-1] for r in half]

ICONS = {
 'void_cuirass': mirror([
    "........", ".W......", ".wW.....", "..vWoo..", ".ohhhloW", "ohlmCmlw", "olmmmmvo", "oddddovk",
    "oWoWolWc", ".o.oohkC", "....olkp", "....odWc", "....olvk", "....omlv", "....oWwo", ".....ooo"]),
 'rift_anchor': mirror([
    ".....ooo", "....offf", "...ofeoo", "...ofo56", "...obeo4", "....obee", ".ooooofA", "ozzyyofA",
    ".oxxxoft", "ozo..oet", "oyzo.oet", "oxfo.oes", ".ofo.oes", "..ofooes", "...obffe", "....oooo"]),
 'echo_heart': [
    ".o............o.",
    "ozo..........ozo",
    "oyzo.oo..oo.ozyo",
    "oxyzoffooeeozyxo",
    ".oxyf65feeebyxo.",
    "ofxf6554e433bxbo",
    "ofe55444t3332ebo",
    "ofe5444tAt3322bo",
    "oee4443tAt3221bo",
    ".obe44tAt3221eo.",
    ".oabe33t1221eao.",
    "..oabe3221ebao..",
    "...oabe21ebao...",
    "....oabeebao....",
    ".....oatAao.....",
    "......osso......"],
 'rift_crystal': [
    "..........oo....",
    "....p....oAAo...",
    "........oABtso..",
    "...oo...oABtso..",
    "..oABo.oABBtsuo.",
    "..oBtsooABptsuo.",
    "..oBtsuoABkptuo.",
    "...otsuoABtksuop",
    "...otsuoABptsuo.",
    ".o..otuoBtktsno.",
    "ozo.ootoBtsuuozo",
    "ozyoffeoooooeyzo",
    "oyxefbbepcebfxyo",
    ".oebbaakcaaebbo.",
    "..oaabbaabbaao..",
    "....oooooooo...."],
 'rift_shard': [
    "..........oooo..",
    ".........oyzzyo.",
    "........oyoffoyo",
    "........ozfAtfzo",
    "........ozftsfzo",
    "........oyoffoyo",
    ".......oefoyzyo.",
    "......oefooooo..",
    ".....oefo.......",
    "....oefo........",
    "...oefoo........",
    "..oefoyzo.......",
    ".oefooxyo.......",
    "oefoyzoo........",
    "opo.oxyo........",
    ".o...oo........."],
}

sheet = Image.new('RGBA', (len(ICONS)*144, 144), (139,139,139,255))
for n, (name, rows) in enumerate(ICONS.items()):
    assert len(rows) == 16 and all(len(r) == 16 for r in rows), name
    im = Image.new('RGBA', (16,16), (0,0,0,0))
    for y, row in enumerate(rows):
        for x, ch in enumerate(row):
            if ch != '.': im.putpixel((x,y), K[ch] + (255,))
    im.save(f'src/main/resources/assets/echoes/textures/item/{name}.png')
    big = im.resize((128,128), Image.NEAREST)
    sheet.paste(big, (n*144+8, 8), big)
if len(sys.argv) > 1: sheet.save(sys.argv[1])
