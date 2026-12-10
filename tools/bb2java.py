"""Конвертер Blockbench .bbmodel (box UV, повороты только по X) в Java-модель Minecraft.
python3 bb2java.py model.bbmodel ElderModel elder_bb   -> src/.../client/ElderModel.java + textures/entity/elder_bb.png"""
import sys, json, base64, os

src, cls, texname = sys.argv[1:4]
ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
d = json.load(open(src))
els = {e['uuid']: e for e in d['elements']}
W, H = d['resolution']['width'], d['resolution']['height']

def f(v):
    s = ('%.4f' % v).rstrip('0').rstrip('.')
    return (s if s not in ('', '-0') else '0') + 'F'

def ident(n):
    return ''.join(c if c.isalnum() else '_' for c in n)

lines = []
def emit(node, parent_var, parent_origin, ind):
    name = ident(node['name'])
    o = node['origin']; r = node['rotation']
    cubes = [els[c] for c in node['children'] if isinstance(c, str)]
    groups = [c for c in node['children'] if isinstance(c, dict)]
    expr = 'CubeListBuilder.create()'
    for e in cubes:
        u, v = e['uv_offset']
        sx, sy, sz = [e['to'][i] - e['from'][i] for i in range(3)]
        expr += '\n%s    .texOffs(%d, %d).addBox(%s, %s, %s, %s, %s, %s)' % (
            ind, u, v, f(e['from'][0] - o[0]), f(o[1] - e['to'][1]), f(e['from'][2] - o[2]), f(sx), f(sy), f(sz))
    po = (o[0] - parent_origin[0], parent_origin[1] - o[1], o[2] - parent_origin[2])
    pose = 'PartPose.offsetAndRotation(%s, %s, %s, %s, %s, %s)' % (
        f(po[0]), f(po[1]) if parent_var != 'root' else f(24 - o[1]), f(po[2]),
        'Mth.DEG_TO_RAD * %s' % f(-r[0]), 'Mth.DEG_TO_RAD * %s' % f(r[1]), 'Mth.DEG_TO_RAD * %s' % f(-r[2]))
    lines.append('%sPartDefinition %s = %s.addOrReplaceChild("%s", %s,\n%s    %s);' % (ind, name, parent_var, name, expr, ind, pose))
    for g in groups:
        emit(g, name, o, ind)

for n in d['outliner']:
    if isinstance(n, dict):
        emit(n, 'root', (0, 24, 0), '        ')
loose = [n for n in d['outliner'] if isinstance(n, str)]
if loose:
    emit({'name': 'statics', 'origin': [0, 0, 0], 'rotation': [0, 0, 0], 'children': loose}, 'root', (0, 24, 0), '        ')

body = '\n'.join(lines)
java = '''// Сгенерировано tools/bb2java.py из .bbmodel, править модель в Blockbench и перегенерировать
package dev.echoes.client;

import dev.echoes.EchoesMod;
import dev.echoes.NpcEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class %(cls)s extends HierarchicalModel<NpcEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(EchoesMod.id("%(tex)s"), "main");
    private final ModelPart root;

    public %(cls)s(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
%(body)s
        return LayerDefinition.create(mesh, %(w)d, %(h)d);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    private ModelPart part(String name) {
        return root.getChild(name);
    }

    @Override
    public void setupAnim(NpcEntity e, float limbSwing, float limbSwingAmount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        ModelPart bodyP = part("body");
        ModelPart head = bodyP.getChild("head");
        ModelPart armS = bodyP.getChild("arm_s");
        ModelPart armF = bodyP.getChild("arm_f");
        ModelPart legA = part("leg_a");
        ModelPart legB = part("leg_b");

        float breathe = Mth.sin(age * 0.07f);
        float walk = limbSwing * 0.6662f;
        float swing = limbSwingAmount;
        bodyP.xRot += breathe * 0.012f;
        head.xRot += Mth.clamp(pitch, -30f, 30f) * 0.0174533f;
        head.yRot += Mth.clamp(yaw, -50f, 50f) * 0.0174533f;
        if (e.isTalking()) {
            head.xRot += Mth.sin(age * 0.33f) * 0.05f;
            head.yRot += Mth.sin(age * 0.11f) * 0.08f;
            armF.xRot += -0.5f + Mth.sin(age * 0.21f) * 0.25f;
        }
        legA.xRot += Mth.cos(walk) * 1.1f * swing;
        legB.xRot += -Mth.cos(walk) * 1.1f * swing;
        armF.xRot += -Mth.cos(walk) * 0.7f * swing + breathe * 0.02f;
        armS.xRot += Mth.cos(walk) * 0.2f * swing;
    }
}
''' % dict(cls=cls, tex=texname, body=body, w=W, h=H)
out = os.path.join(ROOT, 'src/main/java/dev/echoes/client', cls + '.java')
open(out, 'w').write(java)
png = d['textures'][0]['source'].split(',', 1)[1]
open(os.path.join(ROOT, 'src/main/resources/assets/echoes/textures/entity', texname + '.png'), 'wb').write(base64.b64decode(png))
print('ok', out, len(lines), 'групп')
