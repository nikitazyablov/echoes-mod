// Сгенерировано tools/gen_model.py
package dev.echoes.client;

import dev.echoes.CorruptedEchoEntity;
import dev.echoes.EchoesMod;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class EchoModel extends HierarchicalModel<CorruptedEchoEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(EchoesMod.id("corrupted_echo"), "main");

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

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition root = modelData.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(285, 0).addBox(-6f, -6f, -11f, 12f, 12f, 10f)
                        .texOffs(353, 0).addBox(-4f, -4f, -1f, 8f, 8f, 9f)
                        .texOffs(388, 0).addBox(-6f, -5f, 8f, 12f, 10f, 7f)
                        .texOffs(72, 68).addBox(-2f, -2f, -12f, 4f, 4f, 1f)
                        .texOffs(53, 58).addBox(-3f, 5f, -9f, 6f, 2f, 6f)
                        .texOffs(232, 0).addBox(-2f, -7f, -9f, 4f, 1f, 22f)
                        .texOffs(129, 45).addBox(-7f, -3f, -10f, 1f, 10f, 1f)
                        .texOffs(134, 45).addBox(6f, -3f, -10f, 1f, 10f, 1f)
                        .texOffs(35, 75).addBox(-6f, 6f, -10f, 12f, 1f, 1f)
                        .texOffs(139, 45).addBox(-7f, -3f, -7f, 1f, 10f, 1f)
                        .texOffs(144, 45).addBox(6f, -3f, -7f, 1f, 10f, 1f)
                        .texOffs(62, 75).addBox(-6f, 6f, -7f, 12f, 1f, 1f)
                        .texOffs(149, 45).addBox(-7f, -3f, -4f, 1f, 10f, 1f)
                        .texOffs(154, 45).addBox(6f, -3f, -4f, 1f, 10f, 1f)
                        .texOffs(89, 75).addBox(-6f, 6f, -4f, 12f, 1f, 1f)
                        .texOffs(159, 45).addBox(-9f, -8f, -11f, 4f, 5f, 6f)
                        .texOffs(443, 28).addBox(-9f, -6f, 8f, 4f, 6f, 6f)
                        .texOffs(180, 45).addBox(5f, -8f, -11f, 4f, 5f, 6f)
                        .texOffs(464, 28).addBox(5f, -6f, 8f, 4f, 6f, 6f),
                PartPose.offsetAndRotation(0f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition crystal0 = body.addOrReplaceChild("crystal0", CubeListBuilder.create()
                        .texOffs(340, 0).addBox(-1.5f, -15f, -1.5f, 3f, 15f, 3f)
                        .texOffs(201, 45).addBox(1.5f, -9f, -1f, 2f, 9f, 2f)
                        .texOffs(78, 58).addBox(-3.5f, -6f, 0f, 2f, 6f, 2f),
                PartPose.offsetAndRotation(0f, -5f, -7f, -0.35f, 0f, 0f));
        PartDefinition crystal1 = body.addOrReplaceChild("crystal1", CubeListBuilder.create()
                        .texOffs(154, 28).addBox(-1.5f, -11f, -1.5f, 3f, 11f, 3f)
                        .texOffs(87, 58).addBox(1.5f, -6.6f, -1f, 2f, 6f, 2f)
                        .texOffs(331, 58).addBox(-3.5f, -4.4f, 0f, 2f, 4f, 2f),
                PartPose.offsetAndRotation(-3f, -5f, -3f, -0.35f, 0f, -0.35f));
        PartDefinition crystal2 = body.addOrReplaceChild("crystal2", CubeListBuilder.create()
                        .texOffs(79, 28).addBox(-1.5f, -12f, -1.5f, 3f, 12f, 3f)
                        .texOffs(409, 45).addBox(1.5f, -7.2f, -1f, 2f, 7f, 2f)
                        .texOffs(340, 58).addBox(-3.5f, -4.8f, 0f, 2f, 4f, 2f),
                PartPose.offsetAndRotation(3f, -5f, -3f, -0.35f, 0f, 0.35f));
        PartDefinition crystal3 = body.addOrReplaceChild("crystal3", CubeListBuilder.create()
                        .texOffs(269, 28).addBox(-1.5f, -10f, -1.5f, 3f, 10f, 3f)
                        .texOffs(96, 58).addBox(1.5f, -6f, -1f, 2f, 6f, 2f)
                        .texOffs(349, 58).addBox(-3.5f, -4f, 0f, 2f, 4f, 2f),
                PartPose.offsetAndRotation(0f, -5f, 2f, -0.35f, 0f, 0f));
        PartDefinition crystal4 = body.addOrReplaceChild("crystal4", CubeListBuilder.create()
                        .texOffs(266, 45).addBox(-1.5f, -7f, -1.5f, 3f, 7f, 3f)
                        .texOffs(358, 58).addBox(1.5f, -4.2f, -1f, 2f, 4f, 2f)
                        .texOffs(213, 68).addBox(-3.5f, -2.8f, 0f, 2f, 2f, 2f),
                PartPose.offsetAndRotation(0f, -5f, 9f, -0.35f, 0f, 0f));
        PartDefinition crystal5 = body.addOrReplaceChild("crystal5", CubeListBuilder.create()
                        .texOffs(167, 28).addBox(-1.5f, -11f, -1.5f, 3f, 11f, 3f)
                        .texOffs(105, 58).addBox(1.5f, -6.6f, -1f, 2f, 6f, 2f)
                        .texOffs(367, 58).addBox(-3.5f, -4.4f, 0f, 2f, 4f, 2f),
                PartPose.offsetAndRotation(-8f, -7f, -8f, -0.35f, 0f, -0.6f));
        PartDefinition crystal6 = body.addOrReplaceChild("crystal6", CubeListBuilder.create()
                        .texOffs(180, 28).addBox(-1.5f, -11f, -1.5f, 3f, 11f, 3f)
                        .texOffs(114, 58).addBox(1.5f, -6.6f, -1f, 2f, 6f, 2f)
                        .texOffs(376, 58).addBox(-3.5f, -4.4f, 0f, 2f, 4f, 2f),
                PartPose.offsetAndRotation(8f, -7f, -8f, -0.35f, 0f, 0.6f));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                        .texOffs(92, 28).addBox(-3f, -3f, -8f, 6f, 6f, 9f)
                        .texOffs(123, 58).addBox(-3.5f, -3.5f, -5f, 7f, 7f, 1f)
                        .texOffs(83, 68).addBox(-1f, -5f, -7f, 2f, 2f, 3f),
                PartPose.offsetAndRotation(0f, -2f, -10f, -0.55f, 0f, 0f));
        PartDefinition neck2 = neck.addOrReplaceChild("neck2", CubeListBuilder.create()
                        .texOffs(485, 28).addBox(-2.5f, -2.5f, -6f, 5f, 5f, 7f)
                        .texOffs(259, 58).addBox(-3f, -3f, -3f, 6f, 6f, 1f)
                        .texOffs(94, 68).addBox(-1f, -5f, -5f, 2f, 3f, 2f),
                PartPose.offsetAndRotation(0f, 0f, -8f, 0.25f, 0f, 0f));
        PartDefinition head = neck2.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(427, 0).addBox(-5f, -5f, -8f, 10f, 8f, 9f)
                        .texOffs(282, 28).addBox(-4f, -3f, -16f, 8f, 5f, 8f)
                        .texOffs(385, 58).addBox(-5.5f, -6f, -8f, 11f, 2f, 4f)
                        .texOffs(416, 58).addBox(-1f, -6f, -16f, 2f, 3f, 3f)
                        .texOffs(427, 58).addBox(-5.5f, -3f, -7f, 1f, 3f, 3f)
                        .texOffs(436, 58).addBox(4.5f, -3f, -7f, 1f, 3f, 3f)
                        .texOffs(484, 68).addBox(-4f, -3f, -8.5f, 2f, 2f, 1f)
                        .texOffs(491, 68).addBox(2f, -3f, -8.5f, 2f, 2f, 1f)
                        .texOffs(498, 68).addBox(-1f, -6f, -8.5f, 2f, 2f, 1f)
                        .texOffs(315, 28).addBox(-3f, 2.2f, -15f, 6f, 1f, 12f)
                        .texOffs(222, 68).addBox(-4f, 2f, -15.5f, 1f, 3f, 1f)
                        .texOffs(227, 68).addBox(3f, 2f, -15.5f, 1f, 3f, 1f)
                        .texOffs(232, 68).addBox(-4f, 2f, -13f, 1f, 3f, 1f)
                        .texOffs(237, 68).addBox(3f, 2f, -13f, 1f, 3f, 1f)
                        .texOffs(242, 68).addBox(-4f, 2f, -10.5f, 1f, 3f, 1f)
                        .texOffs(247, 68).addBox(3f, 2f, -10.5f, 1f, 3f, 1f)
                        .texOffs(505, 68).addBox(-2f, 2f, -16f, 1f, 2f, 1f)
                        .texOffs(0, 75).addBox(1f, 2f, -16f, 1f, 2f, 1f),
                PartPose.offsetAndRotation(0f, 0f, -6f, 0.35f, 0f, 0f));
        PartDefinition hornL = head.addOrReplaceChild("horn_l", CubeListBuilder.create()
                        .texOffs(0, 45).addBox(-1.5f, -1.5f, 0f, 3f, 3f, 9f),
                PartPose.offsetAndRotation(4f, -4f, -2f, 0.55f, 0.35f, 0f));
        PartDefinition hornL2 = hornL.addOrReplaceChild("horn_l2", CubeListBuilder.create()
                        .texOffs(279, 45).addBox(-1f, -1f, 0f, 2f, 2f, 8f),
                PartPose.offsetAndRotation(0f, 0f, 8f, 0.55f, 0f, 0f));
        PartDefinition tuskL = head.addOrReplaceChild("tusk_l", CubeListBuilder.create()
                        .texOffs(418, 45).addBox(-1f, -1f, -7f, 2f, 2f, 7f),
                PartPose.offsetAndRotation(5f, 1f, -5f, 0.5f, -0.15f, 0f));
        PartDefinition hornR = head.addOrReplaceChild("horn_r", CubeListBuilder.create()
                        .texOffs(25, 45).addBox(-1.5f, -1.5f, 0f, 3f, 3f, 9f),
                PartPose.offsetAndRotation(-4f, -4f, -2f, 0.55f, -0.35f, 0f));
        PartDefinition hornR2 = hornR.addOrReplaceChild("horn_r2", CubeListBuilder.create()
                        .texOffs(300, 45).addBox(-1f, -1f, 0f, 2f, 2f, 8f),
                PartPose.offsetAndRotation(0f, 0f, 8f, 0.55f, 0f, 0f));
        PartDefinition tuskR = head.addOrReplaceChild("tusk_r", CubeListBuilder.create()
                        .texOffs(437, 45).addBox(-1f, -1f, -7f, 2f, 2f, 7f),
                PartPose.offsetAndRotation(-5f, 1f, -5f, 0.5f, 0.15f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                        .texOffs(466, 0).addBox(-4f, 0f, -13f, 8f, 3f, 13f)
                        .texOffs(210, 45).addBox(-3f, -0.8f, -12f, 6f, 1f, 10f)
                        .texOffs(5, 75).addBox(-4f, -2f, -12.5f, 1f, 2f, 1f)
                        .texOffs(10, 75).addBox(3f, -2f, -12.5f, 1f, 2f, 1f)
                        .texOffs(15, 75).addBox(-4f, -2f, -9.5f, 1f, 2f, 1f)
                        .texOffs(20, 75).addBox(3f, -2f, -9.5f, 1f, 2f, 1f)
                        .texOffs(25, 75).addBox(-4f, -2f, -6.5f, 1f, 2f, 1f)
                        .texOffs(30, 75).addBox(3f, -2f, -6.5f, 1f, 2f, 1f),
                PartPose.offsetAndRotation(0f, 3f, -1f, 0.45f, 0f, 0f));
        PartDefinition leftWing = body.addOrReplaceChild("left_wing", CubeListBuilder.create()
                        .texOffs(445, 58).addBox(0f, -1.5f, -1.5f, 26f, 3f, 3f)
                        .texOffs(130, 0).addBox(1f, 1f, 0f, 25f, 24f, 0f)
                        .texOffs(330, 0).addBox(12f, 1f, -0.5f, 1f, 18f, 1f),
                PartPose.offsetAndRotation(5f, -6f, -4f, 0f, -0.25f, -0.5f));
        PartDefinition leftWingtip = leftWing.addOrReplaceChild("left_wingtip", CubeListBuilder.create()
                        .texOffs(252, 68).addBox(0f, -1f, -1f, 30f, 2f, 2f)
                        .texOffs(321, 45).addBox(-2.5f, -2.5f, -2.5f, 5f, 5f, 5f)
                        .texOffs(0, 0).addBox(0f, 1f, 0.8f, 32f, 27f, 0f)
                        .texOffs(317, 68).addBox(29f, -1f, -1f, 6f, 2f, 2f),
                PartPose.offsetAndRotation(26f, 0f, 0f, 0f, -0.15f, 0.62f));
        PartDefinition leftFinger0 = leftWingtip.addOrReplaceChild("left_finger0", CubeListBuilder.create()
                        .texOffs(116, 75).addBox(0f, -0.5f, -0.5f, 24f, 1f, 1f),
                PartPose.offsetAndRotation(2f, 0f, -0.6f, 0f, 0f, 1.25f));
        PartDefinition leftFinger1 = leftWingtip.addOrReplaceChild("left_finger1", CubeListBuilder.create()
                        .texOffs(167, 75).addBox(0f, -0.5f, -0.5f, 28f, 1f, 1f),
                PartPose.offsetAndRotation(4f, 0f, -0.6f, 0f, 0f, 0.85f));
        PartDefinition leftFinger2 = leftWingtip.addOrReplaceChild("left_finger2", CubeListBuilder.create()
                        .texOffs(226, 75).addBox(0f, -0.5f, -0.5f, 30f, 1f, 1f),
                PartPose.offsetAndRotation(6f, 0f, -0.6f, 0f, 0f, 0.45f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                        .texOffs(193, 28).addBox(-2f, 0f, -2.5f, 4f, 9f, 5f)
                        .texOffs(342, 45).addBox(-2.5f, 1f, -3f, 5f, 4f, 6f),
                PartPose.offsetAndRotation(7f, 1f, -8f, 0.25f, 0f, -0.45f));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                        .texOffs(352, 28).addBox(-2f, 0f, -2f, 4f, 9f, 4f)
                        .texOffs(456, 45).addBox(-2.5f, 3f, -2.5f, 5f, 4f, 5f)
                        .texOffs(477, 45).addBox(1f, 0f, 0f, 2f, 7f, 2f)
                        .texOffs(140, 58).addBox(2f, 3f, -2f, 2f, 6f, 2f),
                PartPose.offsetAndRotation(0f, 8f, 0f, -1f, 0f, 0.2f));
        PartDefinition leftHand = leftForearm.addOrReplaceChild("left_hand", CubeListBuilder.create()
                        .texOffs(149, 58).addBox(-3f, 0f, -3f, 6f, 3f, 5f),
                PartPose.offsetAndRotation(0f, 9f, 0f, 0.2f, 0f, 0f));
        PartDefinition leftClaw0 = leftHand.addOrReplaceChild("left_claw0", CubeListBuilder.create()
                        .texOffs(274, 58).addBox(-0.5f, 0f, -1f, 1f, 5f, 2f),
                PartPose.offsetAndRotation(-2.5f, 2f, -2f, -0.5f, 0f, 0.25f));
        PartDefinition leftClaw0b = leftClaw0.addOrReplaceChild("left_claw0b", CubeListBuilder.create()
                        .texOffs(334, 68).addBox(-0.5f, 0f, -0.5f, 1f, 3f, 1f),
                PartPose.offsetAndRotation(0f, 5f, 0f, -0.6f, 0f, 0f));
        PartDefinition leftClaw1 = leftHand.addOrReplaceChild("left_claw1", CubeListBuilder.create()
                        .texOffs(281, 58).addBox(-0.5f, 0f, -1f, 1f, 5f, 2f),
                PartPose.offsetAndRotation(0f, 2f, -2f, -0.5f, 0f, 0f));
        PartDefinition leftClaw1b = leftClaw1.addOrReplaceChild("left_claw1b", CubeListBuilder.create()
                        .texOffs(339, 68).addBox(-0.5f, 0f, -0.5f, 1f, 3f, 1f),
                PartPose.offsetAndRotation(0f, 5f, 0f, -0.6f, 0f, 0f));
        PartDefinition leftClaw2 = leftHand.addOrReplaceChild("left_claw2", CubeListBuilder.create()
                        .texOffs(288, 58).addBox(-0.5f, 0f, -1f, 1f, 5f, 2f),
                PartPose.offsetAndRotation(2.5f, 2f, -2f, -0.5f, 0f, -0.25f));
        PartDefinition leftClaw2b = leftClaw2.addOrReplaceChild("left_claw2b", CubeListBuilder.create()
                        .texOffs(344, 68).addBox(-0.5f, 0f, -0.5f, 1f, 3f, 1f),
                PartPose.offsetAndRotation(0f, 5f, 0f, -0.6f, 0f, 0f));
        PartDefinition leftLeg = body.addOrReplaceChild("left_leg", CubeListBuilder.create()
                        .texOffs(0, 28).addBox(-2.5f, 0f, -3f, 5f, 10f, 6f)
                        .texOffs(50, 45).addBox(-3f, 1f, -3.5f, 6f, 5f, 7f),
                PartPose.offsetAndRotation(6f, 2f, 11f, -0.45f, 0f, -0.15f));
        PartDefinition leftShin = leftLeg.addOrReplaceChild("left_shin", CubeListBuilder.create()
                        .texOffs(369, 28).addBox(-1.5f, 0f, -2f, 3f, 9f, 4f)
                        .texOffs(172, 58).addBox(-2f, 4f, -2.5f, 4f, 3f, 5f),
                PartPose.offsetAndRotation(0f, 9f, 0f, 1.05f, 0f, 0f));
        PartDefinition leftFoot = leftShin.addOrReplaceChild("left_foot", CubeListBuilder.create()
                        .texOffs(486, 45).addBox(-2.5f, 0f, -4f, 5f, 3f, 6f)
                        .texOffs(103, 68).addBox(-2.5f, 1f, -7f, 1f, 2f, 3f)
                        .texOffs(112, 68).addBox(-0.5f, 1f, -7f, 1f, 2f, 3f)
                        .texOffs(121, 68).addBox(1.5f, 1f, -7f, 1f, 2f, 3f),
                PartPose.offsetAndRotation(0f, 9f, 0f, -0.5f, 0f, 0f));
        PartDefinition rightWing = body.addOrReplaceChild("right_wing", CubeListBuilder.create()
                        .texOffs(0, 68).addBox(-26f, -1.5f, -1.5f, 26f, 3f, 3f)
                        .texOffs(181, 0).addBox(-26f, 1f, 0f, 25f, 24f, 0f)
                        .texOffs(335, 0).addBox(-13f, 1f, -0.5f, 1f, 18f, 1f),
                PartPose.offsetAndRotation(-5f, -6f, -4f, 0f, 0.25f, 0.5f));
        PartDefinition rightWingtip = rightWing.addOrReplaceChild("right_wingtip", CubeListBuilder.create()
                        .texOffs(349, 68).addBox(-30f, -1f, -1f, 30f, 2f, 2f)
                        .texOffs(365, 45).addBox(-2.5f, -2.5f, -2.5f, 5f, 5f, 5f)
                        .texOffs(65, 0).addBox(-32f, 1f, 0.8f, 32f, 27f, 0f)
                        .texOffs(414, 68).addBox(-35f, -1f, -1f, 6f, 2f, 2f),
                PartPose.offsetAndRotation(-26f, 0f, 0f, 0f, 0.15f, -0.62f));
        PartDefinition rightFinger0 = rightWingtip.addOrReplaceChild("right_finger0", CubeListBuilder.create()
                        .texOffs(289, 75).addBox(-24f, -0.5f, -0.5f, 24f, 1f, 1f),
                PartPose.offsetAndRotation(-2f, 0f, -0.6f, 0f, 0f, -1.25f));
        PartDefinition rightFinger1 = rightWingtip.addOrReplaceChild("right_finger1", CubeListBuilder.create()
                        .texOffs(340, 75).addBox(-28f, -0.5f, -0.5f, 28f, 1f, 1f),
                PartPose.offsetAndRotation(-4f, 0f, -0.6f, 0f, 0f, -0.85f));
        PartDefinition rightFinger2 = rightWingtip.addOrReplaceChild("right_finger2", CubeListBuilder.create()
                        .texOffs(399, 75).addBox(-30f, -0.5f, -0.5f, 30f, 1f, 1f),
                PartPose.offsetAndRotation(-6f, 0f, -0.6f, 0f, 0f, -0.45f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                        .texOffs(212, 28).addBox(-2f, 0f, -2.5f, 4f, 9f, 5f)
                        .texOffs(386, 45).addBox(-2.5f, 1f, -3f, 5f, 4f, 6f),
                PartPose.offsetAndRotation(-7f, 1f, -8f, 0.25f, 0f, 0.45f));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                        .texOffs(384, 28).addBox(-2f, 0f, -2f, 4f, 9f, 4f)
                        .texOffs(0, 58).addBox(-2.5f, 3f, -2.5f, 5f, 4f, 5f)
                        .texOffs(21, 58).addBox(-3f, 0f, 0f, 2f, 7f, 2f)
                        .texOffs(191, 58).addBox(-4f, 3f, -2f, 2f, 6f, 2f),
                PartPose.offsetAndRotation(0f, 8f, 0f, -1f, 0f, -0.2f));
        PartDefinition rightHand = rightForearm.addOrReplaceChild("right_hand", CubeListBuilder.create()
                        .texOffs(200, 58).addBox(-3f, 0f, -3f, 6f, 3f, 5f),
                PartPose.offsetAndRotation(0f, 9f, 0f, 0.2f, 0f, 0f));
        PartDefinition rightClaw0 = rightHand.addOrReplaceChild("right_claw0", CubeListBuilder.create()
                        .texOffs(295, 58).addBox(-0.5f, 0f, -1f, 1f, 5f, 2f),
                PartPose.offsetAndRotation(-2.5f, 2f, -2f, -0.5f, 0f, 0.25f));
        PartDefinition rightClaw0b = rightClaw0.addOrReplaceChild("right_claw0b", CubeListBuilder.create()
                        .texOffs(431, 68).addBox(-0.5f, 0f, -0.5f, 1f, 3f, 1f),
                PartPose.offsetAndRotation(0f, 5f, 0f, -0.6f, 0f, 0f));
        PartDefinition rightClaw1 = rightHand.addOrReplaceChild("right_claw1", CubeListBuilder.create()
                        .texOffs(302, 58).addBox(-0.5f, 0f, -1f, 1f, 5f, 2f),
                PartPose.offsetAndRotation(0f, 2f, -2f, -0.5f, 0f, 0f));
        PartDefinition rightClaw1b = rightClaw1.addOrReplaceChild("right_claw1b", CubeListBuilder.create()
                        .texOffs(436, 68).addBox(-0.5f, 0f, -0.5f, 1f, 3f, 1f),
                PartPose.offsetAndRotation(0f, 5f, 0f, -0.6f, 0f, 0f));
        PartDefinition rightClaw2 = rightHand.addOrReplaceChild("right_claw2", CubeListBuilder.create()
                        .texOffs(309, 58).addBox(-0.5f, 0f, -1f, 1f, 5f, 2f),
                PartPose.offsetAndRotation(2.5f, 2f, -2f, -0.5f, 0f, -0.25f));
        PartDefinition rightClaw2b = rightClaw2.addOrReplaceChild("right_claw2b", CubeListBuilder.create()
                        .texOffs(441, 68).addBox(-0.5f, 0f, -0.5f, 1f, 3f, 1f),
                PartPose.offsetAndRotation(0f, 5f, 0f, -0.6f, 0f, 0f));
        PartDefinition rightLeg = body.addOrReplaceChild("right_leg", CubeListBuilder.create()
                        .texOffs(23, 28).addBox(-2.5f, 0f, -3f, 5f, 10f, 6f)
                        .texOffs(77, 45).addBox(-3f, 1f, -3.5f, 6f, 5f, 7f),
                PartPose.offsetAndRotation(-6f, 2f, 11f, -0.45f, 0f, 0.15f));
        PartDefinition rightShin = rightLeg.addOrReplaceChild("right_shin", CubeListBuilder.create()
                        .texOffs(401, 28).addBox(-1.5f, 0f, -2f, 3f, 9f, 4f)
                        .texOffs(223, 58).addBox(-2f, 4f, -2.5f, 4f, 3f, 5f),
                PartPose.offsetAndRotation(0f, 9f, 0f, 1.05f, 0f, 0f));
        PartDefinition rightFoot = rightShin.addOrReplaceChild("right_foot", CubeListBuilder.create()
                        .texOffs(30, 58).addBox(-2.5f, 0f, -4f, 5f, 3f, 6f)
                        .texOffs(130, 68).addBox(-2.5f, 1f, -7f, 1f, 2f, 3f)
                        .texOffs(139, 68).addBox(-0.5f, 1f, -7f, 1f, 2f, 3f)
                        .texOffs(148, 68).addBox(1.5f, 1f, -7f, 1f, 2f, 3f),
                PartPose.offsetAndRotation(0f, 9f, 0f, -0.5f, 0f, 0f));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create()
                        .texOffs(46, 28).addBox(-3f, -3f, 0f, 6f, 6f, 10f)
                        .texOffs(242, 58).addBox(-3.5f, -3.5f, 4f, 7f, 7f, 1f)
                        .texOffs(157, 68).addBox(-1f, -6f, 5f, 2f, 3f, 2f),
                PartPose.offsetAndRotation(0f, -1f, 15f, -0.35f, 0f, 0f));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                        .texOffs(123, 28).addBox(-2.5f, -2.5f, 0f, 5f, 5f, 10f)
                        .texOffs(316, 58).addBox(-3f, -3f, 4f, 6f, 6f, 1f)
                        .texOffs(166, 68).addBox(-1f, -5.5f, 5f, 2f, 3f, 2f),
                PartPose.offsetAndRotation(0f, 0f, 9f, 0.05f, 0f, 0f));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                        .texOffs(231, 28).addBox(-2f, -2f, 0f, 4f, 4f, 10f)
                        .texOffs(59, 68).addBox(-2.5f, -2.5f, 4f, 5f, 5f, 1f)
                        .texOffs(175, 68).addBox(-1f, -5f, 5f, 2f, 3f, 2f),
                PartPose.offsetAndRotation(0f, 0f, 9f, 0.2f, 0f, 0f));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                        .texOffs(416, 28).addBox(-1.5f, -1.5f, 0f, 3f, 3f, 10f)
                        .texOffs(184, 68).addBox(-2f, -2f, 4f, 4f, 4f, 1f)
                        .texOffs(195, 68).addBox(-1f, -4.5f, 5f, 2f, 3f, 2f),
                PartPose.offsetAndRotation(0f, 0f, 9f, 0.3f, 0f, 0f));
        PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create()
                        .texOffs(104, 45).addBox(-1f, -1f, 0f, 2f, 2f, 10f)
                        .texOffs(446, 68).addBox(-1.5f, -1.5f, 4f, 3f, 3f, 1f)
                        .texOffs(204, 68).addBox(-1f, -4f, 5f, 2f, 3f, 2f),
                PartPose.offsetAndRotation(0f, 0f, 9f, 0.3f, 0f, 0f));
        PartDefinition tailGem = tail5.addOrReplaceChild("tail_gem", CubeListBuilder.create()
                        .texOffs(243, 45).addBox(-2.5f, -2.5f, 0f, 5f, 5f, 6f)
                        .texOffs(260, 28).addBox(-1f, -7f, 2f, 2f, 12f, 2f)
                        .texOffs(455, 68).addBox(-6f, -1f, 2f, 12f, 2f, 2f),
                PartPose.offsetAndRotation(0f, 0f, 9f, 0f, 0f, 0f));
        return LayerDefinition.create(modelData, 512, 512);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    private static void fix(ModelPart part, float weight, float pitch) {
        part.xRot = Mth.lerp(weight, part.xRot, pitch);
        part.yRot = Mth.lerp(weight, part.yRot, 0);
        part.zRot = Mth.lerp(weight, part.zRot, 0);
    }

    @Override
    public void setAngles(CorruptedEchoEntity e, float limbAngle, float limbDistance,
                          float time, float headYaw, float headPitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float dt = Mth.clamp(time - e.tickCount, 0, 1);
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
        float flap = Mth.sin(t + 0.5f * Mth.sin(t)) * power;
        float lag = Mth.sin(t - 0.9f + 0.5f * Mth.sin(t - 0.9f)) * power;
        ModelPart[][] wings = {{leftWing, leftWingtip, leftFinger0, leftFinger1, leftFinger2},
                {rightWing, rightWingtip, rightFinger0, rightFinger1, rightFinger2}};
        for (int i = 0; i < 2; i++) {
            float s = i == 0 ? 1 : -1;
            ModelPart[] w = wings[i];
            float raise = wBeam * 0.4f + wSlam * 0.5f + wVolley * 0.7f + wRoar * 0.8f + wRain * 0.9f
                    + roar * 0.6f + rain * 0.7f - slam * 0.5f - stun * 0.9f;
            w[0].zRot += s * (flap * 0.5f - raise);
            w[0].yRot += s * (Mth.cos(t) * 0.14f * power - dive * 1.0f - wDive * 0.4f + volley * 0.4f);
            w[0].xRot += Mth.cos(t) * 0.12f * power;
            w[1].zRot += s * (lag * 0.3f + wDive * 0.6f - roar * 0.3f);
            w[1].yRot -= s * (dive * 0.7f + Math.max(0, -Mth.cos(t)) * 0.2f * power);
            for (int k = 2; k < 5; k++) {
                w[k].zRot += s * Mth.sin(t - 1.4f - k * 0.2f) * 0.07f * power;
                w[k].zRot -= s * dive * (k - 1) * 0.12f;
            }
        }

        // корпус реагирует на взмах и наклоняется при движении
        float speed = (float) Math.min(1, e.getDeltaMovement().horizontalDistance() * 4);
        body.y += (-lag * 2.2f + Mth.sin(time * 0.05f)) * free + stun * 6 - wSlam * 3 + slam * 4;
        body.xRot += (lag * 0.05f + speed * 0.15f) * free
                - wBeam * 0.2f - wSlam * 0.4f + slam * 0.5f - wDive * 0.45f + dive * 0.4f
                - wRoar * 0.35f + roar * 0.15f - wVolley * 0.25f + volley * 0.25f - wRain * 0.2f
                - rain * 0.3f - wVortex * 0.2f;
        body.zRot += Mth.sin(time * 0.047f) * 0.04f * free;
        body.z += wDive * 4 - dive * 4;

        // шея и голова: волна плюс взгляд на цель
        float yaw = Mth.clamp(headYaw, -50, 50) * Mth.DEG_TO_RAD * free;
        float pitch = Mth.clamp(headPitch, -40, 40) * Mth.DEG_TO_RAD * free;
        neck.yRot += yaw * 0.35f + Mth.sin(time * 0.06f) * 0.08f * free;
        neck2.yRot += yaw * 0.3f + Mth.sin(time * 0.06f - 0.8f) * 0.1f * free;
        head.yRot += yaw * 0.3f;
        head.xRot += pitch * 0.5f;
        neck.xRot += lag * 0.07f * free + beam * 0.35f - wBeam * 0.4f - wRoar * 0.5f - roar * 0.3f
                - wRain * 0.4f - rain * 0.7f + dive * 0.5f + wDive * 0.3f + stun * 0.8f + slam * 0.3f;
        neck2.xRot += Mth.sin(t - 1.6f) * 0.08f * free - wBeam * 0.3f + wRoar * 0.2f
                - roar * 0.3f + stun * 0.4f;
        head.xRot += wBeam * 0.5f - roar * 0.2f + stun * 0.3f + wTail * 0.2f;
        head.zRot += Mth.sin(time * 0.9f) * 0.07f * (roar + beam * 0.3f);
        float breathe = 0.08f + Mth.sin(time * 0.09f) * 0.07f;
        jaw.xRot += breathe * free + wBeam * 0.2f + beam * 0.35f + wRoar * 0.15f
                + roar * (0.6f + Mth.sin(time * 1.3f) * 0.1f) + dive * 0.3f + stun * 0.25f;

        // хвост: замах в одну сторону, затем хлёсткий удар по очереди сегментов
        ModelPart[] tail = {tail1, tail2, tail3, tail4, tail5};
        for (int i = 0; i < tail.length; i++) {
            float progress = Mth.clamp((age - i) / 10f, 0, 1);
            float whip = Mth.cos(progress * Mth.PI);
            tail[i].yRot += Mth.sin(time * 0.08f - i * 0.75f) * (0.12f + i * 0.04f) * free
                    + wTail * 0.45f - tailHit * whip * 0.6f;
            tail[i].xRot += Mth.sin(t - 1.2f - i * 0.6f) * 0.09f * free - dive * 0.04f
                    + stun * 0.08f - wSlam * 0.1f;
        }
        body.yRot += wTail * 0.35f - tailHit * Mth.cos(Mth.clamp(age / 10f, 0, 1) * Mth.PI) * 0.6f;
        tailGem.zRot += time * 0.05f;

        // вздрагивает от удара
        float hurt = Mth.clamp((e.hurtTime - dt) / 10f, 0, 1) * free;
        body.xRot -= hurt * 0.2f;
        body.zRot += Mth.sin(hurt * 9) * hurt * 0.12f;
        neck.xRot -= hurt * 0.25f;
        jaw.xRot += hurt * 0.4f;

        // раз в 12 секунд в покое встряхивает головой и распахивает крылья
        float cycle = (time % 240) / 40f;
        float idle = e.pose(CorruptedEchoEntity.IDLE, dt);
        float taunt = cycle < 1 ? Mth.sin(cycle * Mth.PI) * idle : 0;
        neck.xRot -= taunt * 0.35f;
        jaw.xRot += taunt * 0.55f;
        head.zRot += Mth.sin(time * 0.8f) * taunt * 0.2f;
        leftWing.zRot -= taunt * 0.45f;
        rightWing.zRot += taunt * 0.45f;
        tail1.xRot += taunt * 0.2f;

        // лапы: замах, удар, поджатие
        ModelPart[][] limbs = {{leftArm, leftForearm, leftHand, leftLeg, leftShin, leftFoot},
                {rightArm, rightForearm, rightHand, rightLeg, rightShin, rightFoot}};
        for (int i = 0; i < 2; i++) {
            float s = i == 0 ? 1 : -1;
            ModelPart[] l = limbs[i];
            float sway = Mth.sin(t - 1.5f + i * 0.9f) * free;
            l[0].xRot += sway * 0.14f - wSlam * 2.0f + slam * 0.2f - wVortex * 0.8f - vortex * 1.3f
                    - dive * 0.9f + wDive * 0.5f + stun * 0.3f - roar * 0.4f;
            l[0].zRot -= s * (wVolley * 0.4f + volley * 0.9f + roar * 0.6f + rain * 0.5f - vortex * 0.4f);
            l[1].xRot += sway * 0.18f - wSlam * 0.3f + slam * 0.7f - dive * 0.4f + stun * 0.6f;
            l[2].xRot += Mth.sin(t - 2.3f + i) * 0.2f * free - wSlam * 0.5f + slam * 0.5f
                    - vortex * 0.5f - dive * 0.4f;
            l[3].xRot += sway * 0.09f + dive * 0.9f + speed * 0.2f * free - wDive * 0.4f;
            l[4].xRot += Mth.sin(t - 2.1f + i) * 0.12f * free + dive * 0.3f - stun * 0.4f;
            l[5].xRot += Mth.sin(t - 2.7f + i) * 0.1f * free + dive * 0.4f;
        }

        body.y = Mth.lerp(beam, body.y, 2);
        body.z = Mth.lerp(beam, body.z, 0);
        fix(body, beam, 0);
        fix(neck, beam, -0.2f);
        fix(neck2, beam, 0.25f);
        fix(head, beam, 0.35f + e.beamPitch());
    }
}
