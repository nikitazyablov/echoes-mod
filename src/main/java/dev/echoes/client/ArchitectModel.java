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
    private final ModelPart leftLeg;
    private final ModelPart leftFoot;
    private final ModelPart leftKnee;
    private final ModelPart rightLeg;
    private final ModelPart rightFoot;
    private final ModelPart rightKnee;
    private final ModelPart hips;
    private final ModelPart skirtF;
    private final ModelPart skirtL;
    private final ModelPart skirtR;
    private final ModelPart skirtB;
    private final ModelPart torso;
    private final ModelPart ribL0;
    private final ModelPart ribR0;
    private final ModelPart ribL1;
    private final ModelPart ribR1;
    private final ModelPart ribL2;
    private final ModelPart ribR2;
    private final ModelPart stackL;
    private final ModelPart stackR;
    private final ModelPart stackM;
    private final ModelPart head;
    private final ModelPart hornL;
    private final ModelPart hornL2;
    private final ModelPart hornL3;
    private final ModelPart hornL4;
    private final ModelPart hornR;
    private final ModelPart hornR2;
    private final ModelPart hornR3;
    private final ModelPart hornR4;
    private final ModelPart leftPauldron;
    private final ModelPart leftSpike0;
    private final ModelPart leftSpike1;
    private final ModelPart leftSpike2;
    private final ModelPart rightPauldron;
    private final ModelPart rightSpike0;
    private final ModelPart rightSpike1;
    private final ModelPart rightSpike2;
    private final ModelPart rightArm;
    private final ModelPart rightForearm;
    private final ModelPart rightElbow;
    private final ModelPart hammer;
    private final ModelPart leftArm;
    private final ModelPart leftForearm;
    private final ModelPart leftElbow;
    private final ModelPart clawChain0;
    private final ModelPart clawChain1;
    private final ModelPart clawBase;
    private final ModelPart claw0;
    private final ModelPart claw0b;
    private final ModelPart claw0c;
    private final ModelPart claw1;
    private final ModelPart claw1b;
    private final ModelPart claw1c;
    private final ModelPart claw2;
    private final ModelPart claw2b;
    private final ModelPart claw2c;
    private final ModelPart hookLinkA;
    private final ModelPart hookLinkB;
    private final ModelPart hipChain0;
    private final ModelPart hipChain1;
    private final ModelPart hipChain2;

    public ArchitectModel(ModelPart root) {
        this.root = root;
        leftLeg = root.getChild("left_leg");
        leftFoot = leftLeg.getChild("left_foot");
        leftKnee = leftLeg.getChild("left_knee");
        rightLeg = root.getChild("right_leg");
        rightFoot = rightLeg.getChild("right_foot");
        rightKnee = rightLeg.getChild("right_knee");
        hips = root.getChild("hips");
        skirtF = hips.getChild("skirt_f");
        skirtL = hips.getChild("skirt_l");
        skirtR = hips.getChild("skirt_r");
        skirtB = hips.getChild("skirt_b");
        torso = hips.getChild("torso");
        ribL0 = torso.getChild("rib_l0");
        ribR0 = torso.getChild("rib_r0");
        ribL1 = torso.getChild("rib_l1");
        ribR1 = torso.getChild("rib_r1");
        ribL2 = torso.getChild("rib_l2");
        ribR2 = torso.getChild("rib_r2");
        stackL = torso.getChild("stack_l");
        stackR = torso.getChild("stack_r");
        stackM = torso.getChild("stack_m");
        head = torso.getChild("head");
        hornL = head.getChild("horn_l");
        hornL2 = hornL.getChild("horn_l2");
        hornL3 = hornL2.getChild("horn_l3");
        hornL4 = hornL3.getChild("horn_l4");
        hornR = head.getChild("horn_r");
        hornR2 = hornR.getChild("horn_r2");
        hornR3 = hornR2.getChild("horn_r3");
        hornR4 = hornR3.getChild("horn_r4");
        leftPauldron = torso.getChild("left_pauldron");
        leftSpike0 = leftPauldron.getChild("left_spike0");
        leftSpike1 = leftPauldron.getChild("left_spike1");
        leftSpike2 = leftPauldron.getChild("left_spike2");
        rightPauldron = torso.getChild("right_pauldron");
        rightSpike0 = rightPauldron.getChild("right_spike0");
        rightSpike1 = rightPauldron.getChild("right_spike1");
        rightSpike2 = rightPauldron.getChild("right_spike2");
        rightArm = rightPauldron.getChild("right_arm");
        rightForearm = rightArm.getChild("right_forearm");
        rightElbow = rightForearm.getChild("right_elbow");
        hammer = rightForearm.getChild("hammer");
        leftArm = leftPauldron.getChild("left_arm");
        leftForearm = leftArm.getChild("left_forearm");
        leftElbow = leftForearm.getChild("left_elbow");
        clawChain0 = leftForearm.getChild("claw_chain_0");
        clawChain1 = clawChain0.getChild("claw_chain_1");
        clawBase = clawChain1.getChild("claw_base");
        claw0 = clawBase.getChild("claw0");
        claw0b = claw0.getChild("claw0b");
        claw0c = claw0b.getChild("claw0c");
        claw1 = clawBase.getChild("claw1");
        claw1b = claw1.getChild("claw1b");
        claw1c = claw1b.getChild("claw1c");
        claw2 = clawBase.getChild("claw2");
        claw2b = claw2.getChild("claw2b");
        claw2c = claw2b.getChild("claw2c");
        hookLinkA = root.getChild("hook_link_a");
        hookLinkB = root.getChild("hook_link_b");
        hipChain0 = hips.getChild("hip_chain_0");
        hipChain1 = hipChain0.getChild("hip_chain_1");
        hipChain2 = hipChain1.getChild("hip_chain_2");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(87, 47).addBox(-3f, -0.5f, -3f, 6f, 10f, 6f)
                .texOffs(138, 94).addBox(-3.5f, 0.5f, -3.5f, 7f, 6f, 3f)
                .texOffs(392, 81).addBox(-3.5f, 6.5f, -4f, 7f, 2f, 8f)
                .texOffs(385, 47).addBox(-3.5f, 9.5f, -4.5f, 7f, 7f, 8f),
                PartPose.offsetAndRotation(7.2f, -1.46f, 1.44f, 0f, -0.14f, -0.07f));
        PartDefinition leftFoot = leftLeg.addOrReplaceChild("left_foot", CubeListBuilder.create()
                .texOffs(240, 28).addBox(-4.5f, 0f, -5f, 9f, 7f, 10f)
                .texOffs(328, 65).addBox(-4.5f, 4.5f, -5.5f, 10f, 2f, 11f, new CubeDeformation(0.02f))
                .texOffs(112, 47).addBox(-5f, 6f, -6.5f, 10f, 4f, 12f)
                .texOffs(365, 115).addBox(-4.5f, 7f, -9.5f, 2f, 2f, 3f)
                .texOffs(222, 115).addBox(-1f, 7f, -10f, 2f, 2f, 4f)
                .texOffs(376, 115).addBox(2f, 7f, -9.5f, 2f, 2f, 3f)
                .texOffs(387, 115).addBox(-0.5f, 0.5f, -5.5f, 1f, 4f, 1f),
                PartPose.offsetAndRotation(0f, 15.12f, 0f, 0f, 0f, 0f));
        PartDefinition leftKnee = leftLeg.addOrReplaceChild("left_knee", CubeListBuilder.create()
                .texOffs(367, 105).addBox(-1.5f, -3.5f, -1.5f, 3f, 5f, 3f)
                .texOffs(392, 115).addBox(-0.5f, -6f, -0.5f, 2f, 3f, 2f, new CubeDeformation(0.02f))
                .texOffs(54, 130).addBox(-0.5f, -8f, -0.5f, 1f, 2f, 1f),
                PartPose.offsetAndRotation(0f, 10.08f, -3.6f, 0.75f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(157, 47).addBox(-3f, -0.5f, -3f, 6f, 10f, 6f)
                .texOffs(159, 94).addBox(-3.5f, 0.5f, -3.5f, 7f, 6f, 3f)
                .texOffs(423, 81).addBox(-3.5f, 6.5f, -4f, 7f, 2f, 8f)
                .texOffs(416, 47).addBox(-3.5f, 9.5f, -4.5f, 7f, 7f, 8f),
                PartPose.offsetAndRotation(-7.2f, -1.46f, 1.44f, 0f, 0.14f, 0.07f));
        PartDefinition rightFoot = rightLeg.addOrReplaceChild("right_foot", CubeListBuilder.create()
                .texOffs(279, 28).addBox(-4.5f, 0f, -5f, 9f, 7f, 10f)
                .texOffs(371, 65).addBox(-4.5f, 4.5f, -5.5f, 10f, 2f, 11f, new CubeDeformation(0.02f))
                .texOffs(182, 47).addBox(-5f, 6f, -6.5f, 10f, 4f, 12f)
                .texOffs(401, 115).addBox(-4.5f, 7f, -9.5f, 2f, 2f, 3f)
                .texOffs(235, 115).addBox(-1f, 7f, -10f, 2f, 2f, 4f)
                .texOffs(412, 115).addBox(2f, 7f, -9.5f, 2f, 2f, 3f)
                .texOffs(423, 115).addBox(-0.5f, 0.5f, -5.5f, 1f, 4f, 1f),
                PartPose.offsetAndRotation(0f, 15.12f, 0f, 0f, 0f, 0f));
        PartDefinition rightKnee = rightLeg.addOrReplaceChild("right_knee", CubeListBuilder.create()
                .texOffs(380, 105).addBox(-1.5f, -3.5f, -1.5f, 3f, 5f, 3f)
                .texOffs(428, 115).addBox(-0.5f, -6f, -0.5f, 2f, 3f, 2f, new CubeDeformation(0.02f))
                .texOffs(59, 130).addBox(-0.5f, -8f, -0.5f, 1f, 2f, 1f),
                PartPose.offsetAndRotation(0f, 10.08f, -3.6f, 0.75f, 0f, 0f));
        PartDefinition hips = root.addOrReplaceChild("hips", CubeListBuilder.create()
                .texOffs(447, 47).addBox(-8f, -2f, -5f, 16f, 5f, 10f)
                .texOffs(178, 65).addBox(-8.5f, -3f, -6f, 18f, 2f, 12f)
                .texOffs(239, 65).addBox(-3.5f, -8f, -3f, 7f, 7f, 7f, new CubeDeformation(0.02f))
                .texOffs(64, 130).addBox(-0.5f, -7f, -3.5f, 2f, 2f, 1f)
                .texOffs(71, 130).addBox(-0.5f, -5f, -3.5f, 2f, 2f, 1f)
                .texOffs(118, 115).addBox(-2f, -1.5f, -6.5f, 5f, 5f, 2f),
                PartPose.offsetAndRotation(0f, -2.9f, 0.72f, 0f, 0f, 0f));
        PartDefinition skirtF = hips.addOrReplaceChild("skirt_f", CubeListBuilder.create()
                .texOffs(414, 65).addBox(-2.5f, 0f, -0.5f, 5f, 11f, 2f)
                .texOffs(437, 115).addBox(-3f, 0f, -1f, 6f, 3f, 2f, new CubeDeformation(0.02f))
                .texOffs(120, 124).addBox(-2f, 10f, -1f, 4f, 2f, 2f),
                PartPose.offsetAndRotation(0f, 2.16f, -5.76f, -0.1f, 0f, 0f));
        PartDefinition skirtL = hips.addOrReplaceChild("skirt_l", CubeListBuilder.create()
                .texOffs(454, 81).addBox(-2f, 0f, -0.5f, 5f, 8f, 2f)
                .texOffs(454, 115).addBox(-2.5f, 0f, -1f, 5f, 3f, 2f, new CubeDeformation(0.02f))
                .texOffs(133, 124).addBox(-1.5f, 7f, -1f, 3f, 2f, 2f),
                PartPose.offsetAndRotation(6.48f, 2.16f, -4.32f, -0.1f, 0f, -0.18f));
        PartDefinition skirtR = hips.addOrReplaceChild("skirt_r", CubeListBuilder.create()
                .texOffs(469, 81).addBox(-2f, 0f, -0.5f, 5f, 8f, 2f)
                .texOffs(469, 115).addBox(-2.5f, 0f, -1f, 5f, 3f, 2f, new CubeDeformation(0.02f))
                .texOffs(144, 124).addBox(-1.5f, 7f, -1f, 3f, 2f, 2f),
                PartPose.offsetAndRotation(-6.48f, 2.16f, -4.32f, -0.1f, 0f, 0.18f));
        PartDefinition skirtB = hips.addOrReplaceChild("skirt_b", CubeListBuilder.create()
                .texOffs(465, 65).addBox(-5f, 0f, -0.5f, 10f, 10f, 2f)
                .texOffs(484, 115).addBox(-5.5f, 0f, -1f, 11f, 3f, 2f, new CubeDeformation(0.02f))
                .texOffs(155, 124).addBox(-4.5f, 8.5f, -1f, 9f, 2f, 2f),
                PartPose.offsetAndRotation(0f, 2.16f, 5.76f, 0.18f, 0f, 0f));
        PartDefinition torso = hips.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 81).addBox(-17.5f, -17.5f, -3.5f, 35f, 5f, 7f)
                .texOffs(0, 28).addBox(-8f, -8.5f, -6.5f, 16f, 6f, 12f)
                .texOffs(0, 65).addBox(-8.5f, -4.5f, -7f, 18f, 2f, 13f, new CubeDeformation(0.02f))
                .texOffs(55, 0).addBox(-13f, -18f, -7f, 26f, 10f, 15f)
                .texOffs(57, 28).addBox(-10f, -22.5f, -3f, 20f, 6f, 12f)
                .texOffs(85, 81).addBox(-7f, -24.5f, 0f, 15f, 3f, 9f, new CubeDeformation(0.02f))
                .texOffs(318, 28).addBox(-13.5f, -9.5f, -7.5f, 27f, 2f, 15f)
                .texOffs(429, 65).addBox(-3f, -16f, -8f, 6f, 12f, 1f)
                .texOffs(0, 124).addBox(-1.5f, -12f, -8.5f, 3f, 4f, 1f)
                .texOffs(178, 124).addBox(-4.5f, -15f, -7.5f, 2f, 3f, 1f)
                .texOffs(9, 124).addBox(3f, -8.5f, -7.5f, 2f, 4f, 1f, new CubeDeformation(0.02f))
                .texOffs(185, 124).addBox(-0.5f, -4.5f, -7f, 2f, 3f, 1f)
                .texOffs(227, 47).addBox(3f, -17.5f, -9.5f, 2f, 14f, 2f)
                .texOffs(180, 94).addBox(5f, -17.5f, -8.5f, 7f, 7f, 2f)
                .texOffs(133, 115).addBox(5f, -10f, -8.5f, 6f, 5f, 2f)
                .texOffs(78, 130).addBox(5f, -11f, -9f, 7f, 1f, 2f, new CubeDeformation(0.02f))
                .texOffs(236, 47).addBox(-5f, -17.5f, -9.5f, 2f, 14f, 2f)
                .texOffs(199, 94).addBox(-12f, -17.5f, -8.5f, 7f, 7f, 2f)
                .texOffs(150, 115).addBox(-11f, -10f, -8.5f, 6f, 5f, 2f)
                .texOffs(97, 130).addBox(-12f, -11f, -9f, 7f, 1f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, -5.76f, 0f, 0.2f, 0f, 0f));
        PartDefinition ribL0 = torso.addOrReplaceChild("rib_l0", CubeListBuilder.create()
                .texOffs(192, 124).addBox(-4.5f, -0.5f, -0.5f, 5f, 2f, 2f)
                .texOffs(191, 130).addBox(-5f, -0.5f, -0.5f, 1f, 1f, 1f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(4.32f, -15.12f, -9f, 0f, 0f, 0.24f));
        PartDefinition ribR0 = torso.addOrReplaceChild("rib_r0", CubeListBuilder.create()
                .texOffs(207, 124).addBox(-0.5f, -0.5f, -0.5f, 5f, 2f, 2f)
                .texOffs(196, 130).addBox(4.5f, -0.5f, -0.5f, 1f, 1f, 1f),
                PartPose.offsetAndRotation(-4.32f, -15.12f, -9f, 0f, 0f, -0.24f));
        PartDefinition ribL1 = torso.addOrReplaceChild("rib_l1", CubeListBuilder.create()
                .texOffs(222, 124).addBox(-4.5f, -0.5f, -0.5f, 5f, 2f, 2f)
                .texOffs(201, 130).addBox(-5f, -0.5f, -0.5f, 1f, 1f, 1f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(4.32f, -11.52f, -9f, 0f, 0f, 0.24f));
        PartDefinition ribR1 = torso.addOrReplaceChild("rib_r1", CubeListBuilder.create()
                .texOffs(237, 124).addBox(-0.5f, -0.5f, -0.5f, 5f, 2f, 2f)
                .texOffs(206, 130).addBox(4.5f, -0.5f, -0.5f, 1f, 1f, 1f),
                PartPose.offsetAndRotation(-4.32f, -11.52f, -9f, 0f, 0f, -0.24f));
        PartDefinition ribL2 = torso.addOrReplaceChild("rib_l2", CubeListBuilder.create()
                .texOffs(252, 124).addBox(-4.5f, -0.5f, -0.5f, 5f, 2f, 2f)
                .texOffs(211, 130).addBox(-5f, -0.5f, -0.5f, 1f, 1f, 1f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(4.32f, -7.92f, -9f, 0f, 0f, 0.24f));
        PartDefinition ribR2 = torso.addOrReplaceChild("rib_r2", CubeListBuilder.create()
                .texOffs(267, 124).addBox(-0.5f, -0.5f, -0.5f, 5f, 2f, 2f)
                .texOffs(216, 130).addBox(4.5f, -0.5f, -0.5f, 1f, 1f, 1f),
                PartPose.offsetAndRotation(-4.32f, -7.92f, -9f, 0f, 0f, -0.24f));
        PartDefinition stackL = torso.addOrReplaceChild("stack_l", CubeListBuilder.create()
                .texOffs(403, 28).addBox(-2.5f, -10f, -2.5f, 5f, 12f, 5f)
                .texOffs(393, 105).addBox(-3f, -6f, -3f, 6f, 2f, 6f)
                .texOffs(218, 94).addBox(-3f, -12f, -3f, 2f, 3f, 6f)
                .texOffs(418, 105).addBox(1.5f, -11.5f, -3f, 2f, 2f, 6f)
                .texOffs(282, 124).addBox(-2f, -11f, 2f, 4f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(16, 124).addBox(-1.5f, -10.5f, -2f, 3f, 1f, 4f),
                PartPose.offsetAndRotation(7.92f, -21.6f, 8.64f, -0.65f, 0f, 0.35f));
        PartDefinition stackR = torso.addOrReplaceChild("stack_r", CubeListBuilder.create()
                .texOffs(444, 65).addBox(-2.5f, -6.5f, -2.5f, 5f, 8f, 5f)
                .texOffs(435, 105).addBox(-3f, -4f, -3f, 6f, 2f, 6f)
                .texOffs(235, 94).addBox(-3f, -8.5f, -3f, 2f, 3f, 6f)
                .texOffs(460, 105).addBox(1.5f, -8f, -3f, 2f, 2f, 6f)
                .texOffs(295, 124).addBox(-2f, -7f, 2f, 4f, 2f, 2f)
                .texOffs(31, 124).addBox(-1.5f, -7f, -2f, 3f, 1f, 4f),
                PartPose.offsetAndRotation(-7.92f, -21.6f, 8.64f, -0.7f, 0f, -0.4f));
        PartDefinition stackM = torso.addOrReplaceChild("stack_m", CubeListBuilder.create()
                .texOffs(245, 47).addBox(-2f, -11f, -2f, 4f, 12f, 4f)
                .texOffs(167, 115).addBox(-2f, -6.5f, -2f, 5f, 2f, 5f, new CubeDeformation(0.02f))
                .texOffs(477, 105).addBox(-2f, -13f, -2f, 2f, 3f, 5f, new CubeDeformation(0.02f))
                .texOffs(188, 115).addBox(0.5f, -12f, -2f, 2f, 2f, 5f, new CubeDeformation(0.02f))
                .texOffs(308, 124).addBox(-1f, -11.5f, 1f, 2f, 2f, 2f)
                .texOffs(116, 130).addBox(-0.5f, -11f, -1f, 2f, 1f, 2f, new CubeDeformation(0.04f)),
                PartPose.offsetAndRotation(-1.44f, -21.6f, 10.08f, -0.75f, 0f, -0.05f));
        PartDefinition head = torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(268, 65).addBox(-3.5f, -8f, -6f, 7f, 7f, 7f)
                .texOffs(252, 94).addBox(-4f, -9.5f, -4.5f, 8f, 2f, 7f)
                .texOffs(0, 94).addBox(-4.5f, -6f, -6.5f, 9f, 2f, 8f)
                .texOffs(283, 94).addBox(-0.5f, -6f, -6.5f, 2f, 7f, 2f, new CubeDeformation(0.02f))
                .texOffs(35, 94).addBox(-6f, -3.5f, -6.5f, 2f, 5f, 5f)
                .texOffs(50, 94).addBox(4.5f, -3.5f, -6.5f, 2f, 5f, 5f)
                .texOffs(125, 130).addBox(0.5f, -4f, -6.5f, 4f, 2f, 1f)
                .texOffs(136, 130).addBox(-4f, -4f, -6.5f, 4f, 2f, 1f)
                .texOffs(147, 130).addBox(2.5f, -5f, -6.5f, 2f, 2f, 1f, new CubeDeformation(0.02f))
                .texOffs(154, 130).addBox(-4.5f, -5f, -6.5f, 2f, 2f, 1f, new CubeDeformation(0.02f))
                .texOffs(203, 115).addBox(-2f, -0.5f, -6f, 5f, 3f, 4f)
                .texOffs(317, 124).addBox(-1f, 1.5f, -6f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(303, 81).addBox(-0.5f, -11.5f, -6f, 2f, 5f, 6f, new CubeDeformation(0.02f))
                .texOffs(297, 65).addBox(-3f, -1.5f, -0.5f, 6f, 5f, 9f),
                PartPose.offsetAndRotation(0f, -19.44f, -11.52f, -0.12f, 0f, 0f));
        PartDefinition hornL = head.addOrReplaceChild("horn_l", CubeListBuilder.create()
                .texOffs(292, 94).addBox(-0.5f, -2f, -2f, 7f, 4f, 5f),
                PartPose.offsetAndRotation(3.6f, -7.2f, -1.44f, 0f, 0.35f, -0.28f));
        PartDefinition hornL2 = hornL.addOrReplaceChild("horn_l2", CubeListBuilder.create()
                .texOffs(248, 115).addBox(-0.5f, -1.5f, -1.5f, 7f, 3f, 3f)
                .texOffs(492, 105).addBox(0.5f, -2f, -2f, 2f, 4f, 4f),
                PartPose.offsetAndRotation(5.04f, 0f, 0f, 0f, -0.1f, -0.6f));
        PartDefinition hornL3 = hornL2.addOrReplaceChild("horn_l3", CubeListBuilder.create()
                .texOffs(326, 124).addBox(-0.5f, -1f, -1f, 7f, 2f, 2f),
                PartPose.offsetAndRotation(5.76f, 0f, 0f, 0f, -0.45f, -0.65f));
        PartDefinition hornL4 = hornL3.addOrReplaceChild("horn_l4", CubeListBuilder.create()
                .texOffs(345, 124).addBox(0f, -0.5f, -0.5f, 5f, 2f, 2f)
                .texOffs(221, 130).addBox(4.5f, -0.5f, -0.5f, 2f, 1f, 1f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(5.76f, 0f, 0f, 0f, -0.2f, -0.1f));
        PartDefinition hornR = head.addOrReplaceChild("horn_r", CubeListBuilder.create()
                .texOffs(317, 94).addBox(-6f, -2f, -2f, 7f, 4f, 5f),
                PartPose.offsetAndRotation(-3.6f, -7.2f, -1.44f, 0f, -0.35f, 0.28f));
        PartDefinition hornR2 = hornR.addOrReplaceChild("horn_r2", CubeListBuilder.create()
                .texOffs(269, 115).addBox(-6.5f, -1.5f, -1.5f, 7f, 3f, 3f)
                .texOffs(0, 115).addBox(-2f, -2f, -2f, 2f, 4f, 4f),
                PartPose.offsetAndRotation(-5.04f, 0f, 0f, 0f, 0.1f, 0.6f));
        PartDefinition hornR3 = hornR2.addOrReplaceChild("horn_r3", CubeListBuilder.create()
                .texOffs(360, 124).addBox(-6.5f, -1f, -1f, 7f, 2f, 2f),
                PartPose.offsetAndRotation(-5.76f, 0f, 0f, 0f, 0.45f, 0.65f));
        PartDefinition hornR4 = hornR3.addOrReplaceChild("horn_r4", CubeListBuilder.create()
                .texOffs(379, 124).addBox(-4.5f, -0.5f, -0.5f, 5f, 2f, 2f)
                .texOffs(228, 130).addBox(-6.5f, -0.5f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(-5.76f, 0f, 0f, 0f, 0.2f, 0.1f));
        PartDefinition leftPauldron = torso.addOrReplaceChild("left_pauldron", CubeListBuilder.create()
                .texOffs(138, 0).addBox(-6f, -5f, -7f, 12f, 8f, 15f)
                .texOffs(122, 28).addBox(-6.5f, 1.5f, -8f, 13f, 2f, 16f, new CubeDeformation(0.02f))
                .texOffs(262, 47).addBox(-3f, -8f, -6f, 9f, 4f, 12f, new CubeDeformation(0.02f))
                .texOffs(134, 81).addBox(0f, -10f, -4.5f, 7f, 3f, 9f)
                .texOffs(338, 0).addBox(3.5f, -0.5f, -6.5f, 5f, 6f, 13f)
                .texOffs(63, 65).addBox(3.5f, 4.5f, -7f, 5f, 1f, 14f, new CubeDeformation(0.02f))
                .texOffs(235, 130).addBox(-2f, -2f, -7.5f, 5f, 1f, 1f),
                PartPose.offsetAndRotation(20.16f, -16.56f, 0.72f, 0f, 0f, 0.24f));
        PartDefinition leftSpike0 = leftPauldron.addOrReplaceChild("left_spike0", CubeListBuilder.create()
                .texOffs(65, 94).addBox(-2f, -5.5f, -2f, 4f, 6f, 4f)
                .texOffs(290, 115).addBox(-1f, -9.5f, -1f, 2f, 4f, 2f)
                .texOffs(394, 124).addBox(-0.5f, -12f, -0.5f, 1f, 3f, 1f),
                PartPose.offsetAndRotation(5.04f, -7.92f, -2.16f, -0.15f, 0f, 0.65f));
        PartDefinition leftSpike1 = leftPauldron.addOrReplaceChild("left_spike1", CubeListBuilder.create()
                .texOffs(342, 94).addBox(-2f, -4f, -2f, 4f, 5f, 4f)
                .texOffs(46, 124).addBox(-1f, -7.5f, -1f, 2f, 3f, 2f)
                .texOffs(161, 130).addBox(-0.5f, -9.5f, -0.5f, 1f, 2f, 1f),
                PartPose.offsetAndRotation(0f, -8.64f, 2.88f, -0.35f, 0f, 0.2f));
        PartDefinition leftSpike2 = leftPauldron.addOrReplaceChild("left_spike2", CubeListBuilder.create()
                .texOffs(13, 115).addBox(-1.5f, -4f, -1.5f, 3f, 5f, 3f)
                .texOffs(55, 124).addBox(-0.5f, -6.5f, -0.5f, 2f, 3f, 2f, new CubeDeformation(0.02f))
                .texOffs(166, 130).addBox(-0.5f, -8.5f, -0.5f, 1f, 2f, 1f),
                PartPose.offsetAndRotation(7.2f, -2.88f, 4.32f, 0.1f, 0f, 1.15f));
        PartDefinition rightPauldron = torso.addOrReplaceChild("right_pauldron", CubeListBuilder.create()
                .texOffs(193, 0).addBox(-6f, -5f, -7f, 12f, 8f, 15f)
                .texOffs(181, 28).addBox(-6.5f, 1.5f, -8f, 13f, 2f, 16f, new CubeDeformation(0.02f))
                .texOffs(305, 47).addBox(-6f, -8f, -6f, 9f, 4f, 12f, new CubeDeformation(0.02f))
                .texOffs(167, 81).addBox(-6.5f, -10f, -4.5f, 7f, 3f, 9f)
                .texOffs(375, 0).addBox(-8f, -0.5f, -6.5f, 5f, 6f, 13f)
                .texOffs(102, 65).addBox(-8.5f, 4.5f, -7f, 5f, 1f, 14f, new CubeDeformation(0.02f))
                .texOffs(248, 130).addBox(-2f, -2f, -7.5f, 5f, 1f, 1f),
                PartPose.offsetAndRotation(-20.16f, -16.56f, 0.72f, 0f, 0f, -0.24f));
        PartDefinition rightSpike0 = rightPauldron.addOrReplaceChild("right_spike0", CubeListBuilder.create()
                .texOffs(82, 94).addBox(-2f, -5.5f, -2f, 4f, 6f, 4f)
                .texOffs(299, 115).addBox(-1f, -9.5f, -1f, 2f, 4f, 2f)
                .texOffs(399, 124).addBox(-0.5f, -12f, -0.5f, 1f, 3f, 1f),
                PartPose.offsetAndRotation(-5.04f, -7.92f, -2.16f, -0.15f, 0f, -0.65f));
        PartDefinition rightSpike1 = rightPauldron.addOrReplaceChild("right_spike1", CubeListBuilder.create()
                .texOffs(359, 94).addBox(-2f, -4f, -2f, 4f, 5f, 4f)
                .texOffs(64, 124).addBox(-1f, -7.5f, -1f, 2f, 3f, 2f)
                .texOffs(171, 130).addBox(-0.5f, -9.5f, -0.5f, 1f, 2f, 1f),
                PartPose.offsetAndRotation(0f, -8.64f, 2.88f, -0.35f, 0f, -0.2f));
        PartDefinition rightSpike2 = rightPauldron.addOrReplaceChild("right_spike2", CubeListBuilder.create()
                .texOffs(26, 115).addBox(-1.5f, -4f, -1.5f, 3f, 5f, 3f)
                .texOffs(73, 124).addBox(-0.5f, -6.5f, -0.5f, 2f, 3f, 2f, new CubeDeformation(0.02f))
                .texOffs(176, 130).addBox(-0.5f, -8.5f, -0.5f, 1f, 2f, 1f),
                PartPose.offsetAndRotation(-7.2f, -2.88f, 4.32f, 0.1f, 0f, -1.15f));
        PartDefinition rightArm = rightPauldron.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(424, 28).addBox(-2.5f, 0f, -2.5f, 5f, 12f, 5f)
                .texOffs(376, 94).addBox(-3f, 6f, -3f, 7f, 2f, 7f),
                PartPose.offsetAndRotation(-0.72f, 2.88f, 0f, -0.2f, 0f, 0.3f));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                .texOffs(412, 0).addBox(-3.5f, -1.5f, -3.5f, 7f, 12f, 7f)
                .texOffs(348, 47).addBox(-4.5f, 4.5f, -4.5f, 9f, 7f, 9f)
                .texOffs(200, 81).addBox(-4.5f, 8.5f, -4.5f, 10f, 2f, 10f, new CubeDeformation(0.02f))
                .texOffs(82, 124).addBox(-4.5f, 5f, -0.5f, 1f, 4f, 1f, new CubeDeformation(0.04f)),
                PartPose.offsetAndRotation(0f, 10.8f, 0f, -0.45f, 0f, -0.08f));
        PartDefinition rightElbow = rightForearm.addOrReplaceChild("right_elbow", CubeListBuilder.create()
                .texOffs(405, 94).addBox(-2f, -4f, -2f, 4f, 5f, 4f)
                .texOffs(87, 124).addBox(-1f, -7.5f, -1f, 2f, 3f, 2f)
                .texOffs(181, 130).addBox(-0.5f, -9.5f, -0.5f, 1f, 2f, 1f),
                PartPose.offsetAndRotation(0f, 0f, 2.88f, -1.9f, 0f, 0f));
        PartDefinition hammer = rightForearm.addOrReplaceChild("hammer", CubeListBuilder.create()
                .texOffs(241, 81).addBox(-2f, -1.5f, -2f, 5f, 7f, 5f)
                .texOffs(308, 115).addBox(-2.5f, -0.5f, -2.5f, 5f, 1f, 5f)
                .texOffs(329, 115).addBox(-2.5f, 1.5f, -2.5f, 5f, 1f, 5f)
                .texOffs(422, 94).addBox(-3f, 3.5f, -3f, 7f, 2f, 7f, new CubeDeformation(0.02f))
                .texOffs(0, 0).addBox(-6f, 3f, -7f, 12f, 12f, 15f)
                .texOffs(445, 28).addBox(-6.5f, 7f, -7.5f, 13f, 2f, 15f)
                .texOffs(248, 0).addBox(-8f, 1.5f, -13f, 16f, 15f, 6f)
                .texOffs(451, 94).addBox(-8.5f, 0.5f, -13.5f, 18f, 2f, 7f)
                .texOffs(0, 105).addBox(-8.5f, 15f, -13.5f, 18f, 2f, 7f)
                .texOffs(293, 0).addBox(-8f, 1.5f, 7f, 16f, 15f, 6f)
                .texOffs(51, 105).addBox(-8.5f, 0.5f, 6.5f, 18f, 2f, 7f)
                .texOffs(102, 105).addBox(-8.5f, 15f, 6.5f, 18f, 2f, 7f)
                .texOffs(153, 105).addBox(-4.5f, 5f, -14f, 9f, 8f, 1f)
                .texOffs(261, 130).addBox(-5f, 4.5f, -13.5f, 10f, 1f, 1f)
                .texOffs(284, 130).addBox(-5f, 13f, -13.5f, 10f, 1f, 1f)
                .texOffs(174, 105).addBox(-4.5f, 5f, 13.5f, 9f, 8f, 1f)
                .texOffs(307, 130).addBox(-5f, 4.5f, 13f, 10f, 1f, 1f)
                .texOffs(330, 130).addBox(-5f, 13f, 13f, 10f, 1f, 1f)
                .texOffs(0, 47).addBox(-6f, 8.5f, -7f, 1f, 2f, 15f, new CubeDeformation(0.02f))
                .texOffs(33, 47).addBox(5.5f, 8.5f, -7f, 1f, 2f, 15f, new CubeDeformation(0.02f))
                .texOffs(404, 124).addBox(-8f, 2f, -12f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(413, 124).addBox(6.5f, 2f, -12f, 2f, 2f, 2f)
                .texOffs(422, 124).addBox(-8f, 14.5f, -12f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(431, 124).addBox(6.5f, 14.5f, -12f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(39, 115).addBox(-6.5f, -0.5f, -8.5f, 3f, 5f, 3f)
                .texOffs(52, 115).addBox(3.5f, -0.5f, -8.5f, 3f, 5f, 3f)
                .texOffs(65, 115).addBox(-6.5f, -0.5f, 6f, 3f, 5f, 3f)
                .texOffs(78, 115).addBox(3.5f, -0.5f, 6f, 3f, 5f, 3f)
                .texOffs(96, 124).addBox(-5.5f, -3.5f, -8f, 1f, 4f, 1f)
                .texOffs(101, 124).addBox(4.5f, -3.5f, -8f, 1f, 4f, 1f),
                PartPose.offsetAndRotation(0f, 11.52f, 0f, 0.65f, 0f, -0.08f));
        PartDefinition leftArm = leftPauldron.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(66, 47).addBox(-2.5f, 0f, -2.5f, 5f, 12f, 5f)
                .texOffs(195, 105).addBox(-3f, 6f, -3f, 7f, 2f, 7f),
                PartPose.offsetAndRotation(0.72f, 2.88f, 0f, -0.1f, 0f, -0.3f));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                .texOffs(441, 0).addBox(-3.5f, -1.5f, -3.5f, 7f, 12f, 7f)
                .texOffs(141, 65).addBox(-4.5f, 5f, -4.5f, 9f, 6f, 9f)
                .texOffs(262, 81).addBox(-4.5f, 8.5f, -4.5f, 10f, 2f, 10f, new CubeDeformation(0.02f))
                .texOffs(106, 124).addBox(4f, 6f, -0.5f, 1f, 4f, 1f),
                PartPose.offsetAndRotation(0f, 10.8f, 0f, -0.4f, 0f, 0.08f));
        PartDefinition leftElbow = leftForearm.addOrReplaceChild("left_elbow", CubeListBuilder.create()
                .texOffs(224, 105).addBox(-2f, -4f, -2f, 4f, 5f, 4f)
                .texOffs(111, 124).addBox(-1f, -7.5f, -1f, 2f, 3f, 2f)
                .texOffs(186, 130).addBox(-0.5f, -9.5f, -0.5f, 1f, 2f, 1f),
                PartPose.offsetAndRotation(0f, 0f, 2.88f, -1.9f, 0f, 0f));
        PartDefinition clawChain0 = leftForearm.addOrReplaceChild("claw_chain_0", CubeListBuilder.create()
                .texOffs(241, 105).addBox(-2.5f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(250, 105).addBox(1f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(440, 124).addBox(-1f, 0f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(449, 124).addBox(-1f, 5f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, 10.8f, 0f, 0.05f, 0f, 0f));
        PartDefinition clawChain1 = clawChain0.addOrReplaceChild("claw_chain_1", CubeListBuilder.create()
                .texOffs(259, 105).addBox(-0.5f, 0f, -2.5f, 2f, 7f, 2f)
                .texOffs(268, 105).addBox(-0.5f, 0f, 1f, 2f, 7f, 2f)
                .texOffs(458, 124).addBox(-0.5f, 0f, -1f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(467, 124).addBox(-0.5f, 5f, -1f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, 4.68f, 0f, 0f, 0f, 0f));
        PartDefinition clawBase = clawChain1.addOrReplaceChild("claw_base", CubeListBuilder.create()
                .texOffs(320, 81).addBox(-4.5f, 0f, -3.5f, 9f, 4f, 7f)
                .texOffs(353, 81).addBox(-5f, 0.5f, -4.5f, 10f, 2f, 9f),
                PartPose.offsetAndRotation(0f, 4.68f, 0f, 0.15f, 0f, 0f));
        PartDefinition claw0 = clawBase.addOrReplaceChild("claw0", CubeListBuilder.create()
                .texOffs(99, 94).addBox(-1.5f, 0f, -1.5f, 3f, 7f, 3f),
                PartPose.offsetAndRotation(-3.6f, 2.16f, -2.88f, -0.45f, 0f, 0.4f));
        PartDefinition claw0b = claw0.addOrReplaceChild("claw0b", CubeListBuilder.create()
                .texOffs(91, 115).addBox(-1f, 0f, -1f, 2f, 6f, 2f),
                PartPose.offsetAndRotation(0f, 5.76f, 0f, 0.585f, 0f, -0.48f));
        PartDefinition claw0c = claw0b.addOrReplaceChild("claw0c", CubeListBuilder.create()
                .texOffs(350, 115).addBox(-0.5f, 0f, -0.5f, 1f, 5f, 1f),
                PartPose.offsetAndRotation(0f, 5.04f, 0f, 0.54f, 0f, -0.4f));
        PartDefinition claw1 = clawBase.addOrReplaceChild("claw1", CubeListBuilder.create()
                .texOffs(112, 94).addBox(-1.5f, 0f, -1.5f, 3f, 7f, 3f),
                PartPose.offsetAndRotation(3.6f, 2.16f, -2.88f, -0.45f, 0f, -0.4f));
        PartDefinition claw1b = claw1.addOrReplaceChild("claw1b", CubeListBuilder.create()
                .texOffs(100, 115).addBox(-1f, 0f, -1f, 2f, 6f, 2f),
                PartPose.offsetAndRotation(0f, 5.76f, 0f, 0.585f, 0f, 0.48f));
        PartDefinition claw1c = claw1b.addOrReplaceChild("claw1c", CubeListBuilder.create()
                .texOffs(355, 115).addBox(-0.5f, 0f, -0.5f, 1f, 5f, 1f),
                PartPose.offsetAndRotation(0f, 5.04f, 0f, 0.54f, 0f, 0.4f));
        PartDefinition claw2 = clawBase.addOrReplaceChild("claw2", CubeListBuilder.create()
                .texOffs(125, 94).addBox(-1.5f, 0f, -1.5f, 3f, 7f, 3f),
                PartPose.offsetAndRotation(0f, 2.16f, 3.6f, 0.55f, 0f, 0f));
        PartDefinition claw2b = claw2.addOrReplaceChild("claw2b", CubeListBuilder.create()
                .texOffs(109, 115).addBox(-1f, 0f, -1f, 2f, 6f, 2f),
                PartPose.offsetAndRotation(0f, 5.76f, 0f, -0.715f, 0f, 0f));
        PartDefinition claw2c = claw2b.addOrReplaceChild("claw2c", CubeListBuilder.create()
                .texOffs(360, 115).addBox(-0.5f, 0f, -0.5f, 1f, 5f, 1f),
                PartPose.offsetAndRotation(0f, 5.04f, 0f, -0.66f, 0f, 0f));
        PartDefinition hookLinkA = root.addOrReplaceChild("hook_link_a", CubeListBuilder.create()
                .texOffs(277, 105).addBox(-2.5f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(286, 105).addBox(1f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(476, 124).addBox(-1f, 0f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(485, 124).addBox(-1f, 5f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, -282.26f, 0f, 0f, 0f, 0f));
        PartDefinition hookLinkB = root.addOrReplaceChild("hook_link_b", CubeListBuilder.create()
                .texOffs(295, 105).addBox(-0.5f, 0f, -2.5f, 2f, 7f, 2f)
                .texOffs(304, 105).addBox(-0.5f, 0f, 1f, 2f, 7f, 2f)
                .texOffs(494, 124).addBox(-0.5f, 0f, -1f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(503, 124).addBox(-0.5f, 5f, -1f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, -282.26f, 0f, 0f, 0f, 0f));
        PartDefinition hipChain0 = hips.addOrReplaceChild("hip_chain_0", CubeListBuilder.create()
                .texOffs(313, 105).addBox(-2.5f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(322, 105).addBox(1f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(0, 130).addBox(-1f, 0f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(9, 130).addBox(-1f, 5f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(-7.2f, 1.44f, -6.48f, -0.1f, 0f, 0.2f));
        PartDefinition hipChain1 = hipChain0.addOrReplaceChild("hip_chain_1", CubeListBuilder.create()
                .texOffs(331, 105).addBox(-0.5f, 0f, -2.5f, 2f, 7f, 2f)
                .texOffs(340, 105).addBox(-0.5f, 0f, 1f, 2f, 7f, 2f)
                .texOffs(18, 130).addBox(-0.5f, 0f, -1f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(27, 130).addBox(-0.5f, 5f, -1f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, 4.68f, 0f, 0f, 0f, 0f));
        PartDefinition hipChain2 = hipChain1.addOrReplaceChild("hip_chain_2", CubeListBuilder.create()
                .texOffs(349, 105).addBox(-2.5f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(358, 105).addBox(1f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(36, 130).addBox(-1f, 0f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(45, 130).addBox(-1f, 5f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, 4.68f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 512, 512);
    }

    public ModelPart clawPart() {
        return clawBase;
    }

    /** цепочка частей от таза до запястья: рендерер по ней находит, где на самом деле рука с клешнёй */
    public ModelPart[] wristChain() {
        return new ModelPart[]{hips, torso, leftPauldron, leftArm, leftForearm, clawChain0};
    }

    /** то же, но до основания висящей клешни: туда она возвращается после броска */
    public ModelPart[] hangChain() {
        return new ModelPart[]{hips, torso, leftPauldron, leftArm, leftForearm, clawChain0, clawChain1, clawBase};
    }

    /** звено настоящей цепи хука: 0 и 1 повёрнуты друг к другу на 90° */
    public ModelPart hookLink(int i) {
        return (i & 1) == 0 ? hookLinkA : hookLinkB;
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
        // пока клешня летит на цепи, на руке её нет: рисует её рендерер там, где крюк
        final boolean thrown = entity.clawThrown();
        clawBase.visible = !thrown;
        clawChain0.visible = !thrown;
        clawChain1.visible = !thrown;
        hookLinkA.visible = false;
        hookLinkB.visible = false;
        final int state = entity.attackState();
        final float st = entity.stateTime(age - entity.tickCount);
        // насколько босс занят атакой: плавно гасит ходьбу и «дыхание»
        float busy = t > 0 ? keys(t, 0, 0, 6, 1, end - 10, 1, end, 0) : 0;
        if (state != AshenArchitectEntity.STATE_IDLE) busy = 1;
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
        final int state0 = entity.attackState();
        // клешня время от времени щёлкает (только когда босс спокоен)
        float pinch = (float) Math.pow(Math.max(0, Mth.sin(age * 0.07f)), 10) * (state0 == 0 && t <= 0 ? 1 : 0);
        claw0.zRot -= pinch * 0.45f;
        claw1.zRot += pinch * 0.45f;
        claw2.xRot -= pinch * 0.45f;
        head.yRot += headYaw * Mth.DEG_TO_RAD * 0.7f;
        head.xRot += headPitch * Mth.DEG_TO_RAD * 0.4f;

        // ---------- тяжёлый шаг: всё на синусах, без рывков ----------
        // прогулка даёт limbAmount около 0.2, погоня около 0.4: шаг должен быть виден в обоих случаях
        float walk = smooth(Math.min(limbAmount * 5.0f, 1.0f)) * (1 - busy);
        // 0.29 подобрано под длину ноги, чтобы ступни не скользили по полу
        float step = limbSwing * AshenArchitectEntity.STEP_K * Mth.TWO_PI;
        float sin = Mth.sin(step);
        float cos = Mth.cos(step);
        // Шаг колосса. Нога на опоре идёт назад ровно со скоростью тела (ступня не скользит), в воздухе
        // вскидывается вперёд и вверх и падает на землю, вбивая ступню. Левая и правая сдвинуты на пол-цикла.
        float uL = frac(limbSwing * AshenArchitectEntity.STEP_K);
        float uR = frac(uL + 0.5f);
        float[] gl = gait(uL);
        float[] gr = gait(uR);
        // gait: {угол бедра, угол ступни, опускание бедра, вес опоры 0..1, подъём 0..1}
        leftLeg.xRot += gl[0] * walk;
        leftFoot.xRot += gl[1] * walk;
        rightLeg.xRot += gr[0] * walk;
        rightFoot.xRot += gr[1] * walk;
        // таз опускается на столько, насколько просела опорная нога, чтобы ступни стояли на полу
        float support = gl[3] + gr[3];
        float drop = support > 0.01f ? (gl[2] * gl[3] + gr[2] * gr[3]) / support : 0;
        leftLeg.y += (gl[2] * gl[3] - gl[4] * 2.5f) * walk;
        rightLeg.y += (gr[2] * gr[3] - gr[4] * 2.5f) * walk;
        // толчок корпуса в момент, когда ступня вбита в землю
        float thud = plant(uL) + plant(uR);
        hips.y += (drop + thud * 1.6f) * walk;
        // вес переносится на опорную ногу: таз уходит в её сторону и наклоняется, плечи наклоняются обратно
        float sway = -Mth.cos(step - Mth.TWO_PI * (SWING_PART / 2));
        hips.x += sway * 1.5f * walk;
        hips.zRot += sway * 0.05f * walk;
        torso.zRot -= sway * 0.04f * walk;
        // таз и плечи крутятся навстречу друг другу
        hips.yRot -= Mth.sin(step - Mth.TWO_PI * (SWING_PART / 2)) * 0.07f * walk;
        torso.yRot += Mth.sin(step - Mth.TWO_PI * (SWING_PART / 2)) * 0.12f * walk;
        torso.xRot += (0.12f + 0.05f * (gl[4] + gr[4]) + thud * 0.05f) * walk;
        // голова держит взгляд, пока корпус качается
        head.yRot -= Mth.sin(step - Mth.TWO_PI * (SWING_PART / 2)) * 0.1f * walk;
        head.xRot -= (0.1f + thud * 0.05f) * walk;
        leftArm.xRot -= gl[0] * 0.5f * walk;
        rightArm.xRot -= gr[0] * 0.4f * walk;
        leftArm.zRot -= (gl[4] * 0.06f + thud * 0.03f) * walk;
        rightArm.zRot += (gr[4] * 0.06f + thud * 0.03f) * walk;
        leftPauldron.y += thud * 1.0f * walk;
        rightPauldron.y += thud * 1.0f * walk;
        for (ModelPart stack : new ModelPart[]{stackL, stackM, stackR}) stack.y += thud * 1.2f * walk;
        skirtF.xRot -= (0.1f - gl[4] * 0.1f - gr[4] * 0.1f) * walk + shake * 0.2f;
        skirtB.xRot += (0.1f + gl[4] * 0.1f + gr[4] * 0.1f) * walk + shake * 0.2f;
        skirtL.zRot -= (gl[4] * 0.14f + thud * 0.05f) * walk + Math.abs(shake) * 0.2f;
        skirtR.zRot += (gr[4] * 0.14f + thud * 0.05f) * walk + Math.abs(shake) * 0.2f;

        // ---------- удар молотом: присел, долгий замах, обрушил, задержал, поднялся ----------
        // углы посчитаны так, что боёк касается пола примерно в 6 блоках перед боссом
        if (t > 0) {
            float top = hit - 4;
            rightArm.xRot += at(hit, t, 0, 0, 7, -1.2f, top, -2.74f, hit, -1.35f, hit + 7, -1.35f, end, 0);
            rightArm.yRot += at(hit, t, 0, 0, top, -0.05f, hit, 0.37f, hit + 7, 0.37f, end, 0);
            rightArm.zRot += at(hit, t, 0, 0, top, -0.11f, hit, 0.15f, hit + 7, 0.15f, end, 0);
            rightForearm.xRot += at(hit, t, 0, 0, top, 0.1f, hit, 0.08f, hit + 7, 0.08f, end, 0);
            rightForearm.zRot += at(hit, t, 0, 0, top, 0.07f, hit, -0.02f, end, 0);
            hammer.xRot += at(hit, t, 0, 0, top, -0.34f, hit, -0.29f, hit + 7, -0.29f, end, 0);
            torso.xRot += at(hit, t, 0, 0, 7, 0.1f, top, -0.13f, hit, 0.95f, hit + 7, 0.9f, end, 0);
            torso.yRot += at(hit, t, 0, 0, top, 0.3f, hit, -0.6f, hit + 7, -0.55f, end, 0);
            hips.y += at(hit, t, 0, 0, 7, 3.0f, top, -2.0f, hit, 7.7f, hit + 7, 7.0f, end, 0) + shake * 1.5f;
            leftArm.xRot += at(hit, t, 0, 0, top, 0.4f, hit, -0.7f, hit + 7, -0.6f, end, 0);
            leftArm.zRot += at(hit, t, 0, 0, top, -0.4f, hit, -0.2f, end, 0);
            head.xRot += at(hit, t, 0, 0, top, -0.18f, hit, -0.1f, end, 0);
            head.yRot += at(hit, t, 0, 0, top, -0.2f, hit, 0.4f, end, 0);
            for (ModelPart stack : new ModelPart[]{stackL, stackM, stackR}) stack.y += shake * 2.0f;
        }

        // ---------- хук: замах, бросок клешни на цепи, подтягивание, захват лицом к лицу, удар по голове ----------
        float jaws = 0; // >0 клешня раскрыта, <0 сжата
        final int smash = AshenArchitectEntity.HOLD_SMASH;
        final int holdLen = AshenArchitectEntity.HOLD_LEN;
        final int slam = AshenArchitectEntity.ROAR_SLAM;
        final int roarLen = AshenArchitectEntity.ROAR_LEN;
        float after = 0; // тиков после удара: цепи ещё качаются
        float coming = 0; // сколько ещё длится атака
        if (state == AshenArchitectEntity.STATE_WINDUP || state == AshenArchitectEntity.STATE_FLIGHT
                || state == AshenArchitectEntity.STATE_RETRACT || state == AshenArchitectEntity.STATE_PULL
                || state == AshenArchitectEntity.STATE_ZIP) {
            float ex = 0, cock = 0; // 1 = клешня вытянута вперёд / отведена назад для броска
            if (state == AshenArchitectEntity.STATE_WINDUP
                    || (state == AshenArchitectEntity.STATE_ZIP && st < AshenArchitectEntity.ZIP_LAUNCH)) {
                cock = smooth(Math.min(st / (state == AshenArchitectEntity.STATE_ZIP ? AshenArchitectEntity.ZIP_LAUNCH : AshenArchitectEntity.WINDUP), 1));
                jaws = 1;
            } else if (state == AshenArchitectEntity.STATE_FLIGHT) {
                ex = smooth(Math.min(st / 3.0f, 1));
                cock = 1 - ex;
                jaws = 1;
            } else if (state == AshenArchitectEntity.STATE_RETRACT) {
                ex = 1 - smooth(Math.min(st / AshenArchitectEntity.RETRACT, 1));
                jaws = ex;
            } else {
                ex = 1;
                jaws = -1;
            }
            leftArm.xRot += ex * -1.31f + cock * 0.2f;
            leftArm.yRot += ex * 0.48f + cock * 0.25f;
            leftArm.zRot += ex * 0.31f - cock * 0.05f;
            leftForearm.xRot += ex * 0.27f + cock * 0.9f;
            leftForearm.zRot += cock * 0.8f;
            torso.yRot += cock * 0.25f - ex * 0.1f;
            torso.xRot += ex * 0.12f;
            head.xRot -= ex * 0.1f;
        } else if (state == AshenArchitectEntity.STATE_HOLD) {
            // схватил: наклонился лицом к жертве, поднял молот и бьёт по голове
            float b = smooth(Mth.clamp(st / 16.0f, 0, 1));
            float r = 1 - smooth(Mth.clamp((st - smash - 8) / (float) (holdLen - smash - 8), 0, 1));
            after = Math.max(st - smash, 0);
            if (after > 0) {
                shake = (float) Math.exp(-after / 4.0f) * Mth.sin(after * 1.2f) * r;
                since = after;
            }
            leftArm.xRot += r * Mth.lerp(b, -1.31f, -1.51f);
            leftArm.yRot += r * Mth.lerp(b, 0.48f, 0.51f);
            leftArm.zRot += r * Mth.lerp(b, 0.31f, 0.27f);
            leftForearm.xRot += r * Mth.lerp(b, 0.27f, 0.31f);
            torso.xRot += r * (0.12f + 0.38f * b);
            hips.y += r * 3.0f * b + shake * 1.5f;
            head.xRot += r * (-0.1f - 0.1f * b);
            rightArm.xRot += r * at(smash, st, 0, 0, 18, 0, 36, -2.77f, smash, -1.97f, holdLen, -1.97f);
            rightArm.yRot += r * at(smash, st, 0, 0, 18, 0, 36, 0.17f, smash, -0.44f, holdLen, -0.44f);
            rightArm.zRot += r * at(smash, st, 0, 0, 18, 0, 36, 0.25f, smash, 0.2f, holdLen, 0.2f);
            rightForearm.xRot += r * at(smash, st, 0, 0, 18, 0, 36, -0.38f, smash, 0.39f, holdLen, 0.39f);
            rightForearm.zRot += r * at(smash, st, 0, 0, 18, 0, 36, -0.21f, smash, 0.01f, holdLen, 0.01f);
            hammer.xRot += r * at(smash, st, 0, 0, 18, 0, 36, -0.27f, smash, -0.44f, holdLen, -0.44f);
            jaws = st < smash ? -1 : -1 + smooth(Mth.clamp((st - smash) / 6.0f, 0, 1)) * 1.8f;
            for (ModelPart stack : new ModelPart[]{stackL, stackM, stackR}) stack.y += shake * 2.0f;
            coming = holdLen - st;
        } else if (state == AshenArchitectEntity.STATE_ROAR) {
            // рык между фазами: руки вверх, дрожь, потом обрушивается на землю
            after = Math.max(st - slam, 0);
            if (after > 0) {
                shake = (float) Math.exp(-after / 5.0f) * Mth.sin(after * 1.1f) * Math.max(0, 1 - after / 25.0f);
                since = after;
            }
            float tremble = st > 14 && st < slam ? Mth.sin(st * 1.9f) : 0;
            leftArm.xRot += at(slam, st, 0, 0, 14, -2.4f, 36, -2.4f, slam, -0.7f, 52, -0.6f, roarLen, 0);
            leftArm.zRot += at(slam, st, 0, 0, 14, 0.2f, 36, 0.2f, slam, -0.2f, roarLen, 0);
            leftForearm.xRot += at(slam, st, 0, 0, 14, 0.04f, 36, 0.04f, slam, 0.3f, roarLen, 0);
            rightArm.xRot += at(slam, st, 0, 0, 14, -2.51f, 36, -2.51f, slam, -1.35f, 52, -1.3f, roarLen, 0);
            rightArm.yRot += at(slam, st, 0, 0, 14, 0.17f, 36, 0.17f, slam, 0.37f, roarLen, 0);
            rightArm.zRot += at(slam, st, 0, 0, 14, -0.15f, 36, -0.15f, slam, 0.15f, roarLen, 0);
            rightForearm.xRot += at(slam, st, 0, 0, 14, 0.21f, 36, 0.21f, slam, 0.08f, roarLen, 0);
            hammer.xRot += at(slam, st, 0, 0, 14, -0.14f, 36, -0.14f, slam, -0.29f, roarLen, 0);
            torso.xRot += at(slam, st, 0, 0, 14, -0.3f, 36, -0.35f, slam, 0.9f, 52, 0.85f, roarLen, 0) + tremble * 0.02f;
            hips.y += at(slam, st, 0, 0, 14, -1.0f, 36, -1.0f, slam, 7.0f, 52, 6.5f, roarLen, 0) + shake * 2.0f;
            head.xRot += at(slam, st, 0, 0, 14, -0.5f, 36, -0.55f, slam, -0.35f, 52, -0.5f, roarLen, 0);
            jaws = at(-1, st, 0, 0, 14, 0.8f, slam, 0.8f, slam + 6, -0.3f, roarLen, 0);
            for (ModelPart stack : new ModelPart[]{stackL, stackM, stackR}) stack.y += shake * 3.0f + tremble * 0.6f;
            coming = roarLen - st;
        } else if (state == AshenArchitectEntity.STATE_SWEEP) {
            // вихрь: присел, раскинул руки с молотом и клешнёй, корпус крутит сам босс
            final int sl = AshenArchitectEntity.SWEEP_LEN;
            float spread = at(-1, st, 0, 0, 14, 1, sl - 14, 1, sl, 0);
            leftArm.zRot -= 1.25f * spread;
            leftArm.xRot += 0.1f * spread;
            leftForearm.xRot += 0.35f * spread;
            rightArm.zRot += 1.25f * spread;
            rightArm.xRot += 0.1f * spread;
            rightForearm.xRot += 0.35f * spread;
            torso.xRot += 0.18f * spread;
            hips.y += at(-1, st, 0, 0, 12, 3.5f, 20, 2.5f, sl - 14, 2.5f, sl, 0);
            head.xRot -= 0.1f * spread;
            jaws = spread;
            coming = sl - st;
        } else if (state == AshenArchitectEntity.STATE_BLAST) {
            // выдох огня: откинулся назад, набрал жар и рванулся вперёд
            final int bf = AshenArchitectEntity.BLAST_FROM;
            final int bt = AshenArchitectEntity.BLAST_TO;
            final int bl = AshenArchitectEntity.BLAST_LEN;
            torso.xRot += at(-1, st, 0, 0, bf - 4, -0.45f, bf, 0.3f, bt, 0.25f, bl, 0);
            head.xRot += at(-1, st, 0, 0, bf - 4, -0.4f, bf, 0.25f, bt, 0.2f, bl, 0);
            hips.y += at(-1, st, 0, 0, bf - 4, -2.0f, bf, 3.0f, bt, 3.0f, bl, 0);
            leftArm.xRot += at(-1, st, 0, 0, bf - 4, 0.5f, bf, -0.6f, bt, -0.6f, bl, 0);
            rightArm.xRot += at(-1, st, 0, 0, bf - 4, 0.5f, bf, -0.4f, bt, -0.4f, bl, 0);
            leftArm.zRot -= at(-1, st, 0, 0, bf - 4, 0.3f, bt, 0.3f, bl, 0);
            rightArm.zRot += at(-1, st, 0, 0, bf - 4, 0.3f, bt, 0.3f, bl, 0);
            jaws = at(-1, st, 0, 0, bf - 4, 0.7f, bt, 0.7f, bl, 0);
            for (ModelPart stack : new ModelPart[]{stackL, stackM, stackR}) stack.y += (st > bf && st < bt ? Mth.sin(st * 2.3f) * 1.2f : 0);
            coming = bl - st;
        } else if (state == AshenArchitectEntity.STATE_STUN) {
            // оглушён: упал на колено, голова и руки обвисли, горнило нараспашку
            final int ul = AshenArchitectEntity.STUN_LEN;
            float k = at(-1, st, 0, 0, 10, 1, ul - 10, 1, ul, 0);
            hips.y += 9.0f * k;
            leftLeg.xRot -= 0.9f * k;
            rightLeg.xRot -= 0.9f * k;
            leftFoot.xRot += 0.72f * k;
            rightFoot.xRot += 0.72f * k;
            leftLeg.y += 9.3f * k;
            rightLeg.y += 9.3f * k;
            torso.xRot += 0.55f * k;
            head.xRot += 0.65f * k + Mth.sin(st * 0.15f) * 0.03f;
            leftArm.xRot += 0.5f * k;
            rightArm.xRot += 0.4f * k;
            hammer.xRot += 0.3f * k;
            jaws = -0.3f * k;
            for (ModelPart stack : new ModelPart[]{stackL, stackM, stackR}) stack.y += Mth.sin(st * 0.7f) * 0.6f * k;
            coming = ul - st;
        } else if (state == AshenArchitectEntity.STATE_FORGE) {
            // кует: присел, левой держит заготовку, правой колотит молотом по наковальне перед собой
            final int fl = AshenArchitectEntity.FORGE_LEN;
            final int fp = AshenArchitectEntity.FORGE_PERIOD;
            float on = at(-1, st, 0, 0, 12, 1, fl - 10, 1, fl, 0);
            // 1 = молот поднят, 0 = ударил; падает с ускорением, поднимается плавно
            float h = at(10, st % fp, 0, 1, 10, 0, fp, 1);
            rightArm.xRot += Mth.lerp(h, -1.35f, -2.74f) * on;
            rightArm.yRot += Mth.lerp(h, 0.37f, -0.05f) * on;
            rightArm.zRot += Mth.lerp(h, 0.15f, -0.11f) * on;
            rightForearm.xRot += Mth.lerp(h, 0.08f, 0.1f) * on;
            hammer.xRot += Mth.lerp(h, -0.29f, -0.34f) * on;
            torso.xRot += Mth.lerp(h, 0.45f, 0.1f) * on;
            hips.y += (4.0f + (1 - h) * 2.0f) * on;
            leftArm.xRot -= 0.8f * on;
            leftArm.zRot -= 0.1f * on;
            head.xRot += 0.3f * on;
            jaws = -0.5f * on;
            coming = fl - st;
        } else if (state == AshenArchitectEntity.STATE_RAIN) {
            // шлак с неба: поднял руки к потолку и держит, пока падает
            final int rl = AshenArchitectEntity.RAIN_LEN;
            final int r0 = rl - 24, r1 = rl - 8;
            float tremble = st > 14 && st < r0 ? Mth.sin(st * 1.9f) : 0;
            leftArm.xRot += at(-1, st, 0, 0, 16, -2.4f, r0, -2.4f, r1, -0.5f, rl, 0);
            leftArm.zRot += at(-1, st, 0, 0, 16, 0.2f, r0, 0.2f, r1, -0.1f, rl, 0);
            leftForearm.xRot += at(-1, st, 0, 0, 16, 0.04f, r0, 0.04f, rl, 0);
            rightArm.xRot += at(-1, st, 0, 0, 16, -2.51f, r0, -2.51f, r1, -1.0f, rl, 0);
            rightArm.yRot += at(-1, st, 0, 0, 16, 0.17f, r0, 0.17f, rl, 0);
            rightArm.zRot += at(-1, st, 0, 0, 16, -0.15f, r0, -0.15f, rl, 0);
            rightForearm.xRot += at(-1, st, 0, 0, 16, 0.21f, r0, 0.21f, rl, 0);
            hammer.xRot += at(-1, st, 0, 0, 16, -0.14f, r0, -0.14f, rl, 0);
            torso.xRot += at(-1, st, 0, 0, 16, -0.32f, r0, -0.32f, r1, 0.2f, rl, 0) + tremble * 0.02f;
            hips.y += at(-1, st, 0, 0, 16, -1.0f, r0, -1.0f, r1, 3.0f, rl, 0);
            head.xRot += at(-1, st, 0, 0, 16, -0.5f, r0, -0.5f, rl, 0);
            jaws = at(-1, st, 0, 0, 16, 0.8f, r0, 0.8f, r1, 0, rl, 0);
            for (ModelPart stack : new ModelPart[]{stackL, stackM, stackR}) stack.y += tremble * 0.6f;
            coming = rl - st;
        }
        claw0.zRot += jaws * 0.4f;
        claw1.zRot -= jaws * 0.4f;
        claw2.xRot += jaws * 0.4f;

        // ---------- горнило «дышит»: рёбра расходятся, на ударе раскрываются ----------
        float open = (0.5f + 0.5f * breath) * 0.06f + (t > 0 ? at(hit, t, 0, 0, hit - 4, 0.3f, hit, 0.05f, end, 0) : 0)
                + (state == AshenArchitectEntity.STATE_HOLD ? at(-1, st, 0, 0, 24, 0.05f, 38, 0.3f, smash, 0.05f, holdLen, 0) : 0)
                + (state == AshenArchitectEntity.STATE_ROAR ? at(-1, st, 0, 0, 14, 0.35f, 40, 0.35f, roarLen, 0) : 0)
                + (state == AshenArchitectEntity.STATE_BLAST ? at(-1, st, 0, 0, AshenArchitectEntity.BLAST_FROM - 4, 0.45f, AshenArchitectEntity.BLAST_TO, 0.45f, AshenArchitectEntity.BLAST_LEN, 0) : 0)
                + (state == AshenArchitectEntity.STATE_STUN ? at(-1, st, 0, 0, 10, 0.5f, AshenArchitectEntity.STUN_LEN - 10, 0.5f, AshenArchitectEntity.STUN_LEN, 0) : 0)
                + (state == AshenArchitectEntity.STATE_FORGE ? 0.25f : 0)
                + (state == AshenArchitectEntity.STATE_RAIN ? at(-1, st, 0, 0, 16, 0.4f, AshenArchitectEntity.RAIN_LEN - 24, 0.4f, AshenArchitectEntity.RAIN_LEN, 0) : 0);
        for (ModelPart rib : new ModelPart[]{ribL0, ribL1, ribL2}) rib.yRot -= open;
        for (ModelPart rib : new ModelPart[]{ribR0, ribR1, ribR2}) rib.yRot += open;

        // ---------- цепи: волна бежит по звеньям, на шаге и ударе раскачиваются сильнее ----------
        float armPitch = leftArm.xRot - leftArm.getInitialPose().xRot + leftForearm.xRot - leftForearm.getInitialPose().xRot;
        float armRoll = leftArm.zRot - leftArm.getInitialPose().zRot;
        float torsoPitch = torso.xRot - torso.getInitialPose().xRot;
        // сколько тиков осталось до конца атаки: волна по цепям успевает затухнуть
        float left = t > 0 ? end - t : coming;
        // цепь клешни свисает вниз под действием тяжести, что бы ни делала рука
        clawChain0.xRot -= (armPitch + torsoPitch) * 0.9f;
        clawChain0.zRot -= armRoll * 0.9f;
        clawChain1.xRot -= (armPitch + torsoPitch) * 0.1f;
        swing(age, step, walk, since, left, 2.6f, 1, clawChain0, clawChain1);
        swing(age, step, walk, since, left, 4.2f, -1, hipChain0, hipChain1, hipChain2);

        // ---------- смерть: колосс оседает ----------
        if (entity.deathTime > 0) {
            float d = smooth(Math.min(1, entity.deathTime / 20.0f));
            hips.y += 12 * d;
            torso.xRot += 0.7f * d;
            head.xRot += 0.5f * d;
            leftArm.zRot -= 0.3f * d;
            rightArm.zRot += 0.3f * d;
        }
    }

    private static final float SWING_PART = AshenArchitectEntity.STEP_SWING;
    // размеры в единицах модели: бедро-лодыжка и лодыжка-подошва (по модели)
    private static final float HIP_ANKLE = 15.12f;
    private static final float ANKLE_SOLE = 10.0f;
    private static final float FLAT = 0.8f; // какую долю наклона ноги ступня гасит, оставаясь плоской
    private static final float REACH_FRONT = 10.8f; // куда ступня ставится вперёд от бедра
    private static final float REACH_BACK = -12.2f; // и где отрывается сзади

    private static float frac(float x) {
        return x - (float) Math.floor(x);
    }

    /** вперёд от бедра, при угле бедра a (ступня наклонена на a*(1-FLAT)) */
    private static float soleZ(float a) {
        return -(HIP_ANKLE * Mth.sin(a) + ANKLE_SOLE * Mth.sin(a * (1 - FLAT)));
    }

    /** на сколько ступня ниже бедра при угле a: чтобы поставить её на землю, бедро надо опустить на (полная длина - это) */
    private static float soleDepth(float a) {
        return HIP_ANKLE * Mth.cos(a) + ANKLE_SOLE * Mth.cos(a * (1 - FLAT));
    }

    /** угол бедра, при котором подошва оказывается на z единиц впереди бедра (метод Ньютона, функция монотонна) */
    private static float angleFor(float z) {
        float a = -z / (HIP_ANKLE + ANKLE_SOLE * (1 - FLAT));
        for (int i = 0; i < 4; i++) {
            float h = 1.0E-3f;
            float d = (soleZ(a + h) - soleZ(a)) / h;
            a -= (soleZ(a) - z) / d;
        }
        return a;
    }

    /**
     * Одна нога, фаза 0..1. +xRot отводит ступню назад.
     * Возвращает {угол бедра, угол ступни, опускание бедра, вес опоры, подъём ноги}.
     */
    private static float[] gait(float u) {
        float lowest = HIP_ANKLE + ANKLE_SOLE;
        float aFront = angleFor(REACH_FRONT);
        float aBack = angleFor(REACH_BACK);
        float a;
        float weight;
        float lift;
        if (u >= SWING_PART) {
            // опора: подошва едет назад по прямой, как пол под ногой
            float s = (u - SWING_PART) / (1 - SWING_PART);
            a = angleFor(Mth.lerp(s, REACH_FRONT, REACH_BACK));
            weight = 1;
            lift = 0;
        } else {
            // мах: поднимается неспешно, высоко вскидывается вперёд, падает быстро
            float s = u / SWING_PART;
            float e = s * s * (3 - 2 * s);
            a = Mth.lerp(e, aBack, aFront) - 0.5f * Mth.sin(Mth.PI * (float) Math.pow(s, 0.8f));
            float up = smooth(Mth.clamp(s / 0.3f, 0, 1));
            float down = smooth(Mth.clamp((1 - s) / 0.22f, 0, 1));
            weight = 1 - Math.min(up, down);
            lift = Mth.sin(Mth.PI * Mth.clamp((s - 0.05f) / 0.9f, 0, 1));
        }
        float drop = lowest - soleDepth(a);
        return new float[]{a, -a * FLAT, drop, weight, lift};
    }

    /** короткий импульс сразу после того, как ступня встала на землю */
    private static float plant(float u) {
        float w = (u - SWING_PART) / 0.12f;
        return w >= 0 && w < 1 ? (1 - w) * (1 - w) : 0;
    }

    private static void swing(float age, float step, float walk, float since, float left, float seed, int side,
                              ModelPart... links) {
        for (int i = 0; i < links.length; i++) {
            float x = Mth.sin(age * 0.11f - i * 0.6f + seed) * 0.07f + Mth.sin(step * 2 - i * 0.75f + seed) * 0.13f * walk;
            float z = Mth.cos(age * 0.085f - i * 0.55f + seed) * 0.055f + Mth.cos(step - i * 0.6f + seed) * 0.07f * walk;
            // волна от удара доходит до нижних звеньев с задержкой
            float late = since - i * 0.8f;
            if (left > 0 && late > 0) {
                float wave = (float) Math.exp(-late / 7.0f) * Mth.sin(late * 0.75f)
                        * Math.min(1, left / 8.0f);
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

    private static float keys(float t, float... k) {
        return at(-1, t, k);
    }

    /** ключевые кадры парами (тик, значение); отрезок, кончающийся ударом (тик impact), разгоняется */
    private static float at(float impact, float t, float... k) {
        if (t <= k[0]) return k[1];
        for (int i = 2; i < k.length; i += 2) {
            if (t <= k[i]) {
                float u = (t - k[i - 2]) / (k[i] - k[i - 2]);
                u = k[i] == impact ? u * u * u : smooth(u);
                return k[i - 1] + (k[i + 1] - k[i - 1]) * u;
            }
        }
        return k[k.length - 1];
    }
}
