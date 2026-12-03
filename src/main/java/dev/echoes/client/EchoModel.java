// Сгенерировано tools/gen_model.py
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
    private final ModelPart tail4;
    private final ModelPart tail5;
    private final ModelPart leftWing;
    private final ModelPart rightWing;
    private final ModelPart leftWingtip;
    private final ModelPart rightWingtip;
    private final ModelPart leftArm;
    private final ModelPart rightArm;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;

    public EchoModel(ModelPart root) {
        this.root = root;
        body = root.getChild("body");
        neck = root.getChild("body").getChild("neck");
        head = root.getChild("body").getChild("neck").getChild("neck2").getChild("head");
        jaw = root.getChild("body").getChild("neck").getChild("neck2").getChild("head").getChild("jaw");
        tail1 = root.getChild("body").getChild("tail1");
        tail2 = root.getChild("body").getChild("tail1").getChild("tail2");
        tail3 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3");
        tail4 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4");
        tail5 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5");
        leftWing = root.getChild("body").getChild("left_wing");
        rightWing = root.getChild("body").getChild("right_wing");
        leftWingtip = root.getChild("body").getChild("left_wing").getChild("left_wingtip");
        rightWingtip = root.getChild("body").getChild("right_wing").getChild("right_wingtip");
        leftArm = root.getChild("body").getChild("left_arm");
        rightArm = root.getChild("body").getChild("right_arm");
        leftLeg = root.getChild("body").getChild("left_leg");
        rightLeg = root.getChild("body").getChild("right_leg");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();
        ModelPartData body = root.addChild("body", ModelPartBuilder.create()
                        .uv(285, 0).cuboid(-6f, -6f, -11f, 12f, 12f, 10f)
                        .uv(353, 0).cuboid(-4f, -4f, -1f, 8f, 8f, 9f)
                        .uv(388, 0).cuboid(-6f, -5f, 8f, 12f, 10f, 7f)
                        .uv(72, 68).cuboid(-2f, -2f, -12f, 4f, 4f, 1f)
                        .uv(53, 58).cuboid(-3f, 5f, -9f, 6f, 2f, 6f)
                        .uv(232, 0).cuboid(-2f, -7f, -9f, 4f, 1f, 22f)
                        .uv(129, 45).cuboid(-7f, -3f, -10f, 1f, 10f, 1f)
                        .uv(134, 45).cuboid(6f, -3f, -10f, 1f, 10f, 1f)
                        .uv(35, 75).cuboid(-6f, 6f, -10f, 12f, 1f, 1f)
                        .uv(139, 45).cuboid(-7f, -3f, -7f, 1f, 10f, 1f)
                        .uv(144, 45).cuboid(6f, -3f, -7f, 1f, 10f, 1f)
                        .uv(62, 75).cuboid(-6f, 6f, -7f, 12f, 1f, 1f)
                        .uv(149, 45).cuboid(-7f, -3f, -4f, 1f, 10f, 1f)
                        .uv(154, 45).cuboid(6f, -3f, -4f, 1f, 10f, 1f)
                        .uv(89, 75).cuboid(-6f, 6f, -4f, 12f, 1f, 1f)
                        .uv(159, 45).cuboid(-9f, -8f, -11f, 4f, 5f, 6f)
                        .uv(443, 28).cuboid(-9f, -6f, 8f, 4f, 6f, 6f)
                        .uv(180, 45).cuboid(5f, -8f, -11f, 4f, 5f, 6f)
                        .uv(464, 28).cuboid(5f, -6f, 8f, 4f, 6f, 6f),
                ModelTransform.of(0f, 2f, 0f, 0f, 0f, 0f));
        ModelPartData crystal0 = body.addChild("crystal0", ModelPartBuilder.create()
                        .uv(340, 0).cuboid(-1.5f, -15f, -1.5f, 3f, 15f, 3f)
                        .uv(201, 45).cuboid(1.5f, -9f, -1f, 2f, 9f, 2f)
                        .uv(78, 58).cuboid(-3.5f, -6f, 0f, 2f, 6f, 2f),
                ModelTransform.of(0f, -5f, -7f, -0.35f, 0f, 0f));
        ModelPartData crystal1 = body.addChild("crystal1", ModelPartBuilder.create()
                        .uv(154, 28).cuboid(-1.5f, -11f, -1.5f, 3f, 11f, 3f)
                        .uv(87, 58).cuboid(1.5f, -6.6f, -1f, 2f, 6f, 2f)
                        .uv(331, 58).cuboid(-3.5f, -4.4f, 0f, 2f, 4f, 2f),
                ModelTransform.of(-3f, -5f, -3f, -0.35f, 0f, -0.35f));
        ModelPartData crystal2 = body.addChild("crystal2", ModelPartBuilder.create()
                        .uv(79, 28).cuboid(-1.5f, -12f, -1.5f, 3f, 12f, 3f)
                        .uv(409, 45).cuboid(1.5f, -7.2f, -1f, 2f, 7f, 2f)
                        .uv(340, 58).cuboid(-3.5f, -4.8f, 0f, 2f, 4f, 2f),
                ModelTransform.of(3f, -5f, -3f, -0.35f, 0f, 0.35f));
        ModelPartData crystal3 = body.addChild("crystal3", ModelPartBuilder.create()
                        .uv(269, 28).cuboid(-1.5f, -10f, -1.5f, 3f, 10f, 3f)
                        .uv(96, 58).cuboid(1.5f, -6f, -1f, 2f, 6f, 2f)
                        .uv(349, 58).cuboid(-3.5f, -4f, 0f, 2f, 4f, 2f),
                ModelTransform.of(0f, -5f, 2f, -0.35f, 0f, 0f));
        ModelPartData crystal4 = body.addChild("crystal4", ModelPartBuilder.create()
                        .uv(266, 45).cuboid(-1.5f, -7f, -1.5f, 3f, 7f, 3f)
                        .uv(358, 58).cuboid(1.5f, -4.2f, -1f, 2f, 4f, 2f)
                        .uv(213, 68).cuboid(-3.5f, -2.8f, 0f, 2f, 2f, 2f),
                ModelTransform.of(0f, -5f, 9f, -0.35f, 0f, 0f));
        ModelPartData crystal5 = body.addChild("crystal5", ModelPartBuilder.create()
                        .uv(167, 28).cuboid(-1.5f, -11f, -1.5f, 3f, 11f, 3f)
                        .uv(105, 58).cuboid(1.5f, -6.6f, -1f, 2f, 6f, 2f)
                        .uv(367, 58).cuboid(-3.5f, -4.4f, 0f, 2f, 4f, 2f),
                ModelTransform.of(-8f, -7f, -8f, -0.35f, 0f, -0.6f));
        ModelPartData crystal6 = body.addChild("crystal6", ModelPartBuilder.create()
                        .uv(180, 28).cuboid(-1.5f, -11f, -1.5f, 3f, 11f, 3f)
                        .uv(114, 58).cuboid(1.5f, -6.6f, -1f, 2f, 6f, 2f)
                        .uv(376, 58).cuboid(-3.5f, -4.4f, 0f, 2f, 4f, 2f),
                ModelTransform.of(8f, -7f, -8f, -0.35f, 0f, 0.6f));
        ModelPartData neck = body.addChild("neck", ModelPartBuilder.create()
                        .uv(92, 28).cuboid(-3f, -3f, -8f, 6f, 6f, 9f)
                        .uv(123, 58).cuboid(-3.5f, -3.5f, -5f, 7f, 7f, 1f)
                        .uv(83, 68).cuboid(-1f, -5f, -7f, 2f, 2f, 3f),
                ModelTransform.of(0f, -2f, -10f, -0.55f, 0f, 0f));
        ModelPartData neck2 = neck.addChild("neck2", ModelPartBuilder.create()
                        .uv(485, 28).cuboid(-2.5f, -2.5f, -6f, 5f, 5f, 7f)
                        .uv(259, 58).cuboid(-3f, -3f, -3f, 6f, 6f, 1f)
                        .uv(94, 68).cuboid(-1f, -5f, -5f, 2f, 3f, 2f),
                ModelTransform.of(0f, 0f, -8f, 0.25f, 0f, 0f));
        ModelPartData head = neck2.addChild("head", ModelPartBuilder.create()
                        .uv(427, 0).cuboid(-5f, -5f, -8f, 10f, 8f, 9f)
                        .uv(282, 28).cuboid(-4f, -3f, -16f, 8f, 5f, 8f)
                        .uv(385, 58).cuboid(-5.5f, -6f, -8f, 11f, 2f, 4f)
                        .uv(416, 58).cuboid(-1f, -6f, -16f, 2f, 3f, 3f)
                        .uv(427, 58).cuboid(-5.5f, -3f, -7f, 1f, 3f, 3f)
                        .uv(436, 58).cuboid(4.5f, -3f, -7f, 1f, 3f, 3f)
                        .uv(484, 68).cuboid(-4f, -3f, -8.5f, 2f, 2f, 1f)
                        .uv(491, 68).cuboid(2f, -3f, -8.5f, 2f, 2f, 1f)
                        .uv(498, 68).cuboid(-1f, -6f, -8.5f, 2f, 2f, 1f)
                        .uv(315, 28).cuboid(-3f, 2.2f, -15f, 6f, 1f, 12f)
                        .uv(222, 68).cuboid(-4f, 2f, -15.5f, 1f, 3f, 1f)
                        .uv(227, 68).cuboid(3f, 2f, -15.5f, 1f, 3f, 1f)
                        .uv(232, 68).cuboid(-4f, 2f, -13f, 1f, 3f, 1f)
                        .uv(237, 68).cuboid(3f, 2f, -13f, 1f, 3f, 1f)
                        .uv(242, 68).cuboid(-4f, 2f, -10.5f, 1f, 3f, 1f)
                        .uv(247, 68).cuboid(3f, 2f, -10.5f, 1f, 3f, 1f)
                        .uv(505, 68).cuboid(-2f, 2f, -16f, 1f, 2f, 1f)
                        .uv(0, 75).cuboid(1f, 2f, -16f, 1f, 2f, 1f),
                ModelTransform.of(0f, 0f, -6f, 0.35f, 0f, 0f));
        ModelPartData hornL = head.addChild("horn_l", ModelPartBuilder.create()
                        .uv(0, 45).cuboid(-1.5f, -1.5f, 0f, 3f, 3f, 9f),
                ModelTransform.of(4f, -4f, -2f, 0.55f, 0.35f, 0f));
        ModelPartData hornL2 = hornL.addChild("horn_l2", ModelPartBuilder.create()
                        .uv(279, 45).cuboid(-1f, -1f, 0f, 2f, 2f, 8f),
                ModelTransform.of(0f, 0f, 8f, 0.55f, 0f, 0f));
        ModelPartData tuskL = head.addChild("tusk_l", ModelPartBuilder.create()
                        .uv(418, 45).cuboid(-1f, -1f, -7f, 2f, 2f, 7f),
                ModelTransform.of(5f, 1f, -5f, 0.5f, -0.15f, 0f));
        ModelPartData hornR = head.addChild("horn_r", ModelPartBuilder.create()
                        .uv(25, 45).cuboid(-1.5f, -1.5f, 0f, 3f, 3f, 9f),
                ModelTransform.of(-4f, -4f, -2f, 0.55f, -0.35f, 0f));
        ModelPartData hornR2 = hornR.addChild("horn_r2", ModelPartBuilder.create()
                        .uv(300, 45).cuboid(-1f, -1f, 0f, 2f, 2f, 8f),
                ModelTransform.of(0f, 0f, 8f, 0.55f, 0f, 0f));
        ModelPartData tuskR = head.addChild("tusk_r", ModelPartBuilder.create()
                        .uv(437, 45).cuboid(-1f, -1f, -7f, 2f, 2f, 7f),
                ModelTransform.of(-5f, 1f, -5f, 0.5f, 0.15f, 0f));
        ModelPartData jaw = head.addChild("jaw", ModelPartBuilder.create()
                        .uv(466, 0).cuboid(-4f, 0f, -13f, 8f, 3f, 13f)
                        .uv(210, 45).cuboid(-3f, -0.8f, -12f, 6f, 1f, 10f)
                        .uv(5, 75).cuboid(-4f, -2f, -12.5f, 1f, 2f, 1f)
                        .uv(10, 75).cuboid(3f, -2f, -12.5f, 1f, 2f, 1f)
                        .uv(15, 75).cuboid(-4f, -2f, -9.5f, 1f, 2f, 1f)
                        .uv(20, 75).cuboid(3f, -2f, -9.5f, 1f, 2f, 1f)
                        .uv(25, 75).cuboid(-4f, -2f, -6.5f, 1f, 2f, 1f)
                        .uv(30, 75).cuboid(3f, -2f, -6.5f, 1f, 2f, 1f),
                ModelTransform.of(0f, 3f, -1f, 0.45f, 0f, 0f));
        ModelPartData leftWing = body.addChild("left_wing", ModelPartBuilder.create()
                        .uv(445, 58).cuboid(0f, -1.5f, -1.5f, 26f, 3f, 3f)
                        .uv(130, 0).cuboid(1f, 1f, 0f, 25f, 24f, 0f)
                        .uv(330, 0).cuboid(12f, 1f, -0.5f, 1f, 18f, 1f),
                ModelTransform.of(5f, -6f, -4f, 0f, -0.25f, -0.5f));
        ModelPartData leftWingtip = leftWing.addChild("left_wingtip", ModelPartBuilder.create()
                        .uv(252, 68).cuboid(0f, -1f, -1f, 30f, 2f, 2f)
                        .uv(321, 45).cuboid(-2.5f, -2.5f, -2.5f, 5f, 5f, 5f)
                        .uv(0, 0).cuboid(0f, 1f, 0f, 32f, 27f, 0f)
                        .uv(317, 68).cuboid(29f, -1f, -1f, 6f, 2f, 2f),
                ModelTransform.of(26f, 0f, 0f, 0f, -0.15f, 0.62f));
        ModelPartData leftFinger0 = leftWingtip.addChild("left_finger0", ModelPartBuilder.create()
                        .uv(116, 75).cuboid(0f, -0.5f, -0.5f, 24f, 1f, 1f),
                ModelTransform.of(2f, 0f, -0.6f, 0f, 0f, 1.25f));
        ModelPartData leftFinger1 = leftWingtip.addChild("left_finger1", ModelPartBuilder.create()
                        .uv(167, 75).cuboid(0f, -0.5f, -0.5f, 28f, 1f, 1f),
                ModelTransform.of(4f, 0f, -0.6f, 0f, 0f, 0.85f));
        ModelPartData leftFinger2 = leftWingtip.addChild("left_finger2", ModelPartBuilder.create()
                        .uv(226, 75).cuboid(0f, -0.5f, -0.5f, 30f, 1f, 1f),
                ModelTransform.of(6f, 0f, -0.6f, 0f, 0f, 0.45f));
        ModelPartData leftArm = body.addChild("left_arm", ModelPartBuilder.create()
                        .uv(193, 28).cuboid(-2f, 0f, -2.5f, 4f, 9f, 5f)
                        .uv(342, 45).cuboid(-2.5f, 1f, -3f, 5f, 4f, 6f),
                ModelTransform.of(7f, 1f, -8f, 0.25f, 0f, -0.45f));
        ModelPartData leftForearm = leftArm.addChild("left_forearm", ModelPartBuilder.create()
                        .uv(352, 28).cuboid(-2f, 0f, -2f, 4f, 9f, 4f)
                        .uv(456, 45).cuboid(-2.5f, 3f, -2.5f, 5f, 4f, 5f)
                        .uv(477, 45).cuboid(1f, 0f, 0f, 2f, 7f, 2f)
                        .uv(140, 58).cuboid(2f, 3f, -2f, 2f, 6f, 2f),
                ModelTransform.of(0f, 8f, 0f, -1f, 0f, 0.2f));
        ModelPartData leftHand = leftForearm.addChild("left_hand", ModelPartBuilder.create()
                        .uv(149, 58).cuboid(-3f, 0f, -3f, 6f, 3f, 5f),
                ModelTransform.of(0f, 9f, 0f, 0.2f, 0f, 0f));
        ModelPartData leftClaw0 = leftHand.addChild("left_claw0", ModelPartBuilder.create()
                        .uv(274, 58).cuboid(-0.5f, 0f, -1f, 1f, 5f, 2f),
                ModelTransform.of(-2.5f, 2f, -2f, -0.5f, 0f, 0.25f));
        ModelPartData leftClaw0b = leftClaw0.addChild("left_claw0b", ModelPartBuilder.create()
                        .uv(334, 68).cuboid(-0.5f, 0f, -0.5f, 1f, 3f, 1f),
                ModelTransform.of(0f, 5f, 0f, -0.6f, 0f, 0f));
        ModelPartData leftClaw1 = leftHand.addChild("left_claw1", ModelPartBuilder.create()
                        .uv(281, 58).cuboid(-0.5f, 0f, -1f, 1f, 5f, 2f),
                ModelTransform.of(0f, 2f, -2f, -0.5f, 0f, 0f));
        ModelPartData leftClaw1b = leftClaw1.addChild("left_claw1b", ModelPartBuilder.create()
                        .uv(339, 68).cuboid(-0.5f, 0f, -0.5f, 1f, 3f, 1f),
                ModelTransform.of(0f, 5f, 0f, -0.6f, 0f, 0f));
        ModelPartData leftClaw2 = leftHand.addChild("left_claw2", ModelPartBuilder.create()
                        .uv(288, 58).cuboid(-0.5f, 0f, -1f, 1f, 5f, 2f),
                ModelTransform.of(2.5f, 2f, -2f, -0.5f, 0f, -0.25f));
        ModelPartData leftClaw2b = leftClaw2.addChild("left_claw2b", ModelPartBuilder.create()
                        .uv(344, 68).cuboid(-0.5f, 0f, -0.5f, 1f, 3f, 1f),
                ModelTransform.of(0f, 5f, 0f, -0.6f, 0f, 0f));
        ModelPartData leftLeg = body.addChild("left_leg", ModelPartBuilder.create()
                        .uv(0, 28).cuboid(-2.5f, 0f, -3f, 5f, 10f, 6f)
                        .uv(50, 45).cuboid(-3f, 1f, -3.5f, 6f, 5f, 7f),
                ModelTransform.of(6f, 2f, 11f, -0.45f, 0f, -0.15f));
        ModelPartData leftShin = leftLeg.addChild("left_shin", ModelPartBuilder.create()
                        .uv(369, 28).cuboid(-1.5f, 0f, -2f, 3f, 9f, 4f)
                        .uv(172, 58).cuboid(-2f, 4f, -2.5f, 4f, 3f, 5f),
                ModelTransform.of(0f, 9f, 0f, 1.05f, 0f, 0f));
        ModelPartData leftFoot = leftShin.addChild("left_foot", ModelPartBuilder.create()
                        .uv(486, 45).cuboid(-2.5f, 0f, -4f, 5f, 3f, 6f)
                        .uv(103, 68).cuboid(-2.5f, 1f, -7f, 1f, 2f, 3f)
                        .uv(112, 68).cuboid(-0.5f, 1f, -7f, 1f, 2f, 3f)
                        .uv(121, 68).cuboid(1.5f, 1f, -7f, 1f, 2f, 3f),
                ModelTransform.of(0f, 9f, 0f, -0.5f, 0f, 0f));
        ModelPartData rightWing = body.addChild("right_wing", ModelPartBuilder.create()
                        .uv(0, 68).cuboid(-26f, -1.5f, -1.5f, 26f, 3f, 3f)
                        .uv(181, 0).cuboid(-26f, 1f, 0f, 25f, 24f, 0f)
                        .uv(335, 0).cuboid(-13f, 1f, -0.5f, 1f, 18f, 1f),
                ModelTransform.of(-5f, -6f, -4f, 0f, 0.25f, 0.5f));
        ModelPartData rightWingtip = rightWing.addChild("right_wingtip", ModelPartBuilder.create()
                        .uv(349, 68).cuboid(-30f, -1f, -1f, 30f, 2f, 2f)
                        .uv(365, 45).cuboid(-2.5f, -2.5f, -2.5f, 5f, 5f, 5f)
                        .uv(65, 0).cuboid(-32f, 1f, 0f, 32f, 27f, 0f)
                        .uv(414, 68).cuboid(-35f, -1f, -1f, 6f, 2f, 2f),
                ModelTransform.of(-26f, 0f, 0f, 0f, 0.15f, -0.62f));
        ModelPartData rightFinger0 = rightWingtip.addChild("right_finger0", ModelPartBuilder.create()
                        .uv(289, 75).cuboid(-24f, -0.5f, -0.5f, 24f, 1f, 1f),
                ModelTransform.of(-2f, 0f, -0.6f, 0f, 0f, -1.25f));
        ModelPartData rightFinger1 = rightWingtip.addChild("right_finger1", ModelPartBuilder.create()
                        .uv(340, 75).cuboid(-28f, -0.5f, -0.5f, 28f, 1f, 1f),
                ModelTransform.of(-4f, 0f, -0.6f, 0f, 0f, -0.85f));
        ModelPartData rightFinger2 = rightWingtip.addChild("right_finger2", ModelPartBuilder.create()
                        .uv(399, 75).cuboid(-30f, -0.5f, -0.5f, 30f, 1f, 1f),
                ModelTransform.of(-6f, 0f, -0.6f, 0f, 0f, -0.45f));
        ModelPartData rightArm = body.addChild("right_arm", ModelPartBuilder.create()
                        .uv(212, 28).cuboid(-2f, 0f, -2.5f, 4f, 9f, 5f)
                        .uv(386, 45).cuboid(-2.5f, 1f, -3f, 5f, 4f, 6f),
                ModelTransform.of(-7f, 1f, -8f, 0.25f, 0f, 0.45f));
        ModelPartData rightForearm = rightArm.addChild("right_forearm", ModelPartBuilder.create()
                        .uv(384, 28).cuboid(-2f, 0f, -2f, 4f, 9f, 4f)
                        .uv(0, 58).cuboid(-2.5f, 3f, -2.5f, 5f, 4f, 5f)
                        .uv(21, 58).cuboid(-3f, 0f, 0f, 2f, 7f, 2f)
                        .uv(191, 58).cuboid(-4f, 3f, -2f, 2f, 6f, 2f),
                ModelTransform.of(0f, 8f, 0f, -1f, 0f, -0.2f));
        ModelPartData rightHand = rightForearm.addChild("right_hand", ModelPartBuilder.create()
                        .uv(200, 58).cuboid(-3f, 0f, -3f, 6f, 3f, 5f),
                ModelTransform.of(0f, 9f, 0f, 0.2f, 0f, 0f));
        ModelPartData rightClaw0 = rightHand.addChild("right_claw0", ModelPartBuilder.create()
                        .uv(295, 58).cuboid(-0.5f, 0f, -1f, 1f, 5f, 2f),
                ModelTransform.of(-2.5f, 2f, -2f, -0.5f, 0f, 0.25f));
        ModelPartData rightClaw0b = rightClaw0.addChild("right_claw0b", ModelPartBuilder.create()
                        .uv(431, 68).cuboid(-0.5f, 0f, -0.5f, 1f, 3f, 1f),
                ModelTransform.of(0f, 5f, 0f, -0.6f, 0f, 0f));
        ModelPartData rightClaw1 = rightHand.addChild("right_claw1", ModelPartBuilder.create()
                        .uv(302, 58).cuboid(-0.5f, 0f, -1f, 1f, 5f, 2f),
                ModelTransform.of(0f, 2f, -2f, -0.5f, 0f, 0f));
        ModelPartData rightClaw1b = rightClaw1.addChild("right_claw1b", ModelPartBuilder.create()
                        .uv(436, 68).cuboid(-0.5f, 0f, -0.5f, 1f, 3f, 1f),
                ModelTransform.of(0f, 5f, 0f, -0.6f, 0f, 0f));
        ModelPartData rightClaw2 = rightHand.addChild("right_claw2", ModelPartBuilder.create()
                        .uv(309, 58).cuboid(-0.5f, 0f, -1f, 1f, 5f, 2f),
                ModelTransform.of(2.5f, 2f, -2f, -0.5f, 0f, -0.25f));
        ModelPartData rightClaw2b = rightClaw2.addChild("right_claw2b", ModelPartBuilder.create()
                        .uv(441, 68).cuboid(-0.5f, 0f, -0.5f, 1f, 3f, 1f),
                ModelTransform.of(0f, 5f, 0f, -0.6f, 0f, 0f));
        ModelPartData rightLeg = body.addChild("right_leg", ModelPartBuilder.create()
                        .uv(23, 28).cuboid(-2.5f, 0f, -3f, 5f, 10f, 6f)
                        .uv(77, 45).cuboid(-3f, 1f, -3.5f, 6f, 5f, 7f),
                ModelTransform.of(-6f, 2f, 11f, -0.45f, 0f, 0.15f));
        ModelPartData rightShin = rightLeg.addChild("right_shin", ModelPartBuilder.create()
                        .uv(401, 28).cuboid(-1.5f, 0f, -2f, 3f, 9f, 4f)
                        .uv(223, 58).cuboid(-2f, 4f, -2.5f, 4f, 3f, 5f),
                ModelTransform.of(0f, 9f, 0f, 1.05f, 0f, 0f));
        ModelPartData rightFoot = rightShin.addChild("right_foot", ModelPartBuilder.create()
                        .uv(30, 58).cuboid(-2.5f, 0f, -4f, 5f, 3f, 6f)
                        .uv(130, 68).cuboid(-2.5f, 1f, -7f, 1f, 2f, 3f)
                        .uv(139, 68).cuboid(-0.5f, 1f, -7f, 1f, 2f, 3f)
                        .uv(148, 68).cuboid(1.5f, 1f, -7f, 1f, 2f, 3f),
                ModelTransform.of(0f, 9f, 0f, -0.5f, 0f, 0f));
        ModelPartData tail1 = body.addChild("tail1", ModelPartBuilder.create()
                        .uv(46, 28).cuboid(-3f, -3f, 0f, 6f, 6f, 10f)
                        .uv(242, 58).cuboid(-3.5f, -3.5f, 4f, 7f, 7f, 1f)
                        .uv(157, 68).cuboid(-1f, -6f, 5f, 2f, 3f, 2f),
                ModelTransform.of(0f, -1f, 15f, -0.35f, 0f, 0f));
        ModelPartData tail2 = tail1.addChild("tail2", ModelPartBuilder.create()
                        .uv(123, 28).cuboid(-2.5f, -2.5f, 0f, 5f, 5f, 10f)
                        .uv(316, 58).cuboid(-3f, -3f, 4f, 6f, 6f, 1f)
                        .uv(166, 68).cuboid(-1f, -5.5f, 5f, 2f, 3f, 2f),
                ModelTransform.of(0f, 0f, 9f, 0.05f, 0f, 0f));
        ModelPartData tail3 = tail2.addChild("tail3", ModelPartBuilder.create()
                        .uv(231, 28).cuboid(-2f, -2f, 0f, 4f, 4f, 10f)
                        .uv(59, 68).cuboid(-2.5f, -2.5f, 4f, 5f, 5f, 1f)
                        .uv(175, 68).cuboid(-1f, -5f, 5f, 2f, 3f, 2f),
                ModelTransform.of(0f, 0f, 9f, 0.2f, 0f, 0f));
        ModelPartData tail4 = tail3.addChild("tail4", ModelPartBuilder.create()
                        .uv(416, 28).cuboid(-1.5f, -1.5f, 0f, 3f, 3f, 10f)
                        .uv(184, 68).cuboid(-2f, -2f, 4f, 4f, 4f, 1f)
                        .uv(195, 68).cuboid(-1f, -4.5f, 5f, 2f, 3f, 2f),
                ModelTransform.of(0f, 0f, 9f, 0.3f, 0f, 0f));
        ModelPartData tail5 = tail4.addChild("tail5", ModelPartBuilder.create()
                        .uv(104, 45).cuboid(-1f, -1f, 0f, 2f, 2f, 10f)
                        .uv(446, 68).cuboid(-1.5f, -1.5f, 4f, 3f, 3f, 1f)
                        .uv(204, 68).cuboid(-1f, -4f, 5f, 2f, 3f, 2f),
                ModelTransform.of(0f, 0f, 9f, 0.3f, 0f, 0f));
        ModelPartData tailGem = tail5.addChild("tail_gem", ModelPartBuilder.create()
                        .uv(243, 45).cuboid(-2.5f, -2.5f, 0f, 5f, 5f, 6f)
                        .uv(260, 28).cuboid(-1f, -7f, 2f, 2f, 12f, 2f)
                        .uv(455, 68).cuboid(-6f, -1f, 2f, 12f, 2f, 2f),
                ModelTransform.of(0f, 0f, 9f, 0f, 0f, 0f));
        return TexturedModelData.of(modelData, 512, 512);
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

        float flap = MathHelper.sin(time * 0.11f);
        boolean beam = state == CorruptedEchoEntity.BEAM;
        if (beam) {
            headYaw = 0;
            headPitch = 0;
        } else {
            body.pivotY += MathHelper.sin(time * 0.11f - 1.2f) * 2.0f;
        }
        leftWing.roll += flap * 0.35f;
        rightWing.roll -= flap * 0.35f;
        leftWingtip.roll += MathHelper.sin(time * 0.11f - 0.9f) * 0.3f;
        rightWingtip.roll -= MathHelper.sin(time * 0.11f - 0.9f) * 0.3f;

        head.yaw += headYaw * MathHelper.RADIANS_PER_DEGREE * 0.6f;
        neck.yaw += headYaw * MathHelper.RADIANS_PER_DEGREE * 0.4f;
        head.pitch += headPitch * MathHelper.RADIANS_PER_DEGREE * 0.6f;
        jaw.pitch += MathHelper.sin(time * 0.09f) * 0.08f;

        ModelPart[] tail = {tail1, tail2, tail3, tail4, tail5};
        for (int i = 0; i < tail.length; i++) {
            tail[i].yaw += MathHelper.sin(time * 0.07f - i * 0.7f) * 0.2f;
        }
        leftArm.pitch += MathHelper.sin(time * 0.08f) * 0.12f;
        rightArm.pitch += MathHelper.sin(time * 0.08f + 1.5f) * 0.12f;
        leftLeg.pitch += MathHelper.sin(time * 0.07f) * 0.08f;
        rightLeg.pitch += MathHelper.sin(time * 0.07f + 1.5f) * 0.08f;

        if (state == CorruptedEchoEntity.TELEGRAPH) {
            body.pitch -= 0.3f;
            neck.pitch -= 0.25f;
            jaw.pitch += 0.3f;
            leftWing.roll -= 0.35f;
            rightWing.roll += 0.35f;
        } else if (state == CorruptedEchoEntity.BEAM) {
            neck.pitch += 0.35f;
            jaw.pitch += 0.35f;
        } else if (state == CorruptedEchoEntity.SLAM) {
            body.pitch += 0.35f;
            leftArm.pitch -= 1.4f;
            rightArm.pitch -= 1.4f;
        } else if (state == CorruptedEchoEntity.VOLLEY) {
            body.pitch += 0.2f;
            leftArm.roll -= 0.7f;
            rightArm.roll += 0.7f;
        } else if (state == CorruptedEchoEntity.TAIL) {
            body.yaw += MathHelper.sin(time * 0.5f) * 0.5f;
            for (ModelPart segment : tail) {
                segment.yaw += MathHelper.sin(time * 0.5f) * 0.55f;
            }
        } else if (state == CorruptedEchoEntity.DIVE) {
            body.pitch += 0.3f;
            neck.pitch += 0.5f;
            leftWing.yaw -= 0.9f;
            rightWing.yaw += 0.9f;
            leftArm.pitch -= 0.9f;
            rightArm.pitch -= 0.9f;
        } else if (state == CorruptedEchoEntity.ROAR) {
            neck.pitch -= 0.5f;
            jaw.pitch += 0.6f;
            leftWing.roll -= 0.5f;
            rightWing.roll += 0.5f;
        } else if (state == CorruptedEchoEntity.RAIN) {
            neck.pitch -= 0.7f;
            leftWing.roll -= 0.6f;
            rightWing.roll += 0.6f;
        } else if (state == CorruptedEchoEntity.VORTEX) {
            leftArm.pitch -= 1.2f;
            rightArm.pitch -= 1.2f;
            leftArm.roll += 0.4f;
            rightArm.roll -= 0.4f;
        } else if (state == CorruptedEchoEntity.STUNNED) {
            neck.pitch += 1.0f;
            head.pitch += 0.4f;
            leftWing.roll += 0.9f;
            rightWing.roll -= 0.9f;
        }
    }
}
