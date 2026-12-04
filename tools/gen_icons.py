"""Иконки предметов 16x16. Запуск из корня: python3 tools/gen_icons.py [preview.png]"""
import sys
from PIL import Image

K = {'o':(20,14,30),'d':(44,33,62),'m':(63,48,86),'l':(92,72,118),'h':(128,100,158),
     'W':(232,224,206),'w':(188,176,162),'v':(128,114,112),
     'k':(120,36,150),'c':(200,64,214),'p':(240,130,240),'C':(255,222,255),
     'A':(222,255,252),'t':(92,206,222),'u':(100,92,186),'z':(52,40,70),'r':(34,26,48)}

def mirror(half):
    return [r + r[::-1] for r in half]

ICONS = {
 'void_cuirass': mirror([
    "........", ".W......", ".wW.....", "..vWoo..", ".ohhhloW", "ohlmCmlw", "olmmmmvo", "oddddovk",
    "oWoWolWc", ".o.oohkC", "....olkp", "....odWc", "....olvk", "....omlv", "....oWwo", ".....ooo"]),
 'echo_heart': [
    "................", "...oo......oo...", "..oppo....occo..", ".opCCpo..occcko.",
    "opCCppcoocccckko", "opCpccccccccckko", "WpcccccttccckkkW", "oWcccctAAtcckkWo",
    ".ocWctAAAAtkWko.", ".okccctAAtckkko.", "..okcccttckkko..", "...okcccckkko...",
    "....okcckkko....", ".....okkkko.....", "......okko......", ".......oo......."],
 'rift_crystal': [
    ".......o........", "......oAo.......", "......oAto......", ".....oAAtto.....",
    ".....oAttto..o..", "..o..oAtptu.oAo.", ".oAo.oApttu.oAuo", ".oAtooAtptuoAtuo",
    ".oAtuoAttpuoAuo.", "..otuoAtptuotuo.", "..otuuApttuotuo.", "...ouuAttuuuuo..",
    "..ozzouttuuozzo.", ".ozzrzzoozzzrzzo", "..oorzzzzzzroo..", "....oooooooo...."],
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
