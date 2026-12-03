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
    private final ModelPart neck2;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart tail1;
    private final ModelPart tail2;
    private final ModelPart tail3;
    private final ModelPart tail4;
    private final ModelPart tail5;
    private final ModelPart tailGem;
    private final ModelPart leftWing;
    private final ModelPart leftWingtip;
    private final ModelPart leftFinger0;
    private final ModelPart leftFinger1;
    private final ModelPart leftFinger2;
    private final ModelPart leftArm;
    private final ModelPart leftForearm;
    private final ModelPart leftHand;
    private final ModelPart leftLeg;
    private final ModelPart leftShin;
    private final ModelPart leftFoot;
    private final ModelPart rightWing;
    private final ModelPart rightWingtip;
    private final ModelPart rightFinger0;
    private final ModelPart rightFinger1;
    private final ModelPart rightFinger2;
    private final ModelPart rightArm;
    private final ModelPart rightForearm;
    private final ModelPart rightHand;
    private final ModelPart rightLeg;
    private final ModelPart rightShin;
    private final ModelPart rightFoot;

    public EchoModel(ModelPart root) {
        this.root = root;
        body = root.getChild("body");
        neck = root.getChild("body").getChild("neck");
        neck2 = root.getChild("body").getChild("neck").getChild("neck2");
        head = root.getChild("body").getChild("neck").getChild("neck2").getChild("head");
        jaw = root.getChild("body").getChild("neck").getChild("neck2").getChild("head").getChild("jaw");
        tail1 = root.getChild("body").getChild("tail1");
        tail2 = root.getChild("body").getChild("tail1").getChild("tail2");
        tail3 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3");
        tail4 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4");
        tail5 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5");
        tailGem = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5").getChild("tail_gem");
        leftWing = root.getChild("body").getChild("left_wing");
        leftWingtip = root.getChild("body").getChild("left_wing").getChild("left_wingtip");
        leftFinger0 = root.getChild("body").getChild("left_wing").getChild("left_wingtip").getChild("left_finger0");
        leftFinger1 = root.getChild("body").getChild("left_wing").getChild("left_wingtip").getChild("left_finger1");
        leftFinger2 = root.getChild("body").getChild("left_wing").getChild("left_wingtip").getChild("left_finger2");
        leftArm = root.getChild("body").getChild("left_arm");
        leftForearm = root.getChild("body").getChild("left_arm").getChild("left_forearm");
        leftHand = root.getChild("body").getChild("left_arm").getChild("left_forearm").getChild("left_hand");
        leftLeg = root.getChild("body").getChild("left_leg");
        leftShin = root.getChild("body").getChild("left_leg").getChild("left_shin");
        leftFoot = root.getChild("body").getChild("left_leg").getChild("left_shin").getChild("left_foot");
        rightWing = root.getChild("body").getChild("right_wing");
        rightWingtip = root.getChild("body").getChild("right_wing").getChild("right_wingtip");
        rightFinger0 = root.getChild("body").getChild("right_wing").getChild("right_wingtip").getChild("right_finger0");
        rightFinger1 = root.getChild("body").getChild("right_wing").getChild("right_wingtip").getChild("right_finger1");
        rightFinger2 = root.getChild("body").getChild("right_wing").getChild("right_wingtip").getChild("right_finger2");
        rightArm = root.getChild("body").getChild("right_arm");
        rightForearm = root.getChild("body").getChild("right_arm").getChild("right_forearm");
        rightHand = root.getChild("body").getChild("right_arm").getChild("right_forearm").getChild("right_hand");
        rightLeg = root.getChild("body").getChild("right_leg");
        rightShin = root.getChild("body").getChild("right_leg").getChild("right_shin");
        rightFoot = root.getChild("body").getChild("right_leg").getChild("right_shin").getChild("right_foot");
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
                        .uv(0, 0).cuboid(0f, 1f, 0.8f, 32f, 27f, 0f)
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
                        .uv(65, 0).cuboid(-32f, 1f, 0.8f, 32f, 27f, 0f)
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

    private static void fix(ModelPart part, float weight, float pitch) {
        part.pitch = MathHelper.lerp(weight, part.pitch, pitch);
        part.yaw = MathHelper.lerp(weight, part.yaw, 0);
        part.roll = MathHelper.lerp(weight, part.roll, 0);
    }

    @Override
    public void setAngles(CorruptedEchoEntity e, float limbAngle, float limbDistance,
                          float time, float headYaw, float headPitch) {
        root.traverse().forEach(ModelPart::resetTransform);
        float dt = MathHelper.clamp(time - e.age, 0, 1);
        float age = e.poseAge(dt);

        float beam = e.pose(CorruptedEchoEntity.BEAM, dt);
        float slam = e.pose(CorruptedEchoEntity.SLAM, dt);
        float volley = e.pose(CorruptedEchoEntity.VOLLEY, dt);
        float stun = e.pose(CorruptedEchoEntity.STUNNED, dt);
        float tailHit = e.pose(CorruptedEchoEntity.TAIL, dt);
        float dive = e.pose(CorruptedEchoEntity.DIVE, dt);
        float roar = e.pose(CorruptedEchoEntity.ROAR, dt);
        float rain = e.pose(CorruptedEchoEntity.RAIN, dt);
        float vortex = e.pose(CorruptedEchoEntity.VORTEX, dt);
        float wBeam = e.pose(11 + CorruptedEchoEntity.BEAM, dt);
        float wSlam = e.pose(11 + CorruptedEchoEntity.SLAM, dt);
        float wVolley = e.pose(11 + CorruptedEchoEntity.VOLLEY, dt);
        float wTail = e.pose(11 + CorruptedEchoEntity.TAIL, dt);
        float wDive = e.pose(11 + CorruptedEchoEntity.DIVE, dt);
        float wRoar = e.pose(11 + CorruptedEchoEntity.ROAR, dt);
        float wRain = e.pose(11 + CorruptedEchoEntity.RAIN, dt);
        float wVortex = e.pose(11 + CorruptedEchoEntity.VORTEX, dt);

        // в луче свободные движения гаснут, чтобы пасть совпадала с лучом
        float free = (1 - beam) * (1 - stun * 0.7f);

        // взмах: вниз быстрее, чем вверх; кончики и пальцы запаздывают
        float t = time * 0.13f;
        float power = (1 - dive) * (1 - stun * 0.8f);
        float flap = MathHelper.sin(t + 0.5f * MathHelper.sin(t)) * power;
        float lag = MathHelper.sin(t - 0.9f + 0.5f * MathHelper.sin(t - 0.9f)) * power;
        ModelPart[][] wings = {{leftWing, leftWingtip, leftFinger0, leftFinger1, leftFinger2},
                {rightWing, rightWingtip, rightFinger0, rightFinger1, rightFinger2}};
        for (int i = 0; i < 2; i++) {
            float s = i == 0 ? 1 : -1;
            ModelPart[] w = wings[i];
            float raise = wBeam * 0.4f + wSlam * 0.5f + wVolley * 0.7f + wRoar * 0.8f + wRain * 0.9f
                    + roar * 0.6f + rain * 0.7f - slam * 0.5f - stun * 0.9f;
            w[0].roll += s * (flap * 0.5f - raise);
            w[0].yaw += s * (MathHelper.cos(t) * 0.14f * power - dive * 1.0f - wDive * 0.4f + volley * 0.4f);
            w[0].pitch += MathHelper.cos(t) * 0.12f * power;
            w[1].roll += s * (lag * 0.3f + wDive * 0.6f - roar * 0.3f);
            w[1].yaw -= s * (dive * 0.7f + Math.max(0, -MathHelper.cos(t)) * 0.2f * power);
            for (int k = 2; k < 5; k++) {
                w[k].roll += s * MathHelper.sin(t - 1.4f - k * 0.2f) * 0.07f * power;
                w[k].roll -= s * dive * (k - 1) * 0.12f;
            }
        }

        // корпус реагирует на взмах и наклоняется при движении
        float speed = (float) Math.min(1, e.getVelocity().horizontalLength() * 4);
        body.pivotY += (-lag * 2.2f + MathHelper.sin(time * 0.05f)) * free + stun * 6 - wSlam * 3 + slam * 4;
        body.pitch += (lag * 0.05f + speed * 0.15f) * free
                - wBeam * 0.2f - wSlam * 0.4f + slam * 0.5f - wDive * 0.45f + dive * 0.4f
                - wRoar * 0.35f + roar * 0.15f - wVolley * 0.25f + volley * 0.25f - wRain * 0.2f
                - rain * 0.3f - wVortex * 0.2f;
        body.roll += MathHelper.sin(time * 0.047f) * 0.04f * free;
        body.pivotZ += wDive * 4 - dive * 4;

        // шея и голова: волна плюс взгляд на цель
        float yaw = MathHelper.clamp(headYaw, -50, 50) * MathHelper.RADIANS_PER_DEGREE * free;
        float pitch = MathHelper.clamp(headPitch, -40, 40) * MathHelper.RADIANS_PER_DEGREE * free;
        neck.yaw += yaw * 0.35f + MathHelper.sin(time * 0.06f) * 0.08f * free;
        neck2.yaw += yaw * 0.3f + MathHelper.sin(time * 0.06f - 0.8f) * 0.1f * free;
        head.yaw += yaw * 0.3f;
        head.pitch += pitch * 0.5f;
        neck.pitch += lag * 0.07f * free + beam * 0.35f - wBeam * 0.4f - wRoar * 0.5f - roar * 0.3f
                - wRain * 0.4f - rain * 0.7f + dive * 0.5f + wDive * 0.3f + stun * 0.8f + slam * 0.3f;
        neck2.pitch += MathHelper.sin(t - 1.6f) * 0.08f * free - wBeam * 0.3f + wRoar * 0.2f
                - roar * 0.3f + stun * 0.4f;
        head.pitch += wBeam * 0.5f - roar * 0.2f + stun * 0.3f + wTail * 0.2f;
        head.roll += MathHelper.sin(time * 0.9f) * 0.07f * (roar + beam * 0.3f);
        float breathe = 0.08f + MathHelper.sin(time * 0.09f) * 0.07f;
        jaw.pitch += breathe * free + wBeam * 0.2f + beam * 0.35f + wRoar * 0.15f
                + roar * (0.6f + MathHelper.sin(time * 1.3f) * 0.1f) + dive * 0.3f + stun * 0.25f;

        // хвост: замах в одну сторону, затем хлёсткий удар по очереди сегментов
        ModelPart[] tail = {tail1, tail2, tail3, tail4, tail5};
        for (int i = 0; i < tail.length; i++) {
            float progress = MathHelper.clamp((age - i) / 10f, 0, 1);
            float whip = MathHelper.cos(progress * MathHelper.PI);
            tail[i].yaw += MathHelper.sin(time * 0.08f - i * 0.75f) * (0.12f + i * 0.04f) * free
                    + wTail * 0.45f - tailHit * whip * 0.6f;
            tail[i].pitch += MathHelper.sin(t - 1.2f - i * 0.6f) * 0.09f * free - dive * 0.04f
                    + stun * 0.08f - wSlam * 0.1f;
        }
        body.yaw += wTail * 0.35f - tailHit * MathHelper.cos(MathHelper.clamp(age / 10f, 0, 1) * MathHelper.PI) * 0.6f;
        tailGem.roll += time * 0.05f;

        // вздрагивает от удара
        float hurt = MathHelper.clamp((e.hurtTime - dt) / 10f, 0, 1) * free;
        body.pitch -= hurt * 0.2f;
        body.roll += MathHelper.sin(hurt * 9) * hurt * 0.12f;
        neck.pitch -= hurt * 0.25f;
        jaw.pitch += hurt * 0.4f;

        // раз в 12 секунд в покое встряхивает головой и распахивает крылья
        float cycle = (time % 240) / 40f;
        float idle = e.pose(CorruptedEchoEntity.IDLE, dt);
        float taunt = cycle < 1 ? MathHelper.sin(cycle * MathHelper.PI) * idle : 0;
        neck.pitch -= taunt * 0.35f;
        jaw.pitch += taunt * 0.55f;
        head.roll += MathHelper.sin(time * 0.8f) * taunt * 0.2f;
        leftWing.roll -= taunt * 0.45f;
        rightWing.roll += taunt * 0.45f;
        tail1.pitch += taunt * 0.2f;

        // лапы: замах, удар, поджатие
        ModelPart[][] limbs = {{leftArm, leftForearm, leftHand, leftLeg, leftShin, leftFoot},
                {rightArm, rightForearm, rightHand, rightLeg, rightShin, rightFoot}};
        for (int i = 0; i < 2; i++) {
            float s = i == 0 ? 1 : -1;
            ModelPart[] l = limbs[i];
            float sway = MathHelper.sin(t - 1.5f + i * 0.9f) * free;
            l[0].pitch += sway * 0.14f - wSlam * 2.0f + slam * 0.2f - wVortex * 0.8f - vortex * 1.3f
                    - dive * 0.9f + wDive * 0.5f + stun * 0.3f - roar * 0.4f;
            l[0].roll -= s * (wVolley * 0.4f + volley * 0.9f + roar * 0.6f + rain * 0.5f - vortex * 0.4f);
            l[1].pitch += sway * 0.18f - wSlam * 0.3f + slam * 0.7f - dive * 0.4f + stun * 0.6f;
            l[2].pitch += MathHelper.sin(t - 2.3f + i) * 0.2f * free - wSlam * 0.5f + slam * 0.5f
                    - vortex * 0.5f - dive * 0.4f;
            l[3].pitch += sway * 0.09f + dive * 0.9f + speed * 0.2f * free - wDive * 0.4f;
            l[4].pitch += MathHelper.sin(t - 2.1f + i) * 0.12f * free + dive * 0.3f - stun * 0.4f;
            l[5].pitch += MathHelper.sin(t - 2.7f + i) * 0.1f * free + dive * 0.4f;
        }

        body.pivotY = MathHelper.lerp(beam, body.pivotY, 2);
        body.pivotZ = MathHelper.lerp(beam, body.pivotZ, 0);
        fix(body, beam, 0);
        fix(neck, beam, -0.2f);
        fix(neck2, beam, 0.25f);
        fix(head, beam, 0.35f + e.beamPitch());
    }
}
