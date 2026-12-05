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
                .texOffs(0, 101).addBox(-15f, -6f, -10f, 30f, 3f, 20f)
                .texOffs(300, 203).addBox(-4f, -5f, -11f, 8f, 8f, 2f)
                .texOffs(271, 234).addBox(-1f, -3f, -11.5f, 2f, 4f, 1f)
                .texOffs(344, 101).addBox(-9f, -13f, -7f, 18f, 8f, 14f)
                .texOffs(309, 148).addBox(-10f, -11f, -8f, 20f, 2f, 16f),
                PartPose.offsetAndRotation(0f, -6f, 0f, 0f, 0f, 0f));
        PartDefinition skirtF = hips.addOrReplaceChild("skirt_f", CubeListBuilder.create()
                .texOffs(208, 169).addBox(-6f, 0f, -1f, 12f, 13f, 3f)
                .texOffs(34, 226).addBox(-6f, 11f, -1.5f, 12f, 2f, 4f, new CubeDeformation(0.02f))
                .texOffs(471, 203).addBox(-4f, 2f, -1.5f, 2f, 8f, 1f)
                .texOffs(478, 203).addBox(2f, 2f, -1.5f, 2f, 8f, 1f),
                PartPose.offsetAndRotation(0f, 3f, -10f, -0.12f, 0f, 0f));
        PartDefinition skirtB = hips.addOrReplaceChild("skirt_b", CubeListBuilder.create()
                .texOffs(453, 169).addBox(-10f, 0f, -1f, 20f, 12f, 3f)
                .texOffs(67, 226).addBox(-10f, 10f, -1.5f, 20f, 2f, 4f, new CubeDeformation(0.02f))
                .texOffs(152, 216).addBox(-8f, 2f, -1.5f, 2f, 7f, 1f)
                .texOffs(159, 216).addBox(6f, 2f, -1.5f, 2f, 7f, 1f),
                PartPose.offsetAndRotation(0f, 3f, 10f, 0.15f, 0f, 0f));
        PartDefinition skirtL = hips.addOrReplaceChild("skirt_l", CubeListBuilder.create()
                .texOffs(0, 75).addBox(-1.5f, 0f, -7f, 3f, 11f, 14f)
                .texOffs(239, 169).addBox(-2f, 9f, -7f, 4f, 2f, 14f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(15f, 2f, 0f, 0f, 0f, -0.2f));
        PartDefinition hipchainL0 = hips.addOrReplaceChild("hipchain_l_0", CubeListBuilder.create()
                .texOffs(116, 226).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(121, 226).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(257, 247).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(264, 247).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(13f, 0f, -11f, -0.1f, 0f, -0.12f));
        PartDefinition hipchainL1 = hipchainL0.addOrReplaceChild("hipchain_l_1", CubeListBuilder.create()
                .texOffs(126, 226).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(131, 226).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(438, 241).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(445, 241).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition hipchainL2 = hipchainL1.addOrReplaceChild("hipchain_l_2", CubeListBuilder.create()
                .texOffs(136, 226).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(141, 226).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(271, 247).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(278, 247).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition hipchainL3 = hipchainL2.addOrReplaceChild("hipchain_l_3", CubeListBuilder.create()
                .texOffs(146, 226).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(151, 226).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(452, 241).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(459, 241).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition skirtR = hips.addOrReplaceChild("skirt_r", CubeListBuilder.create()
                .texOffs(35, 75).addBox(-1.5f, 0f, -7f, 3f, 11f, 14f)
                .texOffs(276, 169).addBox(-2f, 9f, -7f, 4f, 2f, 14f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(-15f, 2f, 0f, 0f, 0f, 0.2f));
        PartDefinition hipchainR0 = hips.addOrReplaceChild("hipchain_r_0", CubeListBuilder.create()
                .texOffs(156, 226).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(161, 226).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(285, 247).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(292, 247).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(-13f, 0f, -11f, -0.1f, 0f, 0.12f));
        PartDefinition hipchainR1 = hipchainR0.addOrReplaceChild("hipchain_r_1", CubeListBuilder.create()
                .texOffs(166, 226).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(171, 226).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(466, 241).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(473, 241).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition hipchainR2 = hipchainR1.addOrReplaceChild("hipchain_r_2", CubeListBuilder.create()
                .texOffs(176, 226).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(181, 226).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(299, 247).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(306, 247).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition hipchainR3 = hipchainR2.addOrReplaceChild("hipchain_r_3", CubeListBuilder.create()
                .texOffs(186, 226).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(191, 226).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(480, 241).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(487, 241).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition torso = hips.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-17f, -27f, -11f, 34f, 22f, 22f)
                .texOffs(101, 101).addBox(-14f, -5f, -9f, 28f, 5f, 18f)
                .texOffs(0, 45).addBox(-20f, -33f, -9f, 40f, 8f, 21f)
                .texOffs(278, 234).addBox(-18f, -25f, -12f, 36f, 3f, 2f)
                .texOffs(355, 234).addBox(-18f, -8f, -12f, 36f, 3f, 2f, new CubeDeformation(0.02f))
                .texOffs(70, 75).addBox(-18f, -17f, -11.5f, 2f, 2f, 23f)
                .texOffs(121, 75).addBox(16f, -17f, -11.5f, 2f, 2f, 23f)
                .texOffs(0, 187).addBox(-9f, -22f, -12f, 18f, 14f, 1f)
                .texOffs(196, 226).addBox(-12f, -25f, -14f, 24f, 3f, 3f, new CubeDeformation(0.02f))
                .texOffs(251, 226).addBox(-12f, -7f, -14f, 24f, 3f, 3f)
                .texOffs(382, 148).addBox(-12f, -22f, -14f, 3f, 15f, 3f)
                .texOffs(395, 148).addBox(9f, -22f, -14f, 3f, 15f, 3f)
                .texOffs(433, 148).addBox(-6f, -22f, -13.5f, 2f, 15f, 2f, new CubeDeformation(0.02f))
                .texOffs(442, 148).addBox(-1f, -22f, -13.5f, 2f, 15f, 2f, new CubeDeformation(0.02f))
                .texOffs(451, 148).addBox(4f, -22f, -13.5f, 2f, 15f, 2f, new CubeDeformation(0.02f))
                .texOffs(0, 247).addBox(-9f, -15f, -13f, 18f, 2f, 1f)
                .texOffs(39, 247).addBox(-12f, -25f, -15f, 2f, 2f, 1f)
                .texOffs(46, 247).addBox(-12f, -6f, -15f, 2f, 2f, 1f)
                .texOffs(53, 247).addBox(10f, -25f, -15f, 2f, 2f, 1f)
                .texOffs(60, 247).addBox(10f, -6f, -15f, 2f, 2f, 1f)
                .texOffs(428, 187).addBox(-17f, -33f, -12f, 7f, 8f, 4f, new CubeDeformation(0.02f))
                .texOffs(451, 187).addBox(10f, -33f, -12f, 7f, 8f, 4f, new CubeDeformation(0.02f))
                .texOffs(409, 101).addBox(-26f, -24f, -6f, 9f, 10f, 12f)
                .texOffs(422, 45).addBox(-23f, -25f, -7f, 3f, 12f, 14f)
                .texOffs(452, 101).addBox(17f, -24f, -6f, 9f, 10f, 12f)
                .texOffs(457, 45).addBox(20f, -25f, -7f, 3f, 12f, 14f)
                .texOffs(0, 216).addBox(-9f, -32f, -11f, 18f, 6f, 3f, new CubeDeformation(0.02f))
                .texOffs(432, 234).addBox(-1f, -31f, -11.5f, 2f, 4f, 1f)
                .texOffs(216, 45).addBox(-8f, -40f, -13f, 16f, 13f, 15f, new CubeDeformation(0.02f))
                .texOffs(22, 241).addBox(-9f, -36f, -14f, 18f, 2f, 2f),
                PartPose.offsetAndRotation(0f, -12f, 0f, 0.12f, 0f, 0f));
        PartDefinition stackL = torso.addOrReplaceChild("stack_l", CubeListBuilder.create()
                .texOffs(279, 45).addBox(-3.5f, -16f, -3.5f, 7f, 20f, 7f)
                .texOffs(474, 187).addBox(-4.5f, -7.2f, -4.5f, 9f, 3f, 9f)
                .texOffs(63, 241).addBox(-4.5f, -19f, -4.5f, 9f, 2f, 2f)
                .texOffs(86, 241).addBox(-4.5f, -19f, 2.5f, 9f, 2f, 2f)
                .texOffs(245, 216).addBox(-4.5f, -19f, -2.5f, 2f, 2f, 5f)
                .texOffs(260, 216).addBox(2.5f, -19f, -2.5f, 2f, 2f, 5f)
                .texOffs(306, 226).addBox(-2.5f, -17f, -2.5f, 5f, 1f, 5f),
                PartPose.offsetAndRotation(13f, -29f, 11f, -0.55f, 0f, 0.28f));
        PartDefinition stackR = torso.addOrReplaceChild("stack_r", CubeListBuilder.create()
                .texOffs(0, 125).addBox(-3.5f, -11f, -3.5f, 7f, 15f, 7f)
                .texOffs(0, 203).addBox(-4.5f, -4.95f, -4.5f, 9f, 3f, 9f)
                .texOffs(109, 241).addBox(-4.5f, -14f, -4.5f, 9f, 2f, 2f)
                .texOffs(132, 241).addBox(-4.5f, -14f, 2.5f, 9f, 2f, 2f)
                .texOffs(275, 216).addBox(-4.5f, -14f, -2.5f, 2f, 2f, 5f)
                .texOffs(290, 216).addBox(2.5f, -14f, -2.5f, 2f, 2f, 5f)
                .texOffs(327, 226).addBox(-2.5f, -12f, -2.5f, 5f, 1f, 5f),
                PartPose.offsetAndRotation(-13f, -29f, 11f, -0.55f, 0f, -0.28f));
        PartDefinition stackM = torso.addOrReplaceChild("stack_m", CubeListBuilder.create()
                .texOffs(408, 148).addBox(-3f, -8f, -3f, 6f, 12f, 6f)
                .texOffs(204, 203).addBox(-4f, -3.6f, -4f, 8f, 3f, 8f)
                .texOffs(155, 241).addBox(-4f, -11f, -4f, 8f, 2f, 2f)
                .texOffs(176, 241).addBox(-4f, -11f, 2f, 8f, 2f, 2f)
                .texOffs(348, 226).addBox(-4f, -11f, -2f, 2f, 2f, 4f)
                .texOffs(361, 226).addBox(2f, -11f, -2f, 2f, 2f, 4f)
                .texOffs(439, 234).addBox(-2f, -9f, -2f, 4f, 1f, 4f),
                PartPose.offsetAndRotation(0f, -29f, 11f, -0.8f, 0f, 0f));
        PartDefinition head = torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 148).addBox(-10.5f, -2.5f, -10.5f, 21f, 4f, 16f)
                .texOffs(308, 45).addBox(-9f, -15.5f, -10.5f, 18f, 13f, 14f)
                .texOffs(212, 125).addBox(-10.5f, -19.5f, -11.5f, 21f, 5f, 16f)
                .texOffs(39, 187).addBox(-8f, -22f, -9f, 16f, 3f, 12f)
                .texOffs(43, 216).addBox(-4f, -24.5f, -6.5f, 8f, 3f, 6f)
                .texOffs(305, 216).addBox(-10.5f, -14.5f, -13f, 21f, 4f, 3f)
                .texOffs(197, 241).addBox(-8f, -10.5f, -11f, 16f, 3f, 1f)
                .texOffs(374, 226).addBox(-10.5f, -8f, -13f, 9f, 3f, 3f, new CubeDeformation(0.02f))
                .texOffs(399, 226).addBox(1.5f, -8f, -13f, 9f, 3f, 3f, new CubeDeformation(0.02f))
                .texOffs(72, 216).addBox(-8f, -5f, -13f, 16f, 5f, 4f)
                .texOffs(132, 148).addBox(-1.5f, -23.5f, -12.5f, 3f, 18f, 1f)
                .texOffs(424, 226).addBox(-5f, -5f, -13.5f, 1f, 5f, 1f, new CubeDeformation(0.02f))
                .texOffs(429, 226).addBox(-2f, -5f, -13.5f, 1f, 5f, 1f, new CubeDeformation(0.02f))
                .texOffs(434, 226).addBox(1.5f, -5f, -13.5f, 1f, 5f, 1f, new CubeDeformation(0.02f))
                .texOffs(439, 226).addBox(4f, -5f, -13.5f, 1f, 5f, 1f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, -35f, -12f, -0.1f, 0f, 0f));
        PartDefinition hornL = head.addOrReplaceChild("horn_l", CubeListBuilder.create()
                .texOffs(460, 148).addBox(0f, -4f, -4.5f, 13f, 8f, 9f)
                .texOffs(141, 148).addBox(10.5f, -4.5f, -5f, 3f, 9f, 10f),
                PartPose.offsetAndRotation(9.1f, -15.6f, -3.9f, 0f, 0f, 0f));
        PartDefinition hornL2 = hornL.addOrReplaceChild("horn_l2", CubeListBuilder.create()
                .texOffs(37, 203).addBox(-1.5f, -3f, -3f, 13f, 6f, 6f)
                .texOffs(313, 169).addBox(8f, -4f, -4f, 3f, 8f, 8f),
                PartPose.offsetAndRotation(13f, 0f, 0f, 0f, 0f, -0.8f));
        PartDefinition hornL3 = hornL2.addOrReplaceChild("horn_l3", CubeListBuilder.create()
                .texOffs(321, 203).addBox(-1.5f, -2.5f, -2.5f, 12f, 5f, 5f)
                .texOffs(76, 203).addBox(8f, -3f, -3f, 3f, 6f, 6f)
                .texOffs(166, 216).addBox(10.5f, -2f, -2f, 3f, 4f, 4f),
                PartPose.offsetAndRotation(11.7f, 0f, 0f, 0f, 0f, -0.65f));
        PartDefinition hornR = head.addOrReplaceChild("horn_r", CubeListBuilder.create()
                .texOffs(0, 169).addBox(-13f, -4f, -4.5f, 13f, 8f, 9f)
                .texOffs(168, 148).addBox(-13f, -4.5f, -5f, 3f, 9f, 10f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(-9.1f, -15.6f, -3.9f, 0f, 0f, 0f));
        PartDefinition hornR2 = hornR.addOrReplaceChild("horn_r2", CubeListBuilder.create()
                .texOffs(95, 203).addBox(-11.5f, -3f, -3f, 13f, 6f, 6f)
                .texOffs(336, 169).addBox(-10.5f, -4f, -4f, 3f, 8f, 8f),
                PartPose.offsetAndRotation(-13f, 0f, 0f, 0f, 0f, 0.8f));
        PartDefinition hornR3 = hornR2.addOrReplaceChild("horn_r3", CubeListBuilder.create()
                .texOffs(356, 203).addBox(-10.5f, -2.5f, -2.5f, 12f, 5f, 5f)
                .texOffs(134, 203).addBox(-10.5f, -3f, -3f, 3f, 6f, 6f, new CubeDeformation(0.02f))
                .texOffs(181, 216).addBox(-13f, -2f, -2f, 3f, 4f, 4f),
                PartPose.offsetAndRotation(-11.7f, 0f, 0f, 0f, 0f, 0.65f));
        PartDefinition leftPauldron = torso.addOrReplaceChild("left_pauldron", CubeListBuilder.create()
                .texOffs(336, 0).addBox(-8f, -8f, -10f, 16f, 13f, 20f)
                .texOffs(195, 148).addBox(-6f, -11f, -8f, 12f, 3f, 16f)
                .texOffs(172, 75).addBox(-9f, 3f, -11f, 18f, 3f, 22f)
                .texOffs(232, 241).addBox(-9f, -5f, -11f, 18f, 2f, 2f)
                .texOffs(273, 241).addBox(-9f, -5f, 9f, 18f, 2f, 2f)
                .texOffs(391, 203).addBox(-1f, -17f, -5f, 4f, 6f, 4f)
                .texOffs(444, 226).addBox(-0.5f, -20f, -4.5f, 3f, 3f, 3f)
                .texOffs(354, 216).addBox(-4f, -15f, 3f, 3f, 4f, 3f)
                .texOffs(67, 247).addBox(-2f, -1f, -10.5f, 4f, 2f, 1f),
                PartPose.offsetAndRotation(29f, -22f, 0f, 0f, 0f, 0.2f));
        PartDefinition rightPauldron = torso.addOrReplaceChild("right_pauldron", CubeListBuilder.create()
                .texOffs(409, 0).addBox(-8f, -8f, -10f, 16f, 13f, 20f)
                .texOffs(252, 148).addBox(-6f, -11f, -8f, 12f, 3f, 16f)
                .texOffs(253, 75).addBox(-9f, 3f, -11f, 18f, 3f, 22f)
                .texOffs(314, 241).addBox(-9f, -5f, -11f, 18f, 2f, 2f)
                .texOffs(355, 241).addBox(-9f, -5f, 9f, 18f, 2f, 2f)
                .texOffs(408, 203).addBox(-1f, -17f, -5f, 4f, 6f, 4f)
                .texOffs(457, 226).addBox(-0.5f, -20f, -4.5f, 3f, 3f, 3f)
                .texOffs(367, 216).addBox(-4f, -15f, 3f, 3f, 4f, 3f)
                .texOffs(78, 247).addBox(-2f, -1f, -10.5f, 4f, 2f, 1f),
                PartPose.offsetAndRotation(-29f, -22f, 0f, 0f, 0f, -0.2f));
        PartDefinition rightArm = rightPauldron.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(375, 75).addBox(-5f, 0f, -5f, 10f, 14f, 10f)
                .texOffs(96, 187).addBox(-6f, 5f, -6f, 12f, 3f, 12f),
                PartPose.offsetAndRotation(-2f, 5f, 0f, -0.15f, 0f, 0.2f));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                .texOffs(373, 45).addBox(-6f, -2f, -6f, 12f, 15f, 12f)
                .texOffs(45, 169).addBox(-7f, 9f, -7f, 14f, 3f, 14f)
                .texOffs(380, 216).addBox(-1f, 2f, -6.5f, 2f, 6f, 1f)
                .texOffs(425, 203).addBox(-3f, -3f, 4f, 6f, 5f, 5f),
                PartPose.offsetAndRotation(0f, 14f, 0f, -0.45f, 0f, -0.05f));
        PartDefinition hammer = rightForearm.addOrReplaceChild("hammer", CubeListBuilder.create()
                .texOffs(292, 187).addBox(-4f, -1f, -4f, 8f, 6f, 8f)
                .texOffs(113, 0).addBox(-10f, 4f, -12f, 20f, 15f, 24f)
                .texOffs(287, 125).addBox(-11f, 3f, -9f, 22f, 17f, 4f)
                .texOffs(340, 125).addBox(-11f, 3f, 5f, 22f, 17f, 4f)
                .texOffs(359, 169).addBox(-11f, 5f, -15f, 22f, 13f, 3f)
                .texOffs(196, 216).addBox(-8f, 8f, -15.5f, 16f, 7f, 1f)
                .texOffs(313, 247).addBox(-9f, 11f, -16f, 18f, 1f, 1f)
                .texOffs(410, 169).addBox(-8f, 6f, 12f, 16f, 11f, 5f)
                .texOffs(237, 203).addBox(-4f, 8f, 17f, 8f, 7f, 4f)
                .texOffs(102, 169).addBox(-6f, 18.5f, -8f, 12f, 1f, 16f),
                PartPose.offsetAndRotation(0f, 13f, 0f, 0.6f, 0f, -0f));
        PartDefinition leftArm = leftPauldron.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(29, 125).addBox(-4f, 0f, -4f, 8f, 14f, 8f)
                .texOffs(387, 187).addBox(-5f, 6f, -5f, 10f, 3f, 10f),
                PartPose.offsetAndRotation(2f, 5f, 0f, -0.15f, 0f, -0.2f));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                .texOffs(334, 75).addBox(-5f, -2f, -5f, 10f, 15f, 10f)
                .texOffs(145, 187).addBox(-6f, 8f, -6f, 12f, 3f, 12f)
                .texOffs(448, 203).addBox(-3f, -3f, 3f, 6f, 5f, 5f)
                .texOffs(75, 148).addBox(-7f, 10f, -7f, 14f, 6f, 14f)
                .texOffs(470, 226).addBox(-1f, 2f, -5.5f, 2f, 5f, 1f),
                PartPose.offsetAndRotation(0f, 14f, 0f, -0.5f, 0f, 0.05f));
        PartDefinition clawBase = leftForearm.addOrReplaceChild("claw_base", CubeListBuilder.create()
                .texOffs(159, 169).addBox(-6f, 0f, -6f, 12f, 5f, 12f)
                .texOffs(387, 216).addBox(-3f, 4.5f, -3f, 6f, 1f, 6f),
                PartPose.offsetAndRotation(0f, 16f, 0f, 0.5f, 0f, 0f));
        PartDefinition claw0 = clawBase.addOrReplaceChild("claw0", CubeListBuilder.create()
                .texOffs(153, 203).addBox(-2f, 0f, -2f, 4f, 8f, 4f)
                .texOffs(412, 216).addBox(-2.5f, 6f, -2.5f, 5f, 2f, 5f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(-5f, 4f, -4f, -0.25f, 0f, 0.4f));
        PartDefinition claw0b = claw0.addOrReplaceChild("claw0b", CubeListBuilder.create()
                .texOffs(113, 216).addBox(-1.5f, 0f, -1.5f, 3f, 6f, 3f)
                .texOffs(456, 234).addBox(-1f, 6f, -1f, 2f, 3f, 2f),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0.5f, 0f, -0.64f));
        PartDefinition claw1 = clawBase.addOrReplaceChild("claw1", CubeListBuilder.create()
                .texOffs(170, 203).addBox(-2f, 0f, -2f, 4f, 8f, 4f)
                .texOffs(433, 216).addBox(-2.5f, 6f, -2.5f, 5f, 2f, 5f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(5f, 4f, -4f, -0.25f, 0f, -0.4f));
        PartDefinition claw1b = claw1.addOrReplaceChild("claw1b", CubeListBuilder.create()
                .texOffs(126, 216).addBox(-1.5f, 0f, -1.5f, 3f, 6f, 3f)
                .texOffs(465, 234).addBox(-1f, 6f, -1f, 2f, 3f, 2f),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0.5f, 0f, 0.64f));
        PartDefinition claw2 = clawBase.addOrReplaceChild("claw2", CubeListBuilder.create()
                .texOffs(187, 203).addBox(-2f, 0f, -2f, 4f, 8f, 4f)
                .texOffs(454, 216).addBox(-2.5f, 6f, -2.5f, 5f, 2f, 5f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, 4f, 5f, 0.45f, 0f, 0f));
        PartDefinition claw2b = claw2.addOrReplaceChild("claw2b", CubeListBuilder.create()
                .texOffs(139, 216).addBox(-1.5f, 0f, -1.5f, 3f, 6f, 3f)
                .texOffs(474, 234).addBox(-1f, 6f, -1f, 2f, 3f, 2f),
                PartPose.offsetAndRotation(0f, 8f, 0f, -0.7f, 0f, 0f));
        PartDefinition armChain0 = leftForearm.addOrReplaceChild("arm_chain_0", CubeListBuilder.create()
                .texOffs(477, 226).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(482, 226).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(352, 247).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(359, 247).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(7f, 0f, 0f, 0.25f, 0f, -0.08f));
        PartDefinition armChain1 = armChain0.addOrReplaceChild("arm_chain_1", CubeListBuilder.create()
                .texOffs(487, 226).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(492, 226).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(89, 247).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(96, 247).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition armChain2 = armChain1.addOrReplaceChild("arm_chain_2", CubeListBuilder.create()
                .texOffs(497, 226).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(502, 226).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(366, 247).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(373, 247).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition armChain3 = armChain2.addOrReplaceChild("arm_chain_3", CubeListBuilder.create()
                .texOffs(507, 226).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(0, 234).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(103, 247).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(110, 247).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition armChain4 = armChain3.addOrReplaceChild("arm_chain_4", CubeListBuilder.create()
                .texOffs(5, 234).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(10, 234).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(380, 247).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(387, 247).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition armChain5 = armChain4.addOrReplaceChild("arm_chain_5", CubeListBuilder.create()
                .texOffs(15, 234).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(20, 234).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(117, 247).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(124, 247).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition armChain6 = armChain5.addOrReplaceChild("arm_chain_6", CubeListBuilder.create()
                .texOffs(25, 234).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(30, 234).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(394, 247).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(401, 247).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChain0 = leftPauldron.addOrReplaceChild("shoulder_chain_0", CubeListBuilder.create()
                .texOffs(35, 234).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(40, 234).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(408, 247).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(415, 247).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(6f, 4f, -11f, 0.1f, 0f, 0.05f));
        PartDefinition shoulderChain1 = shoulderChain0.addOrReplaceChild("shoulder_chain_1", CubeListBuilder.create()
                .texOffs(45, 234).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(50, 234).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(131, 247).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(138, 247).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChain2 = shoulderChain1.addOrReplaceChild("shoulder_chain_2", CubeListBuilder.create()
                .texOffs(55, 234).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(60, 234).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(422, 247).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(429, 247).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChain3 = shoulderChain2.addOrReplaceChild("shoulder_chain_3", CubeListBuilder.create()
                .texOffs(65, 234).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(70, 234).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(145, 247).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(152, 247).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChain4 = shoulderChain3.addOrReplaceChild("shoulder_chain_4", CubeListBuilder.create()
                .texOffs(75, 234).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(80, 234).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(436, 247).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(443, 247).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChain5 = shoulderChain4.addOrReplaceChild("shoulder_chain_5", CubeListBuilder.create()
                .texOffs(85, 234).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(90, 234).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(159, 247).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(166, 247).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChainR0 = rightPauldron.addOrReplaceChild("shoulder_chain_r_0", CubeListBuilder.create()
                .texOffs(95, 234).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(100, 234).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(450, 247).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(457, 247).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(-6f, 4f, 10f, 0.2f, 0f, 0.1f));
        PartDefinition shoulderChainR1 = shoulderChainR0.addOrReplaceChild("shoulder_chain_r_1", CubeListBuilder.create()
                .texOffs(105, 234).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(110, 234).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(173, 247).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(180, 247).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChainR2 = shoulderChainR1.addOrReplaceChild("shoulder_chain_r_2", CubeListBuilder.create()
                .texOffs(115, 234).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(120, 234).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(464, 247).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(471, 247).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChainR3 = shoulderChainR2.addOrReplaceChild("shoulder_chain_r_3", CubeListBuilder.create()
                .texOffs(125, 234).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(130, 234).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(187, 247).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(194, 247).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChainR4 = shoulderChainR3.addOrReplaceChild("shoulder_chain_r_4", CubeListBuilder.create()
                .texOffs(135, 234).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(140, 234).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(478, 247).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(485, 247).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition backchainR0 = torso.addOrReplaceChild("backchain_r_0", CubeListBuilder.create()
                .texOffs(145, 234).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(150, 234).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(492, 247).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(499, 247).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(-9f, -8f, 12f, 0.25f, 0f, 0f));
        PartDefinition backchainR1 = backchainR0.addOrReplaceChild("backchain_r_1", CubeListBuilder.create()
                .texOffs(155, 234).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(160, 234).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(201, 247).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(208, 247).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition backchainR2 = backchainR1.addOrReplaceChild("backchain_r_2", CubeListBuilder.create()
                .texOffs(165, 234).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(170, 234).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(506, 247).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(0, 251).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition backchainR3 = backchainR2.addOrReplaceChild("backchain_r_3", CubeListBuilder.create()
                .texOffs(175, 234).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(180, 234).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(215, 247).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(222, 247).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition backchainR4 = backchainR3.addOrReplaceChild("backchain_r_4", CubeListBuilder.create()
                .texOffs(185, 234).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(190, 234).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(7, 251).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(14, 251).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition backchainL0 = torso.addOrReplaceChild("backchain_l_0", CubeListBuilder.create()
                .texOffs(195, 234).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(200, 234).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(21, 251).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(28, 251).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(7f, -8f, 12f, 0.25f, 0f, 0f));
        PartDefinition backchainL1 = backchainL0.addOrReplaceChild("backchain_l_1", CubeListBuilder.create()
                .texOffs(205, 234).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(210, 234).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(229, 247).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(236, 247).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition backchainL2 = backchainL1.addOrReplaceChild("backchain_l_2", CubeListBuilder.create()
                .texOffs(215, 234).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(220, 234).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(35, 251).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(42, 251).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition backchainL3 = backchainL2.addOrReplaceChild("backchain_l_3", CubeListBuilder.create()
                .texOffs(225, 234).addBox(-0.5f, 0f, -2f, 1f, 5f, 1f)
                .texOffs(230, 234).addBox(-0.5f, 0f, 1f, 1f, 5f, 1f)
                .texOffs(243, 247).addBox(-0.5f, 0f, -1f, 1f, 1f, 2f)
                .texOffs(250, 247).addBox(-0.5f, 4f, -1f, 1f, 1f, 2f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition backchainL4 = backchainL3.addOrReplaceChild("backchain_l_4", CubeListBuilder.create()
                .texOffs(235, 234).addBox(-2f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(240, 234).addBox(1f, 0f, -0.5f, 1f, 5f, 1f)
                .texOffs(49, 251).addBox(-1f, 0f, -0.5f, 2f, 1f, 1f)
                .texOffs(56, 251).addBox(-1f, 4f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(393, 125).addBox(-5f, 2f, -5f, 10f, 11f, 10f)
                .texOffs(194, 187).addBox(-6f, 5f, -6f, 12f, 3f, 12f)
                .texOffs(202, 0).addBox(-8f, 12f, -9f, 16f, 17f, 17f)
                .texOffs(62, 125).addBox(-9f, 13f, -10f, 18f, 3f, 19f)
                .texOffs(194, 101).addBox(-9f, 26f, -10f, 18f, 4f, 19f)
                .texOffs(325, 187).addBox(-5f, 9f, -12f, 10f, 9f, 5f)
                .texOffs(396, 241).addBox(-4f, 10f, -13f, 8f, 2f, 2f)
                .texOffs(231, 216).addBox(-1f, 19f, -9.5f, 2f, 7f, 1f)
                .texOffs(475, 216).addBox(-7f, 27f, -14f, 4f, 3f, 4f)
                .texOffs(492, 216).addBox(3f, 27f, -14f, 4f, 3f, 4f)
                .texOffs(483, 234).addBox(-6f, 28f, -17f, 2f, 2f, 3f)
                .texOffs(494, 234).addBox(4f, 28f, -17f, 2f, 2f, 3f)
                .texOffs(262, 203).addBox(8f, 24f, -3f, 4f, 6f, 5f, new CubeDeformation(0.02f))
                .texOffs(245, 234).addBox(11f, 27f, -2f, 3f, 3f, 3f),
                PartPose.offsetAndRotation(11f, -6f, 1f, 0f, 0f, -0.07f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(434, 125).addBox(-5f, 2f, -5f, 10f, 11f, 10f)
                .texOffs(243, 187).addBox(-6f, 5f, -6f, 12f, 3f, 12f)
                .texOffs(269, 0).addBox(-8f, 12f, -9f, 16f, 17f, 17f)
                .texOffs(137, 125).addBox(-9f, 13f, -10f, 18f, 3f, 19f)
                .texOffs(269, 101).addBox(-9f, 26f, -10f, 18f, 4f, 19f)
                .texOffs(356, 187).addBox(-5f, 9f, -12f, 10f, 9f, 5f)
                .texOffs(417, 241).addBox(-4f, 10f, -13f, 8f, 2f, 2f)
                .texOffs(238, 216).addBox(-1f, 19f, -9.5f, 2f, 7f, 1f)
                .texOffs(0, 226).addBox(-7f, 27f, -14f, 4f, 3f, 4f)
                .texOffs(17, 226).addBox(3f, 27f, -14f, 4f, 3f, 4f)
                .texOffs(0, 241).addBox(-6f, 28f, -17f, 2f, 2f, 3f)
                .texOffs(11, 241).addBox(4f, 28f, -17f, 2f, 2f, 3f)
                .texOffs(281, 203).addBox(-12f, 24f, -3f, 4f, 6f, 5f, new CubeDeformation(0.02f))
                .texOffs(258, 234).addBox(-14f, 27f, -2f, 3f, 3f, 3f),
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
        // прогулка даёт limbAmount около 0.2, погоня около 0.4: шаг должен быть виден в обоих случаях
        float walk = smooth(Math.min(limbAmount * 5.0f, 1.0f)) * (1 - busy);
        // 0.5 подобрано под длину ноги, чтобы ступни не скользили по полу
        float step = limbSwing * 0.5f;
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
