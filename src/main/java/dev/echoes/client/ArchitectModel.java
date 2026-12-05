// Сгенерировано tools/gen_architect.py из tools/architect_model.java.in — править там
package dev.echoes.client;

import dev.echoes.AshenArchitectEntity;
import dev.echoes.EchoesMod;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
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
    private final ModelPart hipchainL0;
    private final ModelPart hipchainL1;
    private final ModelPart hipchainL2;
    private final ModelPart hipchainL3;
    private final ModelPart skirtR;
    private final ModelPart hipchainR0;
    private final ModelPart hipchainR1;
    private final ModelPart hipchainR2;
    private final ModelPart hipchainR3;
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
    private final ModelPart armChain0;
    private final ModelPart armChain1;
    private final ModelPart armChain2;
    private final ModelPart armChain3;
    private final ModelPart armChain4;
    private final ModelPart armChain5;
    private final ModelPart armChain6;
    private final ModelPart shoulderChain0;
    private final ModelPart shoulderChain1;
    private final ModelPart shoulderChain2;
    private final ModelPart shoulderChain3;
    private final ModelPart shoulderChain4;
    private final ModelPart shoulderChain5;
    private final ModelPart shoulderChainR0;
    private final ModelPart shoulderChainR1;
    private final ModelPart shoulderChainR2;
    private final ModelPart shoulderChainR3;
    private final ModelPart shoulderChainR4;
    private final ModelPart backchainR0;
    private final ModelPart backchainR1;
    private final ModelPart backchainR2;
    private final ModelPart backchainR3;
    private final ModelPart backchainR4;
    private final ModelPart backchainL0;
    private final ModelPart backchainL1;
    private final ModelPart backchainL2;
    private final ModelPart backchainL3;
    private final ModelPart backchainL4;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;

    public ArchitectModel(ModelPart root) {
        this.root = root;
        hips = root.getChild("hips");
        skirtF = hips.getChild("skirt_f");
        skirtB = hips.getChild("skirt_b");
        skirtL = hips.getChild("skirt_l");
        hipchainL0 = hips.getChild("hipchain_l_0");
        hipchainL1 = hipchainL0.getChild("hipchain_l_1");
        hipchainL2 = hipchainL1.getChild("hipchain_l_2");
        hipchainL3 = hipchainL2.getChild("hipchain_l_3");
        skirtR = hips.getChild("skirt_r");
        hipchainR0 = hips.getChild("hipchain_r_0");
        hipchainR1 = hipchainR0.getChild("hipchain_r_1");
        hipchainR2 = hipchainR1.getChild("hipchain_r_2");
        hipchainR3 = hipchainR2.getChild("hipchain_r_3");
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
        armChain0 = leftForearm.getChild("arm_chain_0");
        armChain1 = armChain0.getChild("arm_chain_1");
        armChain2 = armChain1.getChild("arm_chain_2");
        armChain3 = armChain2.getChild("arm_chain_3");
        armChain4 = armChain3.getChild("arm_chain_4");
        armChain5 = armChain4.getChild("arm_chain_5");
        armChain6 = armChain5.getChild("arm_chain_6");
        shoulderChain0 = leftPauldron.getChild("shoulder_chain_0");
        shoulderChain1 = shoulderChain0.getChild("shoulder_chain_1");
        shoulderChain2 = shoulderChain1.getChild("shoulder_chain_2");
        shoulderChain3 = shoulderChain2.getChild("shoulder_chain_3");
        shoulderChain4 = shoulderChain3.getChild("shoulder_chain_4");
        shoulderChain5 = shoulderChain4.getChild("shoulder_chain_5");
        shoulderChainR0 = rightPauldron.getChild("shoulder_chain_r_0");
        shoulderChainR1 = shoulderChainR0.getChild("shoulder_chain_r_1");
        shoulderChainR2 = shoulderChainR1.getChild("shoulder_chain_r_2");
        shoulderChainR3 = shoulderChainR2.getChild("shoulder_chain_r_3");
        shoulderChainR4 = shoulderChainR3.getChild("shoulder_chain_r_4");
        backchainR0 = torso.getChild("backchain_r_0");
        backchainR1 = backchainR0.getChild("backchain_r_1");
        backchainR2 = backchainR1.getChild("backchain_r_2");
        backchainR3 = backchainR2.getChild("backchain_r_3");
        backchainR4 = backchainR3.getChild("backchain_r_4");
        backchainL0 = torso.getChild("backchain_l_0");
        backchainL1 = backchainL0.getChild("backchain_l_1");
        backchainL2 = backchainL1.getChild("backchain_l_2");
        backchainL3 = backchainL2.getChild("backchain_l_3");
        backchainL4 = backchainL3.getChild("backchain_l_4");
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
                .texOffs(0, 226).addBox(-6f, 11f, -1.5f, 12f, 2f, 4f, new CubeDeformation(0.02f))
                .texOffs(434, 203).addBox(-4f, 2f, -1.5f, 2f, 8f, 1f)
                .texOffs(441, 203).addBox(2f, 2f, -1.5f, 2f, 8f, 1f),
                PartPose.offsetAndRotation(0f, 3f, -10f, -0.12f, 0f, 0f));
        PartDefinition skirtB = hips.addOrReplaceChild("skirt_b", CubeListBuilder.create()
                .texOffs(408, 169).addBox(-10f, 0f, -1f, 20f, 12f, 3f)
                .texOffs(33, 226).addBox(-10f, 10f, -1.5f, 20f, 2f, 4f, new CubeDeformation(0.02f))
                .texOffs(109, 216).addBox(-8f, 2f, -1.5f, 2f, 7f, 1f)
                .texOffs(116, 216).addBox(6f, 2f, -1.5f, 2f, 7f, 1f),
                PartPose.offsetAndRotation(0f, 3f, 10f, 0.15f, 0f, 0f));
        PartDefinition skirtL = hips.addOrReplaceChild("skirt_l", CubeListBuilder.create()
                .texOffs(429, 45).addBox(-1.5f, 0f, -7f, 3f, 11f, 14f)
                .texOffs(194, 169).addBox(-2f, 9f, -7f, 4f, 2f, 14f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(15f, 2f, 0f, 0f, 0f, -0.2f));
        PartDefinition hipchainL0 = hips.addOrReplaceChild("hipchain_l_0", CubeListBuilder.create()
                .texOffs(82, 226).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(87, 226).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(179, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(186, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(13f, 0f, -11f, -0.1f, 0f, -0.12f));
        PartDefinition hipchainL1 = hipchainL0.addOrReplaceChild("hipchain_l_1", CubeListBuilder.create()
                .texOffs(92, 226).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(97, 226).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(375, 240).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(382, 240).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition hipchainL2 = hipchainL1.addOrReplaceChild("hipchain_l_2", CubeListBuilder.create()
                .texOffs(102, 226).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(107, 226).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(193, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(200, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition hipchainL3 = hipchainL2.addOrReplaceChild("hipchain_l_3", CubeListBuilder.create()
                .texOffs(112, 226).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(117, 226).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(389, 240).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(396, 240).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition skirtR = hips.addOrReplaceChild("skirt_r", CubeListBuilder.create()
                .texOffs(464, 45).addBox(-1.5f, 0f, -7f, 3f, 11f, 14f)
                .texOffs(231, 169).addBox(-2f, 9f, -7f, 4f, 2f, 14f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(-15f, 2f, 0f, 0f, 0f, 0.2f));
        PartDefinition hipchainR0 = hips.addOrReplaceChild("hipchain_r_0", CubeListBuilder.create()
                .texOffs(122, 226).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(127, 226).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(207, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(214, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(-13f, 0f, -11f, -0.1f, 0f, 0.12f));
        PartDefinition hipchainR1 = hipchainR0.addOrReplaceChild("hipchain_r_1", CubeListBuilder.create()
                .texOffs(132, 226).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(137, 226).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(403, 240).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(410, 240).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition hipchainR2 = hipchainR1.addOrReplaceChild("hipchain_r_2", CubeListBuilder.create()
                .texOffs(142, 226).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(147, 226).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(221, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(228, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition hipchainR3 = hipchainR2.addOrReplaceChild("hipchain_r_3", CubeListBuilder.create()
                .texOffs(152, 226).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(157, 226).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(417, 240).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(424, 240).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition torso = hips.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-17f, -27f, -11f, 34f, 22f, 22f)
                .texOffs(0, 101).addBox(-14f, -5f, -9f, 28f, 5f, 18f)
                .texOffs(0, 45).addBox(-20f, -33f, -9f, 40f, 8f, 21f)
                .texOffs(243, 233).addBox(-18f, -25f, -12f, 36f, 3f, 2f)
                .texOffs(320, 233).addBox(-18f, -8f, -12f, 36f, 3f, 2f, new CubeDeformation(0.02f))
                .texOffs(0, 75).addBox(-18f, -17f, -11.5f, 2f, 2f, 23f)
                .texOffs(51, 75).addBox(16f, -17f, -11.5f, 2f, 2f, 23f)
                .texOffs(455, 169).addBox(-9f, -22f, -12f, 18f, 14f, 1f)
                .texOffs(162, 226).addBox(-12f, -25f, -14f, 24f, 3f, 3f, new CubeDeformation(0.02f))
                .texOffs(217, 226).addBox(-12f, -7f, -14f, 24f, 3f, 3f)
                .texOffs(307, 148).addBox(-12f, -22f, -14f, 3f, 15f, 3f)
                .texOffs(320, 148).addBox(9f, -22f, -14f, 3f, 15f, 3f)
                .texOffs(358, 148).addBox(-6f, -22f, -13.5f, 2f, 15f, 2f, new CubeDeformation(0.02f))
                .texOffs(367, 148).addBox(-1f, -22f, -13.5f, 2f, 15f, 2f, new CubeDeformation(0.02f))
                .texOffs(376, 148).addBox(4f, -22f, -13.5f, 2f, 15f, 2f, new CubeDeformation(0.02f))
                .texOffs(431, 240).addBox(-9f, -15f, -13f, 18f, 2f, 1f)
                .texOffs(470, 240).addBox(-12f, -25f, -15f, 2f, 2f, 1f)
                .texOffs(477, 240).addBox(-12f, -6f, -15f, 2f, 2f, 1f)
                .texOffs(484, 240).addBox(10f, -25f, -15f, 2f, 2f, 1f)
                .texOffs(491, 240).addBox(10f, -6f, -15f, 2f, 2f, 1f)
                .texOffs(389, 187).addBox(-17f, -33f, -12f, 7f, 8f, 4f, new CubeDeformation(0.02f))
                .texOffs(412, 187).addBox(10f, -33f, -12f, 7f, 8f, 4f, new CubeDeformation(0.02f))
                .texOffs(308, 101).addBox(-26f, -24f, -6f, 9f, 10f, 12f)
                .texOffs(359, 45).addBox(-23f, -25f, -7f, 3f, 12f, 14f)
                .texOffs(351, 101).addBox(17f, -24f, -6f, 9f, 10f, 12f)
                .texOffs(394, 45).addBox(20f, -25f, -7f, 3f, 12f, 14f)
                .texOffs(448, 203).addBox(-9f, -32f, -11f, 18f, 6f, 3f, new CubeDeformation(0.02f))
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
                .texOffs(340, 226).addBox(-10.5f, -8f, -13f, 9f, 3f, 3f, new CubeDeformation(0.02f))
                .texOffs(365, 226).addBox(1.5f, -8f, -13f, 9f, 3f, 3f, new CubeDeformation(0.02f))
                .texOffs(29, 216).addBox(-8f, -5f, -13f, 16f, 5f, 4f)
                .texOffs(57, 148).addBox(-1.5f, -23.5f, -12.5f, 3f, 18f, 1f)
                .texOffs(390, 226).addBox(-5f, -5f, -13.5f, 1f, 5f, 1f, new CubeDeformation(0.02f))
                .texOffs(395, 226).addBox(-2f, -5f, -13.5f, 1f, 5f, 1f, new CubeDeformation(0.02f))
                .texOffs(400, 226).addBox(1.5f, -5f, -13.5f, 1f, 5f, 1f, new CubeDeformation(0.02f))
                .texOffs(405, 226).addBox(4f, -5f, -13.5f, 1f, 5f, 1f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, -35f, -12f, -0.1f, 0f, 0f));
        PartDefinition hornL = head.addOrReplaceChild("horn_l", CubeListBuilder.create()
                .texOffs(385, 148).addBox(0f, -4f, -4.5f, 13f, 8f, 9f)
                .texOffs(66, 148).addBox(10.5f, -4.5f, -5f, 3f, 9f, 10f),
                PartPose.offsetAndRotation(9.1f, -15.6f, -3.9f, 0f, 0f, 0f));
        PartDefinition hornL2 = hornL.addOrReplaceChild("horn_l2", CubeListBuilder.create()
                .texOffs(0, 203).addBox(-1.5f, -3f, -3f, 13f, 6f, 6f)
                .texOffs(268, 169).addBox(8f, -4f, -4f, 3f, 8f, 8f),
                PartPose.offsetAndRotation(13f, 0f, 0f, 0f, 0f, -0.8f));
        PartDefinition hornL3 = hornL2.addOrReplaceChild("horn_l3", CubeListBuilder.create()
                .texOffs(284, 203).addBox(-1.5f, -2.5f, -2.5f, 12f, 5f, 5f)
                .texOffs(39, 203).addBox(8f, -3f, -3f, 3f, 6f, 6f)
                .texOffs(123, 216).addBox(10.5f, -2f, -2f, 3f, 4f, 4f),
                PartPose.offsetAndRotation(11.7f, 0f, 0f, 0f, 0f, -0.65f));
        PartDefinition hornR = head.addOrReplaceChild("horn_r", CubeListBuilder.create()
                .texOffs(430, 148).addBox(-13f, -4f, -4.5f, 13f, 8f, 9f)
                .texOffs(93, 148).addBox(-13f, -4.5f, -5f, 3f, 9f, 10f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(-9.1f, -15.6f, -3.9f, 0f, 0f, 0f));
        PartDefinition hornR2 = hornR.addOrReplaceChild("horn_r2", CubeListBuilder.create()
                .texOffs(58, 203).addBox(-11.5f, -3f, -3f, 13f, 6f, 6f)
                .texOffs(291, 169).addBox(-10.5f, -4f, -4f, 3f, 8f, 8f),
                PartPose.offsetAndRotation(-13f, 0f, 0f, 0f, 0f, 0.8f));
        PartDefinition hornR3 = hornR2.addOrReplaceChild("horn_r3", CubeListBuilder.create()
                .texOffs(319, 203).addBox(-10.5f, -2.5f, -2.5f, 12f, 5f, 5f)
                .texOffs(97, 203).addBox(-10.5f, -3f, -3f, 3f, 6f, 6f, new CubeDeformation(0.02f))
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
                .texOffs(314, 169).addBox(-11f, 5f, -15f, 22f, 13f, 3f)
                .texOffs(153, 216).addBox(-8f, 8f, -15.5f, 16f, 7f, 1f)
                .texOffs(235, 245).addBox(-9f, 11f, -16f, 18f, 1f, 1f)
                .texOffs(365, 169).addBox(-8f, 6f, 12f, 16f, 11f, 5f)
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
                .texOffs(369, 216).addBox(-2.5f, 6f, -2.5f, 5f, 2f, 5f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(-5f, 4f, -4f, -0.25f, 0f, 0.4f));
        PartDefinition claw0b = claw0.addOrReplaceChild("claw0b", CubeListBuilder.create()
                .texOffs(70, 216).addBox(-1.5f, 0f, -1.5f, 3f, 6f, 3f)
                .texOffs(421, 233).addBox(-1f, 6f, -1f, 2f, 3f, 2f),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0.5f, 0f, -0.64f));
        PartDefinition claw1 = clawBase.addOrReplaceChild("claw1", CubeListBuilder.create()
                .texOffs(133, 203).addBox(-2f, 0f, -2f, 4f, 8f, 4f)
                .texOffs(390, 216).addBox(-2.5f, 6f, -2.5f, 5f, 2f, 5f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(5f, 4f, -4f, -0.25f, 0f, -0.4f));
        PartDefinition claw1b = claw1.addOrReplaceChild("claw1b", CubeListBuilder.create()
                .texOffs(83, 216).addBox(-1.5f, 0f, -1.5f, 3f, 6f, 3f)
                .texOffs(430, 233).addBox(-1f, 6f, -1f, 2f, 3f, 2f),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0.5f, 0f, 0.64f));
        PartDefinition claw2 = clawBase.addOrReplaceChild("claw2", CubeListBuilder.create()
                .texOffs(150, 203).addBox(-2f, 0f, -2f, 4f, 8f, 4f)
                .texOffs(411, 216).addBox(-2.5f, 6f, -2.5f, 5f, 2f, 5f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, 4f, 5f, 0.45f, 0f, 0f));
        PartDefinition claw2b = claw2.addOrReplaceChild("claw2b", CubeListBuilder.create()
                .texOffs(96, 216).addBox(-1.5f, 0f, -1.5f, 3f, 6f, 3f)
                .texOffs(439, 233).addBox(-1f, 6f, -1f, 2f, 3f, 2f),
                PartPose.offsetAndRotation(0f, 8f, 0f, -0.7f, 0f, 0f));
        PartDefinition armChain0 = leftForearm.addOrReplaceChild("arm_chain_0", CubeListBuilder.create()
                .texOffs(443, 226).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(448, 226).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(274, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(281, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(7f, 0f, 0f, 0.25f, 0f, -0.08f));
        PartDefinition armChain1 = armChain0.addOrReplaceChild("arm_chain_1", CubeListBuilder.create()
                .texOffs(453, 226).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(458, 226).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(11, 245).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(18, 245).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition armChain2 = armChain1.addOrReplaceChild("arm_chain_2", CubeListBuilder.create()
                .texOffs(463, 226).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(468, 226).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(288, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(295, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition armChain3 = armChain2.addOrReplaceChild("arm_chain_3", CubeListBuilder.create()
                .texOffs(473, 226).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(478, 226).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(25, 245).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(32, 245).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition armChain4 = armChain3.addOrReplaceChild("arm_chain_4", CubeListBuilder.create()
                .texOffs(483, 226).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(488, 226).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(302, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(309, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition armChain5 = armChain4.addOrReplaceChild("arm_chain_5", CubeListBuilder.create()
                .texOffs(493, 226).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(498, 226).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(39, 245).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(46, 245).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition armChain6 = armChain5.addOrReplaceChild("arm_chain_6", CubeListBuilder.create()
                .texOffs(503, 226).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(508, 226).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(316, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(323, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChain0 = leftPauldron.addOrReplaceChild("shoulder_chain_0", CubeListBuilder.create()
                .texOffs(0, 233).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(5, 233).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(330, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(337, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(6f, 4f, -11f, 0.1f, 0f, 0.05f));
        PartDefinition shoulderChain1 = shoulderChain0.addOrReplaceChild("shoulder_chain_1", CubeListBuilder.create()
                .texOffs(10, 233).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(15, 233).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(53, 245).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(60, 245).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChain2 = shoulderChain1.addOrReplaceChild("shoulder_chain_2", CubeListBuilder.create()
                .texOffs(20, 233).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(25, 233).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(344, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(351, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChain3 = shoulderChain2.addOrReplaceChild("shoulder_chain_3", CubeListBuilder.create()
                .texOffs(30, 233).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(35, 233).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(67, 245).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(74, 245).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChain4 = shoulderChain3.addOrReplaceChild("shoulder_chain_4", CubeListBuilder.create()
                .texOffs(40, 233).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(45, 233).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(358, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(365, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChain5 = shoulderChain4.addOrReplaceChild("shoulder_chain_5", CubeListBuilder.create()
                .texOffs(50, 233).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(55, 233).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(81, 245).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(88, 245).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChainR0 = rightPauldron.addOrReplaceChild("shoulder_chain_r_0", CubeListBuilder.create()
                .texOffs(60, 233).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(65, 233).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(372, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(379, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(-6f, 4f, 10f, 0.2f, 0f, 0.1f));
        PartDefinition shoulderChainR1 = shoulderChainR0.addOrReplaceChild("shoulder_chain_r_1", CubeListBuilder.create()
                .texOffs(70, 233).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(75, 233).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(95, 245).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(102, 245).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChainR2 = shoulderChainR1.addOrReplaceChild("shoulder_chain_r_2", CubeListBuilder.create()
                .texOffs(80, 233).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(85, 233).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(386, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(393, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChainR3 = shoulderChainR2.addOrReplaceChild("shoulder_chain_r_3", CubeListBuilder.create()
                .texOffs(90, 233).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(95, 233).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(109, 245).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(116, 245).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChainR4 = shoulderChainR3.addOrReplaceChild("shoulder_chain_r_4", CubeListBuilder.create()
                .texOffs(100, 233).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(105, 233).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(400, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(407, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition backchainR0 = torso.addOrReplaceChild("backchain_r_0", CubeListBuilder.create()
                .texOffs(110, 233).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(115, 233).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(414, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(421, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(-9f, -8f, 12f, 0.25f, 0f, 0f));
        PartDefinition backchainR1 = backchainR0.addOrReplaceChild("backchain_r_1", CubeListBuilder.create()
                .texOffs(120, 233).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(125, 233).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(123, 245).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(130, 245).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition backchainR2 = backchainR1.addOrReplaceChild("backchain_r_2", CubeListBuilder.create()
                .texOffs(130, 233).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(135, 233).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(428, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(435, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition backchainR3 = backchainR2.addOrReplaceChild("backchain_r_3", CubeListBuilder.create()
                .texOffs(140, 233).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(145, 233).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(137, 245).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(144, 245).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition backchainR4 = backchainR3.addOrReplaceChild("backchain_r_4", CubeListBuilder.create()
                .texOffs(150, 233).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(155, 233).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(442, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(449, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition backchainL0 = torso.addOrReplaceChild("backchain_l_0", CubeListBuilder.create()
                .texOffs(160, 233).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(165, 233).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(456, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(463, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(7f, -8f, 12f, 0.25f, 0f, 0f));
        PartDefinition backchainL1 = backchainL0.addOrReplaceChild("backchain_l_1", CubeListBuilder.create()
                .texOffs(170, 233).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(175, 233).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(151, 245).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(158, 245).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition backchainL2 = backchainL1.addOrReplaceChild("backchain_l_2", CubeListBuilder.create()
                .texOffs(180, 233).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(185, 233).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(470, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(477, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition backchainL3 = backchainL2.addOrReplaceChild("backchain_l_3", CubeListBuilder.create()
                .texOffs(190, 233).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(195, 233).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(165, 245).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(172, 245).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition backchainL4 = backchainL3.addOrReplaceChild("backchain_l_4", CubeListBuilder.create()
                .texOffs(200, 233).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(205, 233).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(484, 245).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(491, 245).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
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
                .texOffs(225, 203).addBox(8f, 24f, -3f, 4f, 6f, 5f, new CubeDeformation(0.02f))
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
                .texOffs(244, 203).addBox(-12f, 24f, -3f, 4f, 6f, 5f, new CubeDeformation(0.02f))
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
        final float hit = AshenArchitectEntity.IMPACT;
        final float end = AshenArchitectEntity.SWING;
        float t = entity.swingProgress(age - entity.tickCount);
        // насколько босс занят ударом: плавно гасит ходьбу и «дыхание»
        float busy = t > 0 ? keys(t, 0, 0, 6, 1, end - 10, 1, end, 0) : 0;
        // дрожь после удара
        float since = t - hit;
        float shake = t > 0 && since > 0 ? (float) Math.exp(-since / 4.0f) * Mth.sin(since * 1.2f) * (1 - since / (end - hit)) : 0;

        // ---------- стойка ----------
        float breath = Mth.sin(age * 0.06f);
        torso.xRot += breath * 0.025f * (1 - busy);
        torso.y += breath * 0.8f * (1 - busy);
        leftPauldron.zRot += -breath * 0.035f - shake * 0.1f;
        rightPauldron.zRot += breath * 0.035f + shake * 0.1f;
        leftArm.zRot -= (0.5f + 0.5f * breath) * 0.05f;
        rightArm.zRot += (0.5f + 0.5f * breath) * 0.05f;
        leftForearm.xRot += Mth.sin(age * 0.045f) * 0.08f * (1 - busy);
        rightForearm.xRot += Mth.sin(age * 0.045f + 2) * 0.05f * (1 - busy);
        // клешня время от времени щёлкает
        float pinch = (float) Math.pow(Math.max(0, Mth.sin(age * 0.07f)), 10);
        claw0.zRot -= pinch * 0.45f;
        claw1.zRot += pinch * 0.45f;
        claw2.xRot -= pinch * 0.45f;
        head.yRot += headYaw * Mth.DEG_TO_RAD * 0.7f;
        head.xRot += headPitch * Mth.DEG_TO_RAD * 0.4f;

        // ---------- тяжёлый шаг: всё на синусах, без рывков ----------
        float walk = smooth(Math.min(limbAmount * 1.4f, 1.0f)) * (1 - busy);
        float step = limbSwing * 0.32f;
        float sin = Mth.sin(step);
        float cos = Mth.cos(step);
        leftLeg.xRot += sin * 0.42f * walk;
        rightLeg.xRot -= sin * 0.42f * walk;
        leftLeg.y -= cos > 0 ? cos * cos * 3.5f * walk : 0;
        rightLeg.y -= cos < 0 ? cos * cos * 3.5f * walk : 0;
        hips.y += (1 + Mth.cos(step * 2)) * 0.8f * walk;
        hips.zRot += cos * 0.05f * walk;
        torso.zRot -= cos * 0.025f * walk;
        torso.yRot += sin * 0.09f * walk;
        torso.xRot += 0.08f * walk;
        head.yRot -= sin * 0.07f * walk;
        leftArm.xRot -= sin * 0.28f * walk;
        rightArm.xRot += sin * 0.18f * walk;
        skirtF.xRot -= (0.1f - Mth.cos(step * 2) * 0.08f) * walk + shake * 0.2f;
        skirtB.xRot += (0.1f - Mth.cos(step * 2) * 0.08f) * walk + shake * 0.2f;
        skirtL.zRot -= sin * sin * 0.1f * walk + Math.abs(shake) * 0.2f;
        skirtR.zRot += sin * sin * 0.1f * walk + Math.abs(shake) * 0.2f;

        // ---------- удар молотом: присел, долгий замах, обрушил, задержал, поднялся ----------
        if (t > 0) {
            float top = hit - 4;
            rightArm.xRot += keys(t, 0, 0, 7, -1.1f, top, -2.6f, hit - 3, -2.8f, hit, -0.85f, hit + 7, -0.8f, end, 0);
            rightArm.zRot += keys(t, 0, 0, top, 0.35f, hit, 0.05f, end, 0);
            rightForearm.xRot += keys(t, 0, 0, top, -0.65f, hit, 0.3f, hit + 7, 0.25f, end, 0);
            hammer.xRot += keys(t, 0, 0, top, -0.35f, hit, 0.2f, end, 0);
            torso.xRot += keys(t, 0, 0, 7, 0.1f, top, -0.25f, hit - 3, -0.28f, hit, 0.45f, hit + 7, 0.4f, end, 0);
            torso.yRot += keys(t, 0, 0, top, 0.38f, hit, -0.24f, hit + 7, -0.2f, end, 0);
            hips.y += keys(t, 0, 0, 7, 2.5f, top, -1.0f, hit, 4.5f, hit + 7, 3.8f, end, 0) + shake * 1.5f;
            hips.yRot += keys(t, 0, 0, top, 0.14f, hit, -0.1f, end, 0);
            leftArm.xRot += keys(t, 0, 0, top, 0.55f, hit, -0.5f, hit + 7, -0.4f, end, 0);
            leftArm.zRot += keys(t, 0, 0, top, -0.4f, hit, -0.2f, end, 0);
            head.xRot += keys(t, 0, 0, top, -0.18f, hit, 0.28f, end, 0);
            for (ModelPart stack : new ModelPart[]{stackL, stackM, stackR}) stack.y += shake * 2.0f;
        }

        // ---------- цепи: волна бежит по звеньям, на шаге и ударе раскачиваются сильнее ----------
        float armPitch = leftArm.xRot - leftArm.getInitialPose().xRot + leftForearm.xRot - leftForearm.getInitialPose().xRot;
        float armRoll = leftArm.zRot - leftArm.getInitialPose().zRot;
        float torsoPitch = torso.xRot - torso.getInitialPose().xRot;
        armChain0.xRot -= (armPitch + torsoPitch) * 0.9f;
        armChain0.zRot -= armRoll * 0.9f;
        shoulderChain0.xRot -= torsoPitch * 0.9f;
        shoulderChainR0.xRot -= torsoPitch * 0.9f;
        backchainL0.xRot -= Math.min(0, torsoPitch) * 0.9f - Math.max(0, torsoPitch) * 0.1f;
        backchainR0.xRot -= Math.min(0, torsoPitch) * 0.9f - Math.max(0, torsoPitch) * 0.1f;
        swing(age, step, walk, since, t, 0.0f, 1, armChain0, armChain1, armChain2, armChain3, armChain4, armChain5, armChain6);
        swing(age, step, walk, since, t, 1.7f, 1, shoulderChain0, shoulderChain1, shoulderChain2, shoulderChain3, shoulderChain4, shoulderChain5);
        swing(age, step, walk, since, t, 3.1f, -1, shoulderChainR0, shoulderChainR1, shoulderChainR2, shoulderChainR3, shoulderChainR4);
        swing(age, step, walk, since, t, 4.2f, -1, hipchainL0, hipchainL1, hipchainL2, hipchainL3);
        swing(age, step, walk, since, t, 5.4f, -1, hipchainR0, hipchainR1, hipchainR2, hipchainR3);
        swing(age, step, walk, since, t, 2.4f, 1, backchainL0, backchainL1, backchainL2, backchainL3, backchainL4);
        swing(age, step, walk, since, t, 0.9f, 1, backchainR0, backchainR1, backchainR2, backchainR3, backchainR4);

        // ---------- смерть: колосс оседает ----------
        if (entity.deathTime > 0) {
            float d = smooth(Math.min(1, entity.deathTime / 20.0f));
            hips.y += 14 * d;
            torso.xRot += 0.7f * d;
            head.xRot += 0.5f * d;
            leftArm.zRot -= 0.3f * d;
            rightArm.zRot += 0.3f * d;
        }
    }

    private static void swing(float age, float step, float walk, float since, float t, float seed, int side,
                              ModelPart... links) {
        for (int i = 0; i < links.length; i++) {
            float x = Mth.sin(age * 0.11f - i * 0.6f + seed) * 0.07f + Mth.sin(step * 2 - i * 0.75f + seed) * 0.13f * walk;
            float z = Mth.cos(age * 0.085f - i * 0.55f + seed) * 0.055f + Mth.cos(step - i * 0.6f + seed) * 0.07f * walk;
            // волна от удара доходит до нижних звеньев с задержкой
            float late = since - i * 0.8f;
            if (t > 0 && late > 0) {
                float wave = (float) Math.exp(-late / 7.0f) * Mth.sin(late * 0.75f)
                        * Math.min(1, (AshenArchitectEntity.SWING - t) / 8.0f);
                x += wave * 0.32f * side;
                z += wave * 0.14f;
            }
            links[i].xRot += x;
            links[i].zRot += z;
        }
    }

    private static float smooth(float u) {
        return u * u * (3 - 2 * u);
    }

    /** ключевые кадры парами (тик, значение); отрезок, кончающийся ударом, разгоняется */
    private static float keys(float t, float... k) {
        if (t <= k[0]) return k[1];
        for (int i = 2; i < k.length; i += 2) {
            if (t <= k[i]) {
                float u = (t - k[i - 2]) / (k[i] - k[i - 2]);
                u = k[i] == AshenArchitectEntity.IMPACT ? u * u * u : smooth(u);
                return k[i - 1] + (k[i + 1] - k[i - 1]) * u;
            }
        }
        return k[k.length - 1];
    }
}
