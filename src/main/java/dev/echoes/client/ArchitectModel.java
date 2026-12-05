// Сгенерировано tools/gen_architect.py из tools/architect_model.java.in — править там
package dev.echoes.client;

import dev.echoes.AshenArchitectEntity;
import dev.echoes.EchoesMod;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class ArchitectModel extends HierarchicalModel<AshenArchitectEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(EchoesMod.id("ashen_architect"), "main");

    private final ModelPart root;
    private final ModelPart hips;
    private final ModelPart skirtF;
    private final ModelPart skirtB;
    private final ModelPart skirtL;
    private final ModelPart hipchainL;
    private final ModelPart skirtR;
    private final ModelPart hipchainR;
    private final ModelPart torso;
    private final ModelPart stackL;
    private final ModelPart stackR;
    private final ModelPart stackM;
    private final ModelPart head;
    private final ModelPart hornL;
    private final ModelPart hornL2;
    private final ModelPart hornL3;
    private final ModelPart hornR;
    private final ModelPart hornR2;
    private final ModelPart hornR3;
    private final ModelPart leftPauldron;
    private final ModelPart rightPauldron;
    private final ModelPart rightArm;
    private final ModelPart rightForearm;
    private final ModelPart hammer;
    private final ModelPart leftArm;
    private final ModelPart leftForearm;
    private final ModelPart clawBase;
    private final ModelPart claw0;
    private final ModelPart claw0b;
    private final ModelPart claw1;
    private final ModelPart claw1b;
    private final ModelPart claw2;
    private final ModelPart claw2b;
    private final ModelPart armChain;
    private final ModelPart shoulderChain;
    private final ModelPart shoulderChainR;
    private final ModelPart backchain-9;
    private final ModelPart backchain7;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;

    public ArchitectModel(ModelPart root) {
        this.root = root;
        hips = root.getChild("hips");
        skirtF = hips.getChild("skirt_f");
        skirtB = hips.getChild("skirt_b");
        skirtL = hips.getChild("skirt_l");
        hipchainL = hips.getChild("hipchain_l");
        skirtR = hips.getChild("skirt_r");
        hipchainR = hips.getChild("hipchain_r");
        torso = hips.getChild("torso");
        stackL = torso.getChild("stack_l");
        stackR = torso.getChild("stack_r");
        stackM = torso.getChild("stack_m");
        head = torso.getChild("head");
        hornL = head.getChild("horn_l");
        hornL2 = hornL.getChild("horn_l2");
        hornL3 = hornL2.getChild("horn_l3");
        hornR = head.getChild("horn_r");
        hornR2 = hornR.getChild("horn_r2");
        hornR3 = hornR2.getChild("horn_r3");
        leftPauldron = torso.getChild("left_pauldron");
        rightPauldron = torso.getChild("right_pauldron");
        rightArm = rightPauldron.getChild("right_arm");
        rightForearm = rightArm.getChild("right_forearm");
        hammer = rightForearm.getChild("hammer");
        leftArm = leftPauldron.getChild("left_arm");
        leftForearm = leftArm.getChild("left_forearm");
        clawBase = leftForearm.getChild("claw_base");
        claw0 = clawBase.getChild("claw0");
        claw0b = claw0.getChild("claw0b");
        claw1 = clawBase.getChild("claw1");
        claw1b = claw1.getChild("claw1b");
        claw2 = clawBase.getChild("claw2");
        claw2b = claw2.getChild("claw2b");
        armChain = leftForearm.getChild("arm_chain");
        shoulderChain = leftPauldron.getChild("shoulder_chain");
        shoulderChainR = rightPauldron.getChild("shoulder_chain_r");
        backchain-9 = torso.getChild("backchain-9");
        backchain7 = torso.getChild("backchain7");
        leftLeg = root.getChild("left_leg");
        rightLeg = root.getChild("right_leg");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition hips = root.addOrReplaceChild("hips", CubeListBuilder.create()
                .texOffs(123, 45).addBox(-14f, -5f, -9f, 28f, 10f, 18f)
                .texOffs(346, 75).addBox(-15f, -6f, -10f, 30f, 3f, 20f)
                .texOffs(263, 203).addBox(-4f, -5f, -11f, 8f, 8f, 2f)
                .texOffs(236, 233).addBox(-1f, -3f, -11.5f, 2f, 4f, 1f)
                .texOffs(243, 101).addBox(-9f, -13f, -7f, 18f, 8f, 14f)
                .texOffs(234, 148).addBox(-10f, -11f, -8f, 20f, 2f, 16f),
                PartPose.offsetAndRotation(0f, -6f, 0f, 0f, 0f, 0f));
        PartDefinition skirtF = hips.addOrReplaceChild("skirt_f", CubeListBuilder.create()
                .texOffs(163, 169).addBox(-6f, 0f, -1f, 12f, 13f, 3f)
                .texOffs(0, 226).addBox(-6f, 11f, -1.5f, 12f, 2f, 4f)
                .texOffs(434, 203).addBox(-4f, 2f, -1.5f, 2f, 8f, 1f)
                .texOffs(441, 203).addBox(2f, 2f, -1.5f, 2f, 8f, 1f),
                PartPose.offsetAndRotation(0f, 3f, -10f, -0.12f, 0f, 0f));
        PartDefinition skirtB = hips.addOrReplaceChild("skirt_b", CubeListBuilder.create()
                .texOffs(447, 169).addBox(-10f, 0f, -1f, 20f, 12f, 3f)
                .texOffs(33, 226).addBox(-10f, 10f, -1.5f, 20f, 2f, 4f)
                .texOffs(109, 216).addBox(-8f, 2f, -1.5f, 2f, 7f, 1f)
                .texOffs(116, 216).addBox(6f, 2f, -1.5f, 2f, 7f, 1f),
                PartPose.offsetAndRotation(0f, 3f, 10f, 0.15f, 0f, 0f));
        PartDefinition skirtL = hips.addOrReplaceChild("skirt_l", CubeListBuilder.create()
                .texOffs(429, 45).addBox(-1.5f, 0f, -7f, 3f, 11f, 14f)
                .texOffs(194, 169).addBox(-2f, 9f, -7f, 4f, 2f, 14f),
                PartPose.offsetAndRotation(15f, 2f, 0f, 0f, 0f, -0.2f));
        PartDefinition hipchainL = hips.addOrReplaceChild("hipchain_l", CubeListBuilder.create()
                .texOffs(82, 226).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(87, 226).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(179, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(186, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f)
                .texOffs(92, 226).addBox(-0.5f, 4f, -2f, 1f, 5f, 1f)
                .texOffs(97, 226).addBox(-0.5f, 4f, 1f, 1f, 5f, 1f)
                .texOffs(375, 240).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f)
                .texOffs(382, 240).addBox(-0.5f, 8f, -1f, 1f, 1f, 2f)
                .texOffs(102, 226).addBox(-2f, 8f, -0.5f, 1f, 5f, 1f)
                .texOffs(107, 226).addBox(1f, 8f, -0.5f, 1f, 5f, 1f)
                .texOffs(193, 245).addBox(-1f, 8f, -0.5f, 2f, 1f, 1f)
                .texOffs(200, 245).addBox(-1f, 12f, -0.5f, 2f, 1f, 1f)
                .texOffs(112, 226).addBox(-0.5f, 12f, -2f, 1f, 5f, 1f)
                .texOffs(117, 226).addBox(-0.5f, 12f, 1f, 1f, 5f, 1f)
                .texOffs(389, 240).addBox(-0.5f, 12f, -1f, 1f, 1f, 2f)
                .texOffs(396, 240).addBox(-0.5f, 16f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(13f, 0f, -11f, -0.1f, 0f, -0.12f));
        PartDefinition skirtR = hips.addOrReplaceChild("skirt_r", CubeListBuilder.create()
                .texOffs(464, 45).addBox(-1.5f, 0f, -7f, 3f, 11f, 14f)
                .texOffs(231, 169).addBox(-2f, 9f, -7f, 4f, 2f, 14f),
                PartPose.offsetAndRotation(-15f, 2f, 0f, 0f, 0f, 0.2f));
        PartDefinition hipchainR = hips.addOrReplaceChild("hipchain_r", CubeListBuilder.create()
                .texOffs(122, 226).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(127, 226).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(207, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(214, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f)
                .texOffs(132, 226).addBox(-0.5f, 4f, -2f, 1f, 5f, 1f)
                .texOffs(137, 226).addBox(-0.5f, 4f, 1f, 1f, 5f, 1f)
                .texOffs(403, 240).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f)
                .texOffs(410, 240).addBox(-0.5f, 8f, -1f, 1f, 1f, 2f)
                .texOffs(142, 226).addBox(-2f, 8f, -0.5f, 1f, 5f, 1f)
                .texOffs(147, 226).addBox(1f, 8f, -0.5f, 1f, 5f, 1f)
                .texOffs(221, 245).addBox(-1f, 8f, -0.5f, 2f, 1f, 1f)
                .texOffs(228, 245).addBox(-1f, 12f, -0.5f, 2f, 1f, 1f)
                .texOffs(152, 226).addBox(-0.5f, 12f, -2f, 1f, 5f, 1f)
                .texOffs(157, 226).addBox(-0.5f, 12f, 1f, 1f, 5f, 1f)
                .texOffs(417, 240).addBox(-0.5f, 12f, -1f, 1f, 1f, 2f)
                .texOffs(424, 240).addBox(-0.5f, 16f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(-13f, 0f, -11f, -0.1f, 0f, 0.12f));
        PartDefinition torso = hips.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-17f, -27f, -11f, 34f, 22f, 22f)
                .texOffs(0, 101).addBox(-14f, -5f, -9f, 28f, 5f, 18f)
                .texOffs(0, 45).addBox(-20f, -33f, -9f, 40f, 8f, 21f)
                .texOffs(243, 233).addBox(-18f, -25f, -12f, 36f, 3f, 2f)
                .texOffs(320, 233).addBox(-18f, -8f, -12f, 36f, 3f, 2f)
                .texOffs(0, 75).addBox(-18f, -17f, -11.5f, 2f, 2f, 23f)
                .texOffs(51, 75).addBox(16f, -17f, -11.5f, 2f, 2f, 23f)
                .texOffs(268, 169).addBox(-9f, -22f, -12f, 18f, 15f, 1f)
                .texOffs(162, 226).addBox(-12f, -25f, -14f, 24f, 3f, 3f)
                .texOffs(217, 226).addBox(-12f, -7f, -14f, 24f, 3f, 3f)
                .texOffs(307, 148).addBox(-12f, -22f, -14f, 3f, 15f, 3f)
                .texOffs(320, 148).addBox(9f, -22f, -14f, 3f, 15f, 3f)
                .texOffs(358, 148).addBox(-6f, -22f, -13.5f, 2f, 15f, 2f)
                .texOffs(367, 148).addBox(-1f, -22f, -13.5f, 2f, 15f, 2f)
                .texOffs(376, 148).addBox(4f, -22f, -13.5f, 2f, 15f, 2f)
                .texOffs(431, 240).addBox(-9f, -15f, -13f, 18f, 2f, 1f)
                .texOffs(470, 240).addBox(-12f, -25f, -15f, 2f, 2f, 1f)
                .texOffs(477, 240).addBox(-12f, -6f, -15f, 2f, 2f, 1f)
                .texOffs(484, 240).addBox(10f, -25f, -15f, 2f, 2f, 1f)
                .texOffs(491, 240).addBox(10f, -6f, -15f, 2f, 2f, 1f)
                .texOffs(389, 187).addBox(-17f, -33f, -12f, 7f, 8f, 4f)
                .texOffs(412, 187).addBox(10f, -33f, -12f, 7f, 8f, 4f)
                .texOffs(308, 101).addBox(-26f, -24f, -6f, 9f, 10f, 12f)
                .texOffs(359, 45).addBox(-23f, -25f, -7f, 3f, 12f, 14f)
                .texOffs(351, 101).addBox(17f, -24f, -6f, 9f, 10f, 12f)
                .texOffs(394, 45).addBox(20f, -25f, -7f, 3f, 12f, 14f)
                .texOffs(448, 203).addBox(-9f, -32f, -11f, 18f, 6f, 3f)
                .texOffs(397, 233).addBox(-1f, -31f, -11.5f, 2f, 4f, 1f),
                PartPose.offsetAndRotation(0f, -12f, 0f, 0.12f, 0f, 0f));
        PartDefinition stackL = torso.addOrReplaceChild("stack_l", CubeListBuilder.create()
                .texOffs(216, 45).addBox(-3.5f, -16f, -3.5f, 7f, 20f, 7f)
                .texOffs(435, 187).addBox(-4.5f, -7.2f, -4.5f, 9f, 3f, 9f)
                .texOffs(0, 240).addBox(-4.5f, -19f, -4.5f, 9f, 2f, 2f)
                .texOffs(23, 240).addBox(-4.5f, -19f, 2.5f, 9f, 2f, 2f)
                .texOffs(202, 216).addBox(-4.5f, -19f, -2.5f, 2f, 2f, 5f)
                .texOffs(217, 216).addBox(2.5f, -19f, -2.5f, 2f, 2f, 5f)
                .texOffs(272, 226).addBox(-2.5f, -17f, -2.5f, 5f, 1f, 5f),
                PartPose.offsetAndRotation(13f, -29f, 11f, -0.55f, 0f, 0.28f));
        PartDefinition stackR = torso.addOrReplaceChild("stack_r", CubeListBuilder.create()
                .texOffs(394, 101).addBox(-3.5f, -11f, -3.5f, 7f, 15f, 7f)
                .texOffs(472, 187).addBox(-4.5f, -4.95f, -4.5f, 9f, 3f, 9f)
                .texOffs(46, 240).addBox(-4.5f, -14f, -4.5f, 9f, 2f, 2f)
                .texOffs(69, 240).addBox(-4.5f, -14f, 2.5f, 9f, 2f, 2f)
                .texOffs(232, 216).addBox(-4.5f, -14f, -2.5f, 2f, 2f, 5f)
                .texOffs(247, 216).addBox(2.5f, -14f, -2.5f, 2f, 2f, 5f)
                .texOffs(293, 226).addBox(-2.5f, -12f, -2.5f, 5f, 1f, 5f),
                PartPose.offsetAndRotation(-13f, -29f, 11f, -0.55f, 0f, -0.28f));
        PartDefinition stackM = torso.addOrReplaceChild("stack_m", CubeListBuilder.create()
                .texOffs(333, 148).addBox(-3f, -8f, -3f, 6f, 12f, 6f)
                .texOffs(167, 203).addBox(-4f, -3.6f, -4f, 8f, 3f, 8f)
                .texOffs(92, 240).addBox(-4f, -11f, -4f, 8f, 2f, 2f)
                .texOffs(113, 240).addBox(-4f, -11f, 2f, 8f, 2f, 2f)
                .texOffs(314, 226).addBox(-4f, -11f, -2f, 2f, 2f, 4f)
                .texOffs(327, 226).addBox(2f, -11f, -2f, 2f, 2f, 4f)
                .texOffs(404, 233).addBox(-2f, -9f, -2f, 4f, 1f, 4f),
                PartPose.offsetAndRotation(0f, -29f, 11f, -0.8f, 0f, 0f));
        PartDefinition head = torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(413, 125).addBox(-10.5f, -2.5f, -10.5f, 21f, 4f, 16f)
                .texOffs(245, 45).addBox(-9f, -15.5f, -10.5f, 18f, 13f, 14f)
                .texOffs(150, 125).addBox(-10.5f, -19.5f, -11.5f, 21f, 5f, 16f)
                .texOffs(0, 187).addBox(-8f, -22f, -9f, 16f, 3f, 12f)
                .texOffs(0, 216).addBox(-4f, -24.5f, -6.5f, 8f, 3f, 6f)
                .texOffs(262, 216).addBox(-10.5f, -14.5f, -13f, 21f, 4f, 3f)
                .texOffs(134, 240).addBox(-8f, -10.5f, -11f, 16f, 3f, 1f)
                .texOffs(340, 226).addBox(-10.5f, -8f, -13f, 9f, 3f, 3f)
                .texOffs(365, 226).addBox(1.5f, -8f, -13f, 9f, 3f, 3f)
                .texOffs(29, 216).addBox(-8f, -5f, -13f, 16f, 5f, 4f)
                .texOffs(57, 148).addBox(-1.5f, -23.5f, -12.5f, 3f, 18f, 1f)
                .texOffs(390, 226).addBox(-5f, -5f, -13.5f, 1f, 5f, 1f)
                .texOffs(395, 226).addBox(-2f, -5f, -13.5f, 1f, 5f, 1f)
                .texOffs(400, 226).addBox(1.5f, -5f, -13.5f, 1f, 5f, 1f)
                .texOffs(405, 226).addBox(4f, -5f, -13.5f, 1f, 5f, 1f),
                PartPose.offsetAndRotation(0f, -35f, -12f, -0.1f, 0f, 0f));
        PartDefinition hornL = head.addOrReplaceChild("horn_l", CubeListBuilder.create()
                .texOffs(385, 148).addBox(0f, -4f, -4.5f, 13f, 8f, 9f)
                .texOffs(66, 148).addBox(10.5f, -4.5f, -5f, 3f, 9f, 10f),
                PartPose.offsetAndRotation(9.1f, -15.6f, -3.9f, 0f, 0f, 0f));
        PartDefinition hornL2 = hornL.addOrReplaceChild("horn_l2", CubeListBuilder.create()
                .texOffs(0, 203).addBox(-1.5f, -3f, -3f, 13f, 6f, 6f)
                .texOffs(307, 169).addBox(8f, -4f, -4f, 3f, 8f, 8f),
                PartPose.offsetAndRotation(13f, 0f, 0f, 0f, 0f, -0.8f));
        PartDefinition hornL3 = hornL2.addOrReplaceChild("horn_l3", CubeListBuilder.create()
                .texOffs(284, 203).addBox(-1.5f, -2.5f, -2.5f, 12f, 5f, 5f)
                .texOffs(39, 203).addBox(8f, -3f, -3f, 3f, 6f, 6f)
                .texOffs(123, 216).addBox(10.5f, -2f, -2f, 3f, 4f, 4f),
                PartPose.offsetAndRotation(11.7f, 0f, 0f, 0f, 0f, -0.65f));
        PartDefinition hornR = head.addOrReplaceChild("horn_r", CubeListBuilder.create()
                .texOffs(430, 148).addBox(-13f, -4f, -4.5f, 13f, 8f, 9f)
                .texOffs(93, 148).addBox(-13f, -4.5f, -5f, 3f, 9f, 10f),
                PartPose.offsetAndRotation(-9.1f, -15.6f, -3.9f, 0f, 0f, 0f));
        PartDefinition hornR2 = hornR.addOrReplaceChild("horn_r2", CubeListBuilder.create()
                .texOffs(58, 203).addBox(-11.5f, -3f, -3f, 13f, 6f, 6f)
                .texOffs(330, 169).addBox(-10.5f, -4f, -4f, 3f, 8f, 8f),
                PartPose.offsetAndRotation(-13f, 0f, 0f, 0f, 0f, 0.8f));
        PartDefinition hornR3 = hornR2.addOrReplaceChild("horn_r3", CubeListBuilder.create()
                .texOffs(319, 203).addBox(-10.5f, -2.5f, -2.5f, 12f, 5f, 5f)
                .texOffs(97, 203).addBox(-10.5f, -3f, -3f, 3f, 6f, 6f)
                .texOffs(138, 216).addBox(-13f, -2f, -2f, 3f, 4f, 4f),
                PartPose.offsetAndRotation(-11.7f, 0f, 0f, 0f, 0f, 0.65f));
        PartDefinition leftPauldron = torso.addOrReplaceChild("left_pauldron", CubeListBuilder.create()
                .texOffs(336, 0).addBox(-8f, -8f, -10f, 16f, 13f, 20f)
                .texOffs(120, 148).addBox(-6f, -11f, -8f, 12f, 3f, 16f)
                .texOffs(102, 75).addBox(-9f, 3f, -11f, 18f, 3f, 22f)
                .texOffs(169, 240).addBox(-9f, -5f, -11f, 18f, 2f, 2f)
                .texOffs(210, 240).addBox(-9f, -5f, 9f, 18f, 2f, 2f)
                .texOffs(354, 203).addBox(-1f, -17f, -5f, 4f, 6f, 4f)
                .texOffs(410, 226).addBox(-0.5f, -20f, -4.5f, 3f, 3f, 3f)
                .texOffs(311, 216).addBox(-4f, -15f, 3f, 3f, 4f, 3f)
                .texOffs(498, 240).addBox(-2f, -1f, -10.5f, 4f, 2f, 1f),
                PartPose.offsetAndRotation(29f, -22f, 0f, 0f, 0f, 0.2f));
        PartDefinition rightPauldron = torso.addOrReplaceChild("right_pauldron", CubeListBuilder.create()
                .texOffs(409, 0).addBox(-8f, -8f, -10f, 16f, 13f, 20f)
                .texOffs(177, 148).addBox(-6f, -11f, -8f, 12f, 3f, 16f)
                .texOffs(183, 75).addBox(-9f, 3f, -11f, 18f, 3f, 22f)
                .texOffs(251, 240).addBox(-9f, -5f, -11f, 18f, 2f, 2f)
                .texOffs(292, 240).addBox(-9f, -5f, 9f, 18f, 2f, 2f)
                .texOffs(371, 203).addBox(-1f, -17f, -5f, 4f, 6f, 4f)
                .texOffs(423, 226).addBox(-0.5f, -20f, -4.5f, 3f, 3f, 3f)
                .texOffs(324, 216).addBox(-4f, -15f, 3f, 3f, 4f, 3f)
                .texOffs(0, 245).addBox(-2f, -1f, -10.5f, 4f, 2f, 1f),
                PartPose.offsetAndRotation(-29f, -22f, 0f, 0f, 0f, -0.2f));
        PartDefinition rightArm = rightPauldron.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(305, 75).addBox(-5f, 0f, -5f, 10f, 14f, 10f)
                .texOffs(57, 187).addBox(-6f, 5f, -6f, 12f, 3f, 12f),
                PartPose.offsetAndRotation(-2f, 5f, 0f, -0.15f, 0f, 0.2f));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                .texOffs(310, 45).addBox(-6f, -2f, -6f, 12f, 15f, 12f)
                .texOffs(0, 169).addBox(-7f, 9f, -7f, 14f, 3f, 14f)
                .texOffs(337, 216).addBox(-1f, 2f, -6.5f, 2f, 6f, 1f)
                .texOffs(388, 203).addBox(-3f, -3f, 4f, 6f, 5f, 5f),
                PartPose.offsetAndRotation(0f, 14f, 0f, -0.45f, 0f, -0.05f));
        PartDefinition hammer = rightForearm.addOrReplaceChild("hammer", CubeListBuilder.create()
                .texOffs(253, 187).addBox(-4f, -1f, -4f, 8f, 6f, 8f)
                .texOffs(113, 0).addBox(-10f, 4f, -12f, 20f, 15f, 24f)
                .texOffs(225, 125).addBox(-11f, 3f, -9f, 22f, 17f, 4f)
                .texOffs(278, 125).addBox(-11f, 3f, 5f, 22f, 17f, 4f)
                .texOffs(353, 169).addBox(-11f, 5f, -15f, 22f, 13f, 3f)
                .texOffs(153, 216).addBox(-8f, 8f, -15.5f, 16f, 7f, 1f)
                .texOffs(235, 245).addBox(-9f, 11f, -16f, 18f, 1f, 1f)
                .texOffs(404, 169).addBox(-8f, 6f, 12f, 16f, 11f, 5f)
                .texOffs(200, 203).addBox(-4f, 8f, 17f, 8f, 7f, 4f)
                .texOffs(57, 169).addBox(-6f, 18.5f, -8f, 12f, 1f, 16f),
                PartPose.offsetAndRotation(0f, 13f, 0f, 0.6f, 0f, -0f));
        PartDefinition leftArm = leftPauldron.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(423, 101).addBox(-4f, 0f, -4f, 8f, 14f, 8f)
                .texOffs(348, 187).addBox(-5f, 6f, -5f, 10f, 3f, 10f),
                PartPose.offsetAndRotation(2f, 5f, 0f, -0.15f, 0f, -0.2f));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                .texOffs(264, 75).addBox(-5f, -2f, -5f, 10f, 15f, 10f)
                .texOffs(106, 187).addBox(-6f, 8f, -6f, 12f, 3f, 12f)
                .texOffs(411, 203).addBox(-3f, -3f, 3f, 6f, 5f, 5f)
                .texOffs(0, 148).addBox(-7f, 10f, -7f, 14f, 6f, 14f)
                .texOffs(436, 226).addBox(-1f, 2f, -5.5f, 2f, 5f, 1f),
                PartPose.offsetAndRotation(0f, 14f, 0f, -0.5f, 0f, 0.05f));
        PartDefinition clawBase = leftForearm.addOrReplaceChild("claw_base", CubeListBuilder.create()
                .texOffs(114, 169).addBox(-6f, 0f, -6f, 12f, 5f, 12f)
                .texOffs(344, 216).addBox(-3f, 4.5f, -3f, 6f, 1f, 6f),
                PartPose.offsetAndRotation(0f, 16f, 0f, 0.5f, 0f, 0f));
        PartDefinition claw0 = clawBase.addOrReplaceChild("claw0", CubeListBuilder.create()
                .texOffs(116, 203).addBox(-2f, 0f, -2f, 4f, 8f, 4f)
                .texOffs(369, 216).addBox(-2.5f, 6f, -2.5f, 5f, 2f, 5f),
                PartPose.offsetAndRotation(-5f, 4f, -4f, -0.25f, 0f, 0.4f));
        PartDefinition claw0b = claw0.addOrReplaceChild("claw0b", CubeListBuilder.create()
                .texOffs(70, 216).addBox(-1.5f, 0f, -1.5f, 3f, 6f, 3f)
                .texOffs(421, 233).addBox(-1f, 6f, -1f, 2f, 3f, 2f),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0.5f, 0f, -0.64f));
        PartDefinition claw1 = clawBase.addOrReplaceChild("claw1", CubeListBuilder.create()
                .texOffs(133, 203).addBox(-2f, 0f, -2f, 4f, 8f, 4f)
                .texOffs(390, 216).addBox(-2.5f, 6f, -2.5f, 5f, 2f, 5f),
                PartPose.offsetAndRotation(5f, 4f, -4f, -0.25f, 0f, -0.4f));
        PartDefinition claw1b = claw1.addOrReplaceChild("claw1b", CubeListBuilder.create()
                .texOffs(83, 216).addBox(-1.5f, 0f, -1.5f, 3f, 6f, 3f)
                .texOffs(430, 233).addBox(-1f, 6f, -1f, 2f, 3f, 2f),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0.5f, 0f, 0.64f));
        PartDefinition claw2 = clawBase.addOrReplaceChild("claw2", CubeListBuilder.create()
                .texOffs(150, 203).addBox(-2f, 0f, -2f, 4f, 8f, 4f)
                .texOffs(411, 216).addBox(-2.5f, 6f, -2.5f, 5f, 2f, 5f),
                PartPose.offsetAndRotation(0f, 4f, 5f, 0.45f, 0f, 0f));
        PartDefinition claw2b = claw2.addOrReplaceChild("claw2b", CubeListBuilder.create()
                .texOffs(96, 216).addBox(-1.5f, 0f, -1.5f, 3f, 6f, 3f)
                .texOffs(439, 233).addBox(-1f, 6f, -1f, 2f, 3f, 2f),
                PartPose.offsetAndRotation(0f, 8f, 0f, -0.7f, 0f, 0f));
        PartDefinition armChain = leftForearm.addOrReplaceChild("arm_chain", CubeListBuilder.create()
                .texOffs(443, 226).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(448, 226).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(274, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(281, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f)
                .texOffs(453, 226).addBox(-0.5f, 4f, -2f, 1f, 5f, 1f)
                .texOffs(458, 226).addBox(-0.5f, 4f, 1f, 1f, 5f, 1f)
                .texOffs(11, 245).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f)
                .texOffs(18, 245).addBox(-0.5f, 8f, -1f, 1f, 1f, 2f)
                .texOffs(463, 226).addBox(-2f, 8f, -0.5f, 1f, 5f, 1f)
                .texOffs(468, 226).addBox(1f, 8f, -0.5f, 1f, 5f, 1f)
                .texOffs(288, 245).addBox(-1f, 8f, -0.5f, 2f, 1f, 1f)
                .texOffs(295, 245).addBox(-1f, 12f, -0.5f, 2f, 1f, 1f)
                .texOffs(473, 226).addBox(-0.5f, 12f, -2f, 1f, 5f, 1f)
                .texOffs(478, 226).addBox(-0.5f, 12f, 1f, 1f, 5f, 1f)
                .texOffs(25, 245).addBox(-0.5f, 12f, -1f, 1f, 1f, 2f)
                .texOffs(32, 245).addBox(-0.5f, 16f, -1f, 1f, 1f, 2f)
                .texOffs(483, 226).addBox(-2f, 16f, -0.5f, 1f, 5f, 1f)
                .texOffs(488, 226).addBox(1f, 16f, -0.5f, 1f, 5f, 1f)
                .texOffs(302, 245).addBox(-1f, 16f, -0.5f, 2f, 1f, 1f)
                .texOffs(309, 245).addBox(-1f, 20f, -0.5f, 2f, 1f, 1f)
                .texOffs(493, 226).addBox(-0.5f, 20f, -2f, 1f, 5f, 1f)
                .texOffs(498, 226).addBox(-0.5f, 20f, 1f, 1f, 5f, 1f)
                .texOffs(39, 245).addBox(-0.5f, 20f, -1f, 1f, 1f, 2f)
                .texOffs(46, 245).addBox(-0.5f, 24f, -1f, 1f, 1f, 2f)
                .texOffs(503, 226).addBox(-2f, 24f, -0.5f, 1f, 5f, 1f)
                .texOffs(508, 226).addBox(1f, 24f, -0.5f, 1f, 5f, 1f)
                .texOffs(316, 245).addBox(-1f, 24f, -0.5f, 2f, 1f, 1f)
                .texOffs(323, 245).addBox(-1f, 28f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(7f, 0f, 0f, 0.25f, 0f, -0.08f));
        PartDefinition shoulderChain = leftPauldron.addOrReplaceChild("shoulder_chain", CubeListBuilder.create()
                .texOffs(0, 233).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(5, 233).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(330, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(337, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f)
                .texOffs(10, 233).addBox(-0.5f, 4f, -2f, 1f, 5f, 1f)
                .texOffs(15, 233).addBox(-0.5f, 4f, 1f, 1f, 5f, 1f)
                .texOffs(53, 245).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f)
                .texOffs(60, 245).addBox(-0.5f, 8f, -1f, 1f, 1f, 2f)
                .texOffs(20, 233).addBox(-2f, 8f, -0.5f, 1f, 5f, 1f)
                .texOffs(25, 233).addBox(1f, 8f, -0.5f, 1f, 5f, 1f)
                .texOffs(344, 245).addBox(-1f, 8f, -0.5f, 2f, 1f, 1f)
                .texOffs(351, 245).addBox(-1f, 12f, -0.5f, 2f, 1f, 1f)
                .texOffs(30, 233).addBox(-0.5f, 12f, -2f, 1f, 5f, 1f)
                .texOffs(35, 233).addBox(-0.5f, 12f, 1f, 1f, 5f, 1f)
                .texOffs(67, 245).addBox(-0.5f, 12f, -1f, 1f, 1f, 2f)
                .texOffs(74, 245).addBox(-0.5f, 16f, -1f, 1f, 1f, 2f)
                .texOffs(40, 233).addBox(-2f, 16f, -0.5f, 1f, 5f, 1f)
                .texOffs(45, 233).addBox(1f, 16f, -0.5f, 1f, 5f, 1f)
                .texOffs(358, 245).addBox(-1f, 16f, -0.5f, 2f, 1f, 1f)
                .texOffs(365, 245).addBox(-1f, 20f, -0.5f, 2f, 1f, 1f)
                .texOffs(50, 233).addBox(-0.5f, 20f, -2f, 1f, 5f, 1f)
                .texOffs(55, 233).addBox(-0.5f, 20f, 1f, 1f, 5f, 1f)
                .texOffs(81, 245).addBox(-0.5f, 20f, -1f, 1f, 1f, 2f)
                .texOffs(88, 245).addBox(-0.5f, 24f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(6f, 4f, -11f, 0.1f, 0f, 0.05f));
        PartDefinition shoulderChainR = rightPauldron.addOrReplaceChild("shoulder_chain_r", CubeListBuilder.create()
                .texOffs(60, 233).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(65, 233).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(372, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(379, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f)
                .texOffs(70, 233).addBox(-0.5f, 4f, -2f, 1f, 5f, 1f)
                .texOffs(75, 233).addBox(-0.5f, 4f, 1f, 1f, 5f, 1f)
                .texOffs(95, 245).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f)
                .texOffs(102, 245).addBox(-0.5f, 8f, -1f, 1f, 1f, 2f)
                .texOffs(80, 233).addBox(-2f, 8f, -0.5f, 1f, 5f, 1f)
                .texOffs(85, 233).addBox(1f, 8f, -0.5f, 1f, 5f, 1f)
                .texOffs(386, 245).addBox(-1f, 8f, -0.5f, 2f, 1f, 1f)
                .texOffs(393, 245).addBox(-1f, 12f, -0.5f, 2f, 1f, 1f)
                .texOffs(90, 233).addBox(-0.5f, 12f, -2f, 1f, 5f, 1f)
                .texOffs(95, 233).addBox(-0.5f, 12f, 1f, 1f, 5f, 1f)
                .texOffs(109, 245).addBox(-0.5f, 12f, -1f, 1f, 1f, 2f)
                .texOffs(116, 245).addBox(-0.5f, 16f, -1f, 1f, 1f, 2f)
                .texOffs(100, 233).addBox(-2f, 16f, -0.5f, 1f, 5f, 1f)
                .texOffs(105, 233).addBox(1f, 16f, -0.5f, 1f, 5f, 1f)
                .texOffs(400, 245).addBox(-1f, 16f, -0.5f, 2f, 1f, 1f)
                .texOffs(407, 245).addBox(-1f, 20f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(-6f, 4f, 10f, 0.2f, 0f, 0.1f));
        PartDefinition backchain-9 = torso.addOrReplaceChild("backchain-9", CubeListBuilder.create()
                .texOffs(110, 233).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(115, 233).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(414, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(421, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f)
                .texOffs(120, 233).addBox(-0.5f, 4f, -2f, 1f, 5f, 1f)
                .texOffs(125, 233).addBox(-0.5f, 4f, 1f, 1f, 5f, 1f)
                .texOffs(123, 245).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f)
                .texOffs(130, 245).addBox(-0.5f, 8f, -1f, 1f, 1f, 2f)
                .texOffs(130, 233).addBox(-2f, 8f, -0.5f, 1f, 5f, 1f)
                .texOffs(135, 233).addBox(1f, 8f, -0.5f, 1f, 5f, 1f)
                .texOffs(428, 245).addBox(-1f, 8f, -0.5f, 2f, 1f, 1f)
                .texOffs(435, 245).addBox(-1f, 12f, -0.5f, 2f, 1f, 1f)
                .texOffs(140, 233).addBox(-0.5f, 12f, -2f, 1f, 5f, 1f)
                .texOffs(145, 233).addBox(-0.5f, 12f, 1f, 1f, 5f, 1f)
                .texOffs(137, 245).addBox(-0.5f, 12f, -1f, 1f, 1f, 2f)
                .texOffs(144, 245).addBox(-0.5f, 16f, -1f, 1f, 1f, 2f)
                .texOffs(150, 233).addBox(-2f, 16f, -0.5f, 1f, 5f, 1f)
                .texOffs(155, 233).addBox(1f, 16f, -0.5f, 1f, 5f, 1f)
                .texOffs(442, 245).addBox(-1f, 16f, -0.5f, 2f, 1f, 1f)
                .texOffs(449, 245).addBox(-1f, 20f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(-9f, -8f, 12f, 0.25f, 0f, 0f));
        PartDefinition backchain7 = torso.addOrReplaceChild("backchain7", CubeListBuilder.create()
                .texOffs(160, 233).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(165, 233).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(456, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(463, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f)
                .texOffs(170, 233).addBox(-0.5f, 4f, -2f, 1f, 5f, 1f)
                .texOffs(175, 233).addBox(-0.5f, 4f, 1f, 1f, 5f, 1f)
                .texOffs(151, 245).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f)
                .texOffs(158, 245).addBox(-0.5f, 8f, -1f, 1f, 1f, 2f)
                .texOffs(180, 233).addBox(-2f, 8f, -0.5f, 1f, 5f, 1f)
                .texOffs(185, 233).addBox(1f, 8f, -0.5f, 1f, 5f, 1f)
                .texOffs(470, 245).addBox(-1f, 8f, -0.5f, 2f, 1f, 1f)
                .texOffs(477, 245).addBox(-1f, 12f, -0.5f, 2f, 1f, 1f)
                .texOffs(190, 233).addBox(-0.5f, 12f, -2f, 1f, 5f, 1f)
                .texOffs(195, 233).addBox(-0.5f, 12f, 1f, 1f, 5f, 1f)
                .texOffs(165, 245).addBox(-0.5f, 12f, -1f, 1f, 1f, 2f)
                .texOffs(172, 245).addBox(-0.5f, 16f, -1f, 1f, 1f, 2f)
                .texOffs(200, 233).addBox(-2f, 16f, -0.5f, 1f, 5f, 1f)
                .texOffs(205, 233).addBox(1f, 16f, -0.5f, 1f, 5f, 1f)
                .texOffs(484, 245).addBox(-1f, 16f, -0.5f, 2f, 1f, 1f)
                .texOffs(491, 245).addBox(-1f, 20f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(7f, -8f, 12f, 0.25f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(331, 125).addBox(-5f, 2f, -5f, 10f, 11f, 10f)
                .texOffs(155, 187).addBox(-6f, 5f, -6f, 12f, 3f, 12f)
                .texOffs(202, 0).addBox(-8f, 12f, -9f, 16f, 17f, 17f)
                .texOffs(0, 125).addBox(-9f, 13f, -10f, 18f, 3f, 19f)
                .texOffs(93, 101).addBox(-9f, 26f, -10f, 18f, 4f, 19f)
                .texOffs(286, 187).addBox(-5f, 9f, -12f, 10f, 9f, 5f)
                .texOffs(333, 240).addBox(-4f, 10f, -13f, 8f, 2f, 2f)
                .texOffs(188, 216).addBox(-1f, 19f, -9.5f, 2f, 7f, 1f)
                .texOffs(432, 216).addBox(-7f, 27f, -14f, 4f, 3f, 4f)
                .texOffs(449, 216).addBox(3f, 27f, -14f, 4f, 3f, 4f)
                .texOffs(448, 233).addBox(-6f, 28f, -17f, 2f, 2f, 3f)
                .texOffs(459, 233).addBox(4f, 28f, -17f, 2f, 2f, 3f)
                .texOffs(225, 203).addBox(8f, 24f, -3f, 4f, 6f, 5f)
                .texOffs(210, 233).addBox(11f, 27f, -2f, 3f, 3f, 3f),
                PartPose.offsetAndRotation(11f, -6f, 1f, 0f, 0f, -0.07f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(372, 125).addBox(-5f, 2f, -5f, 10f, 11f, 10f)
                .texOffs(204, 187).addBox(-6f, 5f, -6f, 12f, 3f, 12f)
                .texOffs(269, 0).addBox(-8f, 12f, -9f, 16f, 17f, 17f)
                .texOffs(75, 125).addBox(-9f, 13f, -10f, 18f, 3f, 19f)
                .texOffs(168, 101).addBox(-9f, 26f, -10f, 18f, 4f, 19f)
                .texOffs(317, 187).addBox(-5f, 9f, -12f, 10f, 9f, 5f)
                .texOffs(354, 240).addBox(-4f, 10f, -13f, 8f, 2f, 2f)
                .texOffs(195, 216).addBox(-1f, 19f, -9.5f, 2f, 7f, 1f)
                .texOffs(466, 216).addBox(-7f, 27f, -14f, 4f, 3f, 4f)
                .texOffs(483, 216).addBox(3f, 27f, -14f, 4f, 3f, 4f)
                .texOffs(470, 233).addBox(-6f, 28f, -17f, 2f, 2f, 3f)
                .texOffs(481, 233).addBox(4f, 28f, -17f, 2f, 2f, 3f)
                .texOffs(244, 203).addBox(-12f, 24f, -3f, 4f, 6f, 5f)
                .texOffs(223, 233).addBox(-14f, 27f, -2f, 3f, 3f, 3f),
                PartPose.offsetAndRotation(-11f, -6f, 1f, 0f, 0f, 0.07f));
        return LayerDefinition.create(mesh, 512, 512);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(AshenArchitectEntity entity, float limbSwing, float limbAmount,
                          float age, float headYaw, float headPitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = Math.min(limbAmount, 1.0f);
        float step = limbSwing * 0.45f;

        // дыхание горнила, покачивание цепей и пластин
        float breath = Mth.sin(age * 0.07f);
        torso.xRot += breath * 0.018f;
        torso.y += breath * 0.5f;
        leftPauldron.zRot -= breath * 0.025f;
        rightPauldron.zRot += breath * 0.025f;
        head.yRot += headYaw * Mth.DEG_TO_RAD * 0.7f;
        head.xRot += headPitch * Mth.DEG_TO_RAD * 0.4f;
        float sway = Mth.sin(age * 0.09f) * 0.06f + Mth.sin(step) * 0.25f * walk;
        armChain.xRot += sway;
        shoulderChain.xRot += sway * 0.7f;
        shoulderChainR.xRot -= sway * 0.7f;
        hipchainL.xRot += sway;
        hipchainR.xRot -= sway;
        skirtF.xRot -= Math.abs(Mth.sin(step)) * 0.18f * walk;
        skirtB.xRot += Math.abs(Mth.sin(step)) * 0.18f * walk;

        // тяжёлый шаг: ноги поднимаются по очереди, корпус переваливается
        leftLeg.xRot += Mth.sin(step) * 0.45f * walk;
        rightLeg.xRot -= Mth.sin(step) * 0.45f * walk;
        leftLeg.y -= Math.max(0, Mth.cos(step)) * 3.0f * walk;
        rightLeg.y -= Math.max(0, -Mth.cos(step)) * 3.0f * walk;
        hips.zRot += Mth.cos(step) * 0.06f * walk;
        hips.y += Math.abs(Mth.sin(step)) * 1.2f * walk;
        torso.yRot += Mth.sin(step) * 0.08f * walk;
        leftArm.xRot -= Mth.sin(step) * 0.3f * walk;
        rightArm.xRot += Mth.sin(step) * 0.2f * walk;

        // удар молотом: долгий замах, резкий удар, медленный подъём
        float t = entity.swingProgress(age - entity.tickCount);
        if (t > 0) {
            float up, down;
            if (t < AshenArchitectEntity.IMPACT - 3) {
                up = Mth.sin(t / (AshenArchitectEntity.IMPACT - 3) * Mth.HALF_PI);
                down = 0;
            } else if (t < AshenArchitectEntity.IMPACT) {
                down = (t - (AshenArchitectEntity.IMPACT - 3)) / 3.0f;
                up = 1 - down;
            } else {
                down = Math.min(1, (AshenArchitectEntity.SWING - t) / 10.0f);
                up = 0;
            }
            rightArm.xRot += -2.6f * up - 0.9f * down;
            rightArm.zRot += 0.25f * up;
            rightForearm.xRot += -0.5f * up + 0.3f * down;
            torso.xRot += -0.2f * up + 0.4f * down;
            torso.yRot += 0.25f * up - 0.2f * down;
            leftArm.xRot += 0.4f * up - 0.3f * down;
        }

        // смерть: колосс оседает
        if (entity.deathTime > 0) {
            float d = Math.min(1, entity.deathTime / 20.0f);
            hips.y += 14 * d;
            torso.xRot += 0.7f * d;
            head.xRot += 0.5f * d;
            leftArm.zRot -= 0.3f * d;
            rightArm.zRot += 0.3f * d;
        }
    }
}
