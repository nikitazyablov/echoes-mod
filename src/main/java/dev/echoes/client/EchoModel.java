package dev.echoes.client;

import dev.echoes.CorruptedEchoEntity;
import dev.echoes.EchoesMod;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;

public class EchoModel extends SinglePartEntityModel<CorruptedEchoEntity> {
    public static final EntityModelLayer LAYER = new EntityModelLayer(EchoesMod.id("corrupted_echo"), "main");

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart neck;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart tail1;
    private final ModelPart tail2;
    private final ModelPart tail3;
    private final ModelPart leftWing;
    private final ModelPart leftWingtip;
    private final ModelPart leftArm;
    private final ModelPart leftLeg;
    private final ModelPart rightWing;
    private final ModelPart rightWingtip;
    private final ModelPart rightArm;
    private final ModelPart rightLeg;

    public EchoModel(ModelPart root) {
        this.root = root;
        body = root.getChild("body");
        neck = body.getChild("neck");
        head = neck.getChild("head");
        jaw = head.getChild("jaw");
        tail1 = body.getChild("tail1");
        tail2 = tail1.getChild("tail2");
        tail3 = tail2.getChild("tail3");
        leftWing = body.getChild("left_wing");
        leftWingtip = leftWing.getChild("left_wingtip");
        leftArm = body.getChild("left_arm");
        leftLeg = body.getChild("left_leg");
        rightWing = body.getChild("right_wing");
        rightWingtip = rightWing.getChild("right_wingtip");
        rightArm = body.getChild("right_arm");
        rightLeg = body.getChild("right_leg");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();
        ModelPartData body = root.addChild("body", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-6f, -6f, -4f, 12f, 10f, 9f)
                        .uv(0, 128).cuboid(-5f, -4f, -5f, 10f, 1f, 1f)
                        .uv(0, 128).cuboid(-5f, -1f, -5f, 10f, 1f, 1f)
                        .uv(0, 128).cuboid(-5f, 2f, -5f, 10f, 1f, 1f)
                        .uv(0, 128).cuboid(-5f, -11f, 1f, 2f, 5f, 2f)
                        .uv(0, 128).cuboid(3f, -10f, 2f, 2f, 4f, 2f)
                        .uv(0, 0).cuboid(-4f, 4f, -3f, 8f, 6f, 7f),
                ModelTransform.pivot(0f, 0f, 0f));
        ModelPartData neck = body.addChild("neck", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-2f, -6f, -2f, 4f, 6f, 4f)
                        .uv(0, 192).cuboid(-2f, -4f, -3f, 4f, 1f, 1f),
                ModelTransform.pivot(0f, -6f, -2f));
        ModelPartData head = neck.addChild("head", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-4f, -5f, -8f, 8f, 5f, 10f)
                        .uv(128, 192).cuboid(-3f, 0f, -8f, 1f, 2f, 1f)
                        .uv(128, 192).cuboid(2f, 0f, -8f, 1f, 2f, 1f)
                        .uv(0, 192).cuboid(-3f, -3f, -9f, 2f, 1f, 1f)
                        .uv(0, 192).cuboid(1f, -3f, -9f, 2f, 1f, 1f)
                        .uv(0, 192).cuboid(-1f, -5f, -9f, 2f, 1f, 1f)
                        .uv(128, 192).cuboid(-5f, -8f, -1f, 2f, 4f, 2f)
                        .uv(128, 192).cuboid(3f, -8f, -1f, 2f, 4f, 2f)
                        .uv(128, 192).cuboid(-5f, -10f, 1f, 2f, 3f, 2f)
                        .uv(128, 192).cuboid(3f, -10f, 1f, 2f, 3f, 2f),
                ModelTransform.pivot(0f, -6f, 0f));
        ModelPartData jaw = head.addChild("jaw", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-3f, 1f, -8f, 6f, 2f, 8f)
                        .uv(0, 192).cuboid(-2f, 0f, -6f, 4f, 1f, 5f),
                ModelTransform.pivot(0f, 0f, 0f));
        ModelPartData tail1 = body.addChild("tail1", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-2f, -2f, 0f, 4f, 4f, 8f),
                ModelTransform.pivot(0f, 8f, 2f));
        ModelPartData tail2 = tail1.addChild("tail2", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-1f, -1f, 0f, 3f, 3f, 8f),
                ModelTransform.pivot(0f, 0f, 8f));
        ModelPartData tail3 = tail2.addChild("tail3", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-1f, -1f, 0f, 2f, 2f, 7f)
                        .uv(0, 128).cuboid(-2f, -2f, 6f, 4f, 4f, 4f),
                ModelTransform.pivot(0f, 0f, 8f));
        ModelPartData leftWing = body.addChild("left_wing", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(0f, -1f, -1f, 14f, 2f, 2f)
                        .uv(0, 64).cuboid(0f, 1f, 0f, 14f, 12f, 1f)
                        .uv(0, 192).cuboid(13f, -2f, -2f, 3f, 3f, 3f),
                ModelTransform.pivot(6f, -5f, 3f));
        ModelPartData leftWingtip = leftWing.addChild("left_wingtip", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(0f, -1f, -1f, 14f, 2f, 2f)
                        .uv(0, 64).cuboid(0f, 1f, 0f, 10f, 9f, 1f)
                        .uv(0, 128).cuboid(10f, 1f, 0f, 4f, 5f, 1f),
                ModelTransform.pivot(14f, 0f, 0f));
        ModelPartData leftArm = body.addChild("left_arm", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-1f, 0f, -2f, 4f, 9f, 4f)
                        .uv(0, 128).cuboid(2f, 2f, -1f, 2f, 4f, 2f)
                        .uv(0, 0).cuboid(-1f, 9f, -3f, 4f, 6f, 4f)
                        .uv(128, 192).cuboid(-1f, 15f, -3f, 1f, 4f, 1f)
                        .uv(128, 192).cuboid(2f, 15f, -3f, 1f, 4f, 1f),
                ModelTransform.pivot(7f, -3f, -1f));
        ModelPartData leftLeg = body.addChild("left_leg", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-2f, 0f, -2f, 4f, 8f, 4f),
                ModelTransform.pivot(3f, 9f, 0f));
        ModelPartData rightWing = body.addChild("right_wing", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-14f, -1f, -1f, 14f, 2f, 2f)
                        .uv(0, 64).cuboid(-14f, 1f, 0f, 14f, 12f, 1f)
                        .uv(0, 192).cuboid(-16f, -2f, -2f, 3f, 3f, 3f),
                ModelTransform.pivot(-6f, -5f, 3f));
        ModelPartData rightWingtip = rightWing.addChild("right_wingtip", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-14f, -1f, -1f, 14f, 2f, 2f)
                        .uv(0, 64).cuboid(-10f, 1f, 0f, 10f, 9f, 1f)
                        .uv(0, 128).cuboid(-14f, 1f, 0f, 4f, 5f, 1f),
                ModelTransform.pivot(-14f, 0f, 0f));
        ModelPartData rightArm = body.addChild("right_arm", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-3f, 0f, -2f, 4f, 9f, 4f)
                        .uv(0, 128).cuboid(-4f, 2f, -1f, 2f, 4f, 2f)
                        .uv(0, 0).cuboid(-3f, 9f, -3f, 4f, 6f, 4f)
                        .uv(128, 192).cuboid(0f, 15f, -3f, 1f, 4f, 1f)
                        .uv(128, 192).cuboid(-3f, 15f, -3f, 1f, 4f, 1f),
                ModelTransform.pivot(-7f, -3f, -1f));
        ModelPartData rightLeg = body.addChild("right_leg", ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-2f, 0f, -2f, 4f, 8f, 4f),
                ModelTransform.pivot(-3f, 9f, 0f));
        return TexturedModelData.of(modelData, 256, 256);
    }

    @Override
    public ModelPart getPart() {
        return root;
    }

    @Override
    public void setAngles(CorruptedEchoEntity entity, float limbAngle, float limbDistance,
                          float time, float headYaw, float headPitch) {
        root.traverse().forEach(ModelPart::resetTransform);
        int state = entity.getAttackState();
        boolean stunned = state == CorruptedEchoEntity.STUNNED;

        float flap = MathHelper.sin(time * 0.12f);
        body.pivotY += MathHelper.sin(time * 0.08f) * 1.5f;
        leftWing.yaw = -0.25f;
        rightWing.yaw = 0.25f;
        leftWing.roll = flap * 0.5f - 0.2f;
        rightWing.roll = -leftWing.roll;
        leftWingtip.roll = MathHelper.sin(time * 0.12f - 0.8f) * 0.45f;
        rightWingtip.roll = -leftWingtip.roll;

        neck.pitch = 0.2f;
        head.yaw = headYaw * MathHelper.RADIANS_PER_DEGREE;
        head.pitch = headPitch * MathHelper.RADIANS_PER_DEGREE - 0.2f;
        jaw.pitch = 0.1f + MathHelper.sin(time * 0.1f) * 0.05f;

        tail1.pitch = -0.4f;
        tail1.yaw = MathHelper.sin(time * 0.07f) * 0.25f;
        tail2.yaw = MathHelper.sin(time * 0.07f - 0.7f) * 0.3f;
        tail3.yaw = MathHelper.sin(time * 0.07f - 1.4f) * 0.35f;

        leftArm.pitch = -0.4f + flap * 0.1f;
        rightArm.pitch = leftArm.pitch;
        leftLeg.pitch = 0.6f;
        rightLeg.pitch = 0.6f;

        if (state == CorruptedEchoEntity.TELEGRAPH) {
            body.pitch = -0.3f;
            jaw.pitch = 0.6f;
            leftWing.roll = -0.8f;
            rightWing.roll = 0.8f;
        } else if (state == CorruptedEchoEntity.BEAM) {
            jaw.pitch = 0.8f;
        } else if (state == CorruptedEchoEntity.SLAM) {
            body.pitch = 0.4f;
            leftArm.pitch = -1.8f;
            rightArm.pitch = -1.8f;
        } else if (state == CorruptedEchoEntity.VOLLEY) {
            leftArm.roll = -1.2f;
            rightArm.roll = 1.2f;
        } else if (stunned) {
            neck.pitch = 0.9f;
            head.pitch = 0.5f;
            leftWing.roll = 0.7f;
            rightWing.roll = -0.7f;
        }
    }
}
