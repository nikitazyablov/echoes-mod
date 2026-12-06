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
    private final ModelPart leftKnee;
    private final ModelPart rightLeg;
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
    private final ModelPart eyeL;
    private final ModelPart lidL;
    private final ModelPart eyeR;
    private final ModelPart lidR;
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
    private final ModelPart armChain0;
    private final ModelPart armChain1;
    private final ModelPart armChain2;
    private final ModelPart armChain3;
    private final ModelPart armChain4;
    private final ModelPart shoulderChain0;
    private final ModelPart shoulderChain1;
    private final ModelPart shoulderChain2;
    private final ModelPart shoulderChain3;
    private final ModelPart hipChain0;
    private final ModelPart hipChain1;
    private final ModelPart hipChain2;
    private final ModelPart rubble0;
    private final ModelPart rubble1;
    private final ModelPart rubble2;

    public ArchitectModel(ModelPart root) {
        this.root = root;
        leftLeg = root.getChild("left_leg");
        leftKnee = leftLeg.getChild("left_knee");
        rightLeg = root.getChild("right_leg");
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
        eyeL = head.getChild("eye_l");
        lidL = head.getChild("lid_l");
        eyeR = head.getChild("eye_r");
        lidR = head.getChild("lid_r");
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
        clawBase = leftForearm.getChild("claw_base");
        claw0 = clawBase.getChild("claw0");
        claw0b = claw0.getChild("claw0b");
        claw0c = claw0b.getChild("claw0c");
        claw1 = clawBase.getChild("claw1");
        claw1b = claw1.getChild("claw1b");
        claw1c = claw1b.getChild("claw1c");
        claw2 = clawBase.getChild("claw2");
        claw2b = claw2.getChild("claw2b");
        claw2c = claw2b.getChild("claw2c");
        armChain0 = leftForearm.getChild("arm_chain_0");
        armChain1 = armChain0.getChild("arm_chain_1");
        armChain2 = armChain1.getChild("arm_chain_2");
        armChain3 = armChain2.getChild("arm_chain_3");
        armChain4 = armChain3.getChild("arm_chain_4");
        shoulderChain0 = leftPauldron.getChild("shoulder_chain_0");
        shoulderChain1 = shoulderChain0.getChild("shoulder_chain_1");
        shoulderChain2 = shoulderChain1.getChild("shoulder_chain_2");
        shoulderChain3 = shoulderChain2.getChild("shoulder_chain_3");
        hipChain0 = hips.getChild("hip_chain_0");
        hipChain1 = hipChain0.getChild("hip_chain_1");
        hipChain2 = hipChain1.getChild("hip_chain_2");
        rubble0 = torso.getChild("rubble0");
        rubble1 = torso.getChild("rubble1");
        rubble2 = torso.getChild("rubble2");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(409, 31).addBox(-3f, -0.5f, -3f, 6f, 10f, 6f)
                .texOffs(56, 96).addBox(-3.5f, 0.5f, -3.5f, 7f, 6f, 3f)
                .texOffs(332, 83).addBox(-3.5f, 6.5f, -4f, 7f, 2f, 8f)
                .texOffs(277, 50).addBox(-3.5f, 9.5f, -4.5f, 7f, 7f, 8f)
                .texOffs(183, 31).addBox(-4.5f, 15f, -5f, 9f, 7f, 10f)
                .texOffs(236, 67).addBox(-4.5f, 19.5f, -5.5f, 10f, 2f, 11f, new CubeDeformation(0.02f))
                .texOffs(434, 31).addBox(-5f, 21f, -6.5f, 10f, 4f, 12f)
                .texOffs(91, 117).addBox(-4.5f, 22.5f, -9.5f, 2f, 2f, 3f)
                .texOffs(447, 107).addBox(-1f, 22.5f, -10f, 2f, 2f, 4f)
                .texOffs(102, 117).addBox(2f, 22.5f, -9.5f, 2f, 2f, 3f)
                .texOffs(113, 117).addBox(-0.5f, 16f, -5.5f, 1f, 4f, 1f),
                PartPose.offsetAndRotation(7.2f, -1.34f, 1.44f, 0f, -0.14f, -0.07f));
        PartDefinition leftKnee = leftLeg.addOrReplaceChild("left_knee", CubeListBuilder.create()
                .texOffs(117, 107).addBox(-1.5f, -3.5f, -1.5f, 3f, 5f, 3f)
                .texOffs(118, 117).addBox(-0.5f, -6f, -0.5f, 2f, 3f, 2f, new CubeDeformation(0.02f))
                .texOffs(404, 124).addBox(-0.5f, -8f, -0.5f, 1f, 2f, 1f),
                PartPose.offsetAndRotation(0f, 10.08f, -3.6f, 0.75f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(479, 31).addBox(-3f, -0.5f, -3f, 6f, 10f, 6f)
                .texOffs(77, 96).addBox(-3.5f, 0.5f, -3.5f, 7f, 6f, 3f)
                .texOffs(363, 83).addBox(-3.5f, 6.5f, -4f, 7f, 2f, 8f)
                .texOffs(308, 50).addBox(-3.5f, 9.5f, -4.5f, 7f, 7f, 8f)
                .texOffs(222, 31).addBox(-4.5f, 15f, -5f, 9f, 7f, 10f)
                .texOffs(279, 67).addBox(-4.5f, 19.5f, -5.5f, 10f, 2f, 11f, new CubeDeformation(0.02f))
                .texOffs(0, 50).addBox(-5f, 21f, -6.5f, 10f, 4f, 12f)
                .texOffs(127, 117).addBox(-4.5f, 22.5f, -9.5f, 2f, 2f, 3f)
                .texOffs(460, 107).addBox(-1f, 22.5f, -10f, 2f, 2f, 4f)
                .texOffs(138, 117).addBox(2f, 22.5f, -9.5f, 2f, 2f, 3f)
                .texOffs(149, 117).addBox(-0.5f, 16f, -5.5f, 1f, 4f, 1f),
                PartPose.offsetAndRotation(-7.2f, -1.34f, 1.44f, 0f, 0.14f, 0.07f));
        PartDefinition rightKnee = rightLeg.addOrReplaceChild("right_knee", CubeListBuilder.create()
                .texOffs(130, 107).addBox(-1.5f, -3.5f, -1.5f, 3f, 5f, 3f)
                .texOffs(154, 117).addBox(-0.5f, -6f, -0.5f, 2f, 3f, 2f, new CubeDeformation(0.02f))
                .texOffs(409, 124).addBox(-0.5f, -8f, -0.5f, 1f, 2f, 1f),
                PartPose.offsetAndRotation(0f, 10.08f, -3.6f, 0.75f, 0f, 0f));
        PartDefinition hips = root.addOrReplaceChild("hips", CubeListBuilder.create()
                .texOffs(339, 50).addBox(-8f, -2f, -5f, 16f, 5f, 10f)
                .texOffs(117, 67).addBox(-8.5f, -3f, -6f, 18f, 2f, 12f)
                .texOffs(178, 67).addBox(-3.5f, -8f, -3f, 7f, 7f, 7f, new CubeDeformation(0.02f))
                .texOffs(414, 124).addBox(-0.5f, -7f, -3.5f, 2f, 2f, 1f)
                .texOffs(421, 124).addBox(-0.5f, -5f, -3.5f, 2f, 2f, 1f)
                .texOffs(334, 107).addBox(-2f, -1.5f, -6.5f, 5f, 5f, 2f),
                PartPose.offsetAndRotation(0f, -2.78f, 0.72f, 0f, 0f, 0f));
        PartDefinition skirtF = hips.addOrReplaceChild("skirt_f", CubeListBuilder.create()
                .texOffs(322, 67).addBox(-2.5f, 0f, -0.5f, 5f, 11f, 2f)
                .texOffs(163, 117).addBox(-3f, 0f, -1f, 6f, 3f, 2f, new CubeDeformation(0.02f))
                .texOffs(347, 117).addBox(-2f, 10f, -1f, 4f, 2f, 2f),
                PartPose.offsetAndRotation(0f, 2.16f, -5.76f, -0.1f, 0f, 0f));
        PartDefinition skirtL = hips.addOrReplaceChild("skirt_l", CubeListBuilder.create()
                .texOffs(394, 83).addBox(-2f, 0f, -0.5f, 5f, 8f, 2f)
                .texOffs(180, 117).addBox(-2.5f, 0f, -1f, 5f, 3f, 2f, new CubeDeformation(0.02f))
                .texOffs(360, 117).addBox(-1.5f, 7f, -1f, 3f, 2f, 2f),
                PartPose.offsetAndRotation(6.48f, 2.16f, -4.32f, -0.1f, 0f, -0.18f));
        PartDefinition skirtR = hips.addOrReplaceChild("skirt_r", CubeListBuilder.create()
                .texOffs(409, 83).addBox(-2f, 0f, -0.5f, 5f, 8f, 2f)
                .texOffs(195, 117).addBox(-2.5f, 0f, -1f, 5f, 3f, 2f, new CubeDeformation(0.02f))
                .texOffs(371, 117).addBox(-1.5f, 7f, -1f, 3f, 2f, 2f),
                PartPose.offsetAndRotation(-6.48f, 2.16f, -4.32f, -0.1f, 0f, 0.18f));
        PartDefinition skirtB = hips.addOrReplaceChild("skirt_b", CubeListBuilder.create()
                .texOffs(373, 67).addBox(-5f, 0f, -0.5f, 10f, 10f, 2f)
                .texOffs(210, 117).addBox(-5.5f, 0f, -1f, 11f, 3f, 2f, new CubeDeformation(0.02f))
                .texOffs(382, 117).addBox(-4.5f, 8.5f, -1f, 9f, 2f, 2f),
                PartPose.offsetAndRotation(0f, 2.16f, 5.76f, 0.18f, 0f, 0f));
        PartDefinition torso = hips.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(398, 67).addBox(-17.5f, -17.5f, -3.5f, 35f, 5f, 7f)
                .texOffs(392, 0).addBox(-8f, -8.5f, -6.5f, 16f, 6f, 12f)
                .texOffs(392, 50).addBox(-8.5f, -4.5f, -7f, 18f, 2f, 13f, new CubeDeformation(0.02f))
                .texOffs(67, 0).addBox(-13f, -18f, -7f, 26f, 10f, 15f)
                .texOffs(0, 31).addBox(-10f, -22.5f, -3f, 20f, 6f, 12f)
                .texOffs(0, 83).addBox(-7f, -24.5f, 0f, 15f, 3f, 9f, new CubeDeformation(0.02f))
                .texOffs(261, 31).addBox(-13.5f, -9.5f, -7.5f, 27f, 2f, 15f)
                .texOffs(337, 67).addBox(-3f, -16f, -8f, 6f, 12f, 1f)
                .texOffs(237, 117).addBox(-1.5f, -12f, -8.5f, 3f, 4f, 1f)
                .texOffs(405, 117).addBox(-4.5f, -15f, -7.5f, 2f, 3f, 1f)
                .texOffs(246, 117).addBox(3f, -8.5f, -7.5f, 2f, 4f, 1f, new CubeDeformation(0.02f))
                .texOffs(412, 117).addBox(-0.5f, -4.5f, -7f, 2f, 3f, 1f)
                .texOffs(45, 50).addBox(3f, -17.5f, -9.5f, 2f, 14f, 2f)
                .texOffs(98, 96).addBox(5f, -17.5f, -8.5f, 7f, 7f, 2f)
                .texOffs(349, 107).addBox(5f, -10f, -8.5f, 6f, 5f, 2f)
                .texOffs(428, 124).addBox(5f, -11f, -9f, 7f, 1f, 2f, new CubeDeformation(0.02f))
                .texOffs(54, 50).addBox(-5f, -17.5f, -9.5f, 2f, 14f, 2f)
                .texOffs(117, 96).addBox(-12f, -17.5f, -8.5f, 7f, 7f, 2f)
                .texOffs(366, 107).addBox(-11f, -10f, -8.5f, 6f, 5f, 2f)
                .texOffs(447, 124).addBox(-12f, -11f, -9f, 7f, 1f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, -5.76f, 0f, 0.2f, 0f, 0f));
        PartDefinition ribL0 = torso.addOrReplaceChild("rib_l0", CubeListBuilder.create()
                .texOffs(419, 117).addBox(-4.5f, -0.5f, -0.5f, 5f, 2f, 2f)
                .texOffs(42, 129).addBox(-5f, -0.5f, -0.5f, 1f, 1f, 1f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(4.32f, -15.12f, -9f, 0f, 0f, 0.24f));
        PartDefinition ribR0 = torso.addOrReplaceChild("rib_r0", CubeListBuilder.create()
                .texOffs(434, 117).addBox(-0.5f, -0.5f, -0.5f, 5f, 2f, 2f)
                .texOffs(47, 129).addBox(4.5f, -0.5f, -0.5f, 1f, 1f, 1f),
                PartPose.offsetAndRotation(-4.32f, -15.12f, -9f, 0f, 0f, -0.24f));
        PartDefinition ribL1 = torso.addOrReplaceChild("rib_l1", CubeListBuilder.create()
                .texOffs(449, 117).addBox(-4.5f, -0.5f, -0.5f, 5f, 2f, 2f)
                .texOffs(52, 129).addBox(-5f, -0.5f, -0.5f, 1f, 1f, 1f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(4.32f, -11.52f, -9f, 0f, 0f, 0.24f));
        PartDefinition ribR1 = torso.addOrReplaceChild("rib_r1", CubeListBuilder.create()
                .texOffs(464, 117).addBox(-0.5f, -0.5f, -0.5f, 5f, 2f, 2f)
                .texOffs(57, 129).addBox(4.5f, -0.5f, -0.5f, 1f, 1f, 1f),
                PartPose.offsetAndRotation(-4.32f, -11.52f, -9f, 0f, 0f, -0.24f));
        PartDefinition ribL2 = torso.addOrReplaceChild("rib_l2", CubeListBuilder.create()
                .texOffs(479, 117).addBox(-4.5f, -0.5f, -0.5f, 5f, 2f, 2f)
                .texOffs(62, 129).addBox(-5f, -0.5f, -0.5f, 1f, 1f, 1f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(4.32f, -7.92f, -9f, 0f, 0f, 0.24f));
        PartDefinition ribR2 = torso.addOrReplaceChild("rib_r2", CubeListBuilder.create()
                .texOffs(494, 117).addBox(-0.5f, -0.5f, -0.5f, 5f, 2f, 2f)
                .texOffs(67, 129).addBox(4.5f, -0.5f, -0.5f, 1f, 1f, 1f),
                PartPose.offsetAndRotation(-4.32f, -7.92f, -9f, 0f, 0f, -0.24f));
        PartDefinition stackL = torso.addOrReplaceChild("stack_l", CubeListBuilder.create()
                .texOffs(346, 31).addBox(-2.5f, -10f, -2.5f, 5f, 12f, 5f)
                .texOffs(143, 107).addBox(-3f, -6f, -3f, 6f, 2f, 6f)
                .texOffs(136, 96).addBox(-3f, -12f, -3f, 2f, 3f, 6f)
                .texOffs(168, 107).addBox(1.5f, -11.5f, -3f, 2f, 2f, 6f)
                .texOffs(0, 124).addBox(-2f, -11f, 2f, 4f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(253, 117).addBox(-1.5f, -10.5f, -2f, 3f, 1f, 4f),
                PartPose.offsetAndRotation(7.92f, -21.6f, 8.64f, -0.65f, 0f, 0.35f));
        PartDefinition stackR = torso.addOrReplaceChild("stack_r", CubeListBuilder.create()
                .texOffs(352, 67).addBox(-2.5f, -6.5f, -2.5f, 5f, 8f, 5f)
                .texOffs(185, 107).addBox(-3f, -4f, -3f, 6f, 2f, 6f)
                .texOffs(153, 96).addBox(-3f, -8.5f, -3f, 2f, 3f, 6f)
                .texOffs(210, 107).addBox(1.5f, -8f, -3f, 2f, 2f, 6f)
                .texOffs(13, 124).addBox(-2f, -7f, 2f, 4f, 2f, 2f)
                .texOffs(268, 117).addBox(-1.5f, -7f, -2f, 3f, 1f, 4f),
                PartPose.offsetAndRotation(-7.92f, -21.6f, 8.64f, -0.7f, 0f, -0.4f));
        PartDefinition stackM = torso.addOrReplaceChild("stack_m", CubeListBuilder.create()
                .texOffs(63, 50).addBox(-2f, -11f, -2f, 4f, 12f, 4f)
                .texOffs(383, 107).addBox(-2f, -6.5f, -2f, 5f, 2f, 5f, new CubeDeformation(0.02f))
                .texOffs(227, 107).addBox(-2f, -13f, -2f, 2f, 3f, 5f, new CubeDeformation(0.02f))
                .texOffs(404, 107).addBox(0.5f, -12f, -2f, 2f, 2f, 5f, new CubeDeformation(0.02f))
                .texOffs(26, 124).addBox(-1f, -11.5f, 1f, 2f, 2f, 2f)
                .texOffs(466, 124).addBox(-0.5f, -11f, -1f, 2f, 1f, 2f, new CubeDeformation(0.04f)),
                PartPose.offsetAndRotation(-1.44f, -21.6f, 10.08f, -0.75f, 0f, -0.05f));
        PartDefinition head = torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(207, 67).addBox(-3.5f, -8f, -6f, 7f, 7f, 7f)
                .texOffs(170, 96).addBox(-4f, -9.5f, -4.5f, 8f, 2f, 7f)
                .texOffs(424, 83).addBox(-4.5f, -6f, -6.5f, 9f, 2f, 8f)
                .texOffs(201, 96).addBox(-0.5f, -6f, -6.5f, 2f, 7f, 2f, new CubeDeformation(0.02f))
                .texOffs(459, 83).addBox(-4.5f, -3.5f, -6.5f, 2f, 5f, 5f)
                .texOffs(474, 83).addBox(3f, -3.5f, -6.5f, 2f, 5f, 5f)
                .texOffs(419, 107).addBox(-2f, -0.5f, -6f, 5f, 3f, 4f)
                .texOffs(35, 124).addBox(-1f, 1.5f, -6f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(197, 83).addBox(-0.5f, -11.5f, -6f, 2f, 5f, 6f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, -19.44f, -11.52f, -0.12f, 0f, 0f));
        PartDefinition eyeL = head.addOrReplaceChild("eye_l", CubeListBuilder.create()
                .texOffs(475, 124).addBox(-2f, -0.5f, -0.5f, 4f, 2f, 1f),
                PartPose.offsetAndRotation(2.16f, -3.6f, -6.48f, 0f, 0f, -0.3f));
        PartDefinition lidL = head.addOrReplaceChild("lid_l", CubeListBuilder.create()
                .texOffs(44, 124).addBox(-2f, -0.5f, -0.5f, 5f, 2f, 2f),
                PartPose.offsetAndRotation(2.16f, -5.04f, -6.84f, 0f, 0f, -0.3f));
        PartDefinition eyeR = head.addOrReplaceChild("eye_r", CubeListBuilder.create()
                .texOffs(486, 124).addBox(-2f, -0.5f, -0.5f, 4f, 2f, 1f),
                PartPose.offsetAndRotation(-2.16f, -3.6f, -6.48f, 0f, 0f, 0.3f));
        PartDefinition lidR = head.addOrReplaceChild("lid_r", CubeListBuilder.create()
                .texOffs(59, 124).addBox(-2f, -0.5f, -0.5f, 5f, 2f, 2f),
                PartPose.offsetAndRotation(-2.16f, -5.04f, -6.84f, 0f, 0f, 0.3f));
        PartDefinition hornL = head.addOrReplaceChild("horn_l", CubeListBuilder.create()
                .texOffs(210, 96).addBox(-0.5f, -2f, -2f, 7f, 4f, 5f),
                PartPose.offsetAndRotation(3.6f, -7.2f, -1.44f, 0f, 0.35f, -0.28f));
        PartDefinition hornL2 = hornL.addOrReplaceChild("horn_l2", CubeListBuilder.create()
                .texOffs(473, 107).addBox(-0.5f, -1.5f, -1.5f, 7f, 3f, 3f)
                .texOffs(242, 107).addBox(0.5f, -2f, -2f, 2f, 4f, 4f),
                PartPose.offsetAndRotation(5.04f, 0f, 0f, 0f, -0.1f, -0.6f));
        PartDefinition hornL3 = hornL2.addOrReplaceChild("horn_l3", CubeListBuilder.create()
                .texOffs(74, 124).addBox(-0.5f, -1f, -1f, 7f, 2f, 2f),
                PartPose.offsetAndRotation(5.76f, 0f, 0f, 0f, -0.45f, -0.65f));
        PartDefinition hornL4 = hornL3.addOrReplaceChild("horn_l4", CubeListBuilder.create()
                .texOffs(93, 124).addBox(0f, -0.5f, -0.5f, 5f, 2f, 2f)
                .texOffs(72, 129).addBox(4.5f, -0.5f, -0.5f, 2f, 1f, 1f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(5.76f, 0f, 0f, 0f, -0.2f, -0.1f));
        PartDefinition hornR = head.addOrReplaceChild("horn_r", CubeListBuilder.create()
                .texOffs(235, 96).addBox(-6f, -2f, -2f, 7f, 4f, 5f),
                PartPose.offsetAndRotation(-3.6f, -7.2f, -1.44f, 0f, -0.35f, 0.28f));
        PartDefinition hornR2 = hornR.addOrReplaceChild("horn_r2", CubeListBuilder.create()
                .texOffs(0, 117).addBox(-6.5f, -1.5f, -1.5f, 7f, 3f, 3f)
                .texOffs(255, 107).addBox(-2f, -2f, -2f, 2f, 4f, 4f),
                PartPose.offsetAndRotation(-5.04f, 0f, 0f, 0f, 0.1f, 0.6f));
        PartDefinition hornR3 = hornR2.addOrReplaceChild("horn_r3", CubeListBuilder.create()
                .texOffs(108, 124).addBox(-6.5f, -1f, -1f, 7f, 2f, 2f),
                PartPose.offsetAndRotation(-5.76f, 0f, 0f, 0f, 0.45f, 0.65f));
        PartDefinition hornR4 = hornR3.addOrReplaceChild("horn_r4", CubeListBuilder.create()
                .texOffs(127, 124).addBox(-4.5f, -0.5f, -0.5f, 5f, 2f, 2f)
                .texOffs(79, 129).addBox(-6.5f, -0.5f, -0.5f, 2f, 1f, 1f),
                PartPose.offsetAndRotation(-5.76f, 0f, 0f, 0f, 0.2f, 0.1f));
        PartDefinition leftPauldron = torso.addOrReplaceChild("left_pauldron", CubeListBuilder.create()
                .texOffs(150, 0).addBox(-6f, -5f, -7f, 12f, 8f, 15f)
                .texOffs(65, 31).addBox(-6.5f, 1.5f, -8f, 13f, 2f, 16f, new CubeDeformation(0.02f))
                .texOffs(80, 50).addBox(-3f, -8f, -6f, 9f, 4f, 12f, new CubeDeformation(0.02f))
                .texOffs(49, 83).addBox(0f, -10f, -4.5f, 7f, 3f, 9f)
                .texOffs(260, 0).addBox(3.5f, -0.5f, -6.5f, 5f, 6f, 13f)
                .texOffs(455, 50).addBox(3.5f, 4.5f, -7f, 5f, 1f, 14f, new CubeDeformation(0.02f))
                .texOffs(86, 129).addBox(-2f, -2f, -7.5f, 5f, 1f, 1f),
                PartPose.offsetAndRotation(20.16f, -16.56f, 0.72f, 0f, 0f, 0.24f));
        PartDefinition leftSpike0 = leftPauldron.addOrReplaceChild("left_spike0", CubeListBuilder.create()
                .texOffs(489, 83).addBox(-2f, -5.5f, -2f, 4f, 6f, 4f)
                .texOffs(21, 117).addBox(-1f, -9.5f, -1f, 2f, 4f, 2f)
                .texOffs(142, 124).addBox(-0.5f, -12f, -0.5f, 1f, 3f, 1f),
                PartPose.offsetAndRotation(5.04f, -7.92f, -2.16f, -0.15f, 0f, 0.65f));
        PartDefinition leftSpike1 = leftPauldron.addOrReplaceChild("left_spike1", CubeListBuilder.create()
                .texOffs(260, 96).addBox(-2f, -4f, -2f, 4f, 5f, 4f)
                .texOffs(283, 117).addBox(-1f, -7.5f, -1f, 2f, 3f, 2f)
                .texOffs(497, 124).addBox(-0.5f, -9.5f, -0.5f, 1f, 2f, 1f),
                PartPose.offsetAndRotation(0f, -8.64f, 2.88f, -0.35f, 0f, 0.2f));
        PartDefinition leftSpike2 = leftPauldron.addOrReplaceChild("left_spike2", CubeListBuilder.create()
                .texOffs(268, 107).addBox(-1.5f, -4f, -1.5f, 3f, 5f, 3f)
                .texOffs(292, 117).addBox(-0.5f, -6.5f, -0.5f, 2f, 3f, 2f, new CubeDeformation(0.02f))
                .texOffs(502, 124).addBox(-0.5f, -8.5f, -0.5f, 1f, 2f, 1f),
                PartPose.offsetAndRotation(7.2f, -2.88f, 4.32f, 0.1f, 0f, 1.15f));
        PartDefinition rightPauldron = torso.addOrReplaceChild("right_pauldron", CubeListBuilder.create()
                .texOffs(205, 0).addBox(-6f, -5f, -7f, 12f, 8f, 15f)
                .texOffs(124, 31).addBox(-6.5f, 1.5f, -8f, 13f, 2f, 16f, new CubeDeformation(0.02f))
                .texOffs(123, 50).addBox(-6f, -8f, -6f, 9f, 4f, 12f, new CubeDeformation(0.02f))
                .texOffs(82, 83).addBox(-6.5f, -10f, -4.5f, 7f, 3f, 9f)
                .texOffs(297, 0).addBox(-8f, -0.5f, -6.5f, 5f, 6f, 13f)
                .texOffs(0, 67).addBox(-8.5f, 4.5f, -7f, 5f, 1f, 14f, new CubeDeformation(0.02f))
                .texOffs(99, 129).addBox(-2f, -2f, -7.5f, 5f, 1f, 1f),
                PartPose.offsetAndRotation(-20.16f, -16.56f, 0.72f, 0f, 0f, -0.24f));
        PartDefinition rightSpike0 = rightPauldron.addOrReplaceChild("right_spike0", CubeListBuilder.create()
                .texOffs(0, 96).addBox(-2f, -5.5f, -2f, 4f, 6f, 4f)
                .texOffs(30, 117).addBox(-1f, -9.5f, -1f, 2f, 4f, 2f)
                .texOffs(147, 124).addBox(-0.5f, -12f, -0.5f, 1f, 3f, 1f),
                PartPose.offsetAndRotation(-5.04f, -7.92f, -2.16f, -0.15f, 0f, -0.65f));
        PartDefinition rightSpike1 = rightPauldron.addOrReplaceChild("right_spike1", CubeListBuilder.create()
                .texOffs(277, 96).addBox(-2f, -4f, -2f, 4f, 5f, 4f)
                .texOffs(301, 117).addBox(-1f, -7.5f, -1f, 2f, 3f, 2f)
                .texOffs(507, 124).addBox(-0.5f, -9.5f, -0.5f, 1f, 2f, 1f),
                PartPose.offsetAndRotation(0f, -8.64f, 2.88f, -0.35f, 0f, -0.2f));
        PartDefinition rightSpike2 = rightPauldron.addOrReplaceChild("right_spike2", CubeListBuilder.create()
                .texOffs(281, 107).addBox(-1.5f, -4f, -1.5f, 3f, 5f, 3f)
                .texOffs(310, 117).addBox(-0.5f, -6.5f, -0.5f, 2f, 3f, 2f, new CubeDeformation(0.02f))
                .texOffs(0, 129).addBox(-0.5f, -8.5f, -0.5f, 1f, 2f, 1f),
                PartPose.offsetAndRotation(-7.2f, -2.88f, 4.32f, 0.1f, 0f, -1.15f));
        PartDefinition rightArm = rightPauldron.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(367, 31).addBox(-2.5f, 0f, -2.5f, 5f, 12f, 5f)
                .texOffs(294, 96).addBox(-3f, 6f, -3f, 7f, 2f, 7f),
                PartPose.offsetAndRotation(-0.72f, 2.88f, 0f, -0.2f, 0f, 0.3f));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                .texOffs(334, 0).addBox(-3.5f, -1.5f, -3.5f, 7f, 12f, 7f)
                .texOffs(166, 50).addBox(-4.5f, 4.5f, -4.5f, 9f, 7f, 9f)
                .texOffs(115, 83).addBox(-4.5f, 8.5f, -4.5f, 10f, 2f, 10f, new CubeDeformation(0.02f))
                .texOffs(319, 117).addBox(-4.5f, 5f, -0.5f, 1f, 4f, 1f, new CubeDeformation(0.04f)),
                PartPose.offsetAndRotation(0f, 10.8f, 0f, -0.45f, 0f, -0.08f));
        PartDefinition rightElbow = rightForearm.addOrReplaceChild("right_elbow", CubeListBuilder.create()
                .texOffs(323, 96).addBox(-2f, -4f, -2f, 4f, 5f, 4f)
                .texOffs(324, 117).addBox(-1f, -7.5f, -1f, 2f, 3f, 2f)
                .texOffs(5, 129).addBox(-0.5f, -9.5f, -0.5f, 1f, 2f, 1f),
                PartPose.offsetAndRotation(0f, 0f, 2.88f, -1.9f, 0f, 0f));
        PartDefinition hammer = rightForearm.addOrReplaceChild("hammer", CubeListBuilder.create()
                .texOffs(214, 83).addBox(-2f, -1.5f, -2f, 5f, 6f, 5f)
                .texOffs(0, 0).addBox(-7f, 3f, -10f, 15f, 12f, 18f)
                .texOffs(203, 50).addBox(-8f, 2f, -7f, 16f, 14f, 2f, new CubeDeformation(0.02f))
                .texOffs(240, 50).addBox(-8f, 2f, 2f, 16f, 14f, 2f, new CubeDeformation(0.02f))
                .texOffs(39, 67).addBox(-8f, 3.5f, -13.5f, 16f, 11f, 4f, new CubeDeformation(0.02f))
                .texOffs(152, 124).addBox(-6.5f, 4.5f, -14.5f, 2f, 2f, 2f)
                .texOffs(161, 124).addBox(4.5f, 4.5f, -14.5f, 2f, 2f, 2f)
                .texOffs(170, 124).addBox(-6.5f, 11.5f, -14.5f, 2f, 2f, 2f)
                .texOffs(179, 124).addBox(4.5f, 11.5f, -14.5f, 2f, 2f, 2f)
                .texOffs(39, 117).addBox(-3f, 6.5f, -14.5f, 6f, 5f, 1f)
                .texOffs(235, 83).addBox(-3.5f, 5f, 6.5f, 7f, 6f, 5f)
                .texOffs(340, 96).addBox(-2f, 6.5f, 11.5f, 5f, 4f, 5f)
                .texOffs(54, 117).addBox(-1f, 7f, 16f, 2f, 2f, 4f),
                PartPose.offsetAndRotation(0f, 11.52f, 0f, 0.65f, 0f, -0.08f));
        PartDefinition leftArm = leftPauldron.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(388, 31).addBox(-2.5f, 0f, -2.5f, 5f, 12f, 5f)
                .texOffs(361, 96).addBox(-3f, 6f, -3f, 7f, 2f, 7f),
                PartPose.offsetAndRotation(0.72f, 2.88f, 0f, -0.1f, 0f, -0.3f));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                .texOffs(363, 0).addBox(-3.5f, -1.5f, -3.5f, 7f, 12f, 7f)
                .texOffs(80, 67).addBox(-4.5f, 5f, -4.5f, 9f, 6f, 9f)
                .texOffs(156, 83).addBox(-4.5f, 8.5f, -4.5f, 10f, 2f, 10f, new CubeDeformation(0.02f))
                .texOffs(333, 117).addBox(4f, 6f, -0.5f, 1f, 4f, 1f),
                PartPose.offsetAndRotation(0f, 10.8f, 0f, -0.4f, 0f, 0.08f));
        PartDefinition leftElbow = leftForearm.addOrReplaceChild("left_elbow", CubeListBuilder.create()
                .texOffs(390, 96).addBox(-2f, -4f, -2f, 4f, 5f, 4f)
                .texOffs(338, 117).addBox(-1f, -7.5f, -1f, 2f, 3f, 2f)
                .texOffs(10, 129).addBox(-0.5f, -9.5f, -0.5f, 1f, 2f, 1f),
                PartPose.offsetAndRotation(0f, 0f, 2.88f, -1.9f, 0f, 0f));
        PartDefinition clawBase = leftForearm.addOrReplaceChild("claw_base", CubeListBuilder.create()
                .texOffs(260, 83).addBox(-4.5f, 0f, -3.5f, 9f, 4f, 7f)
                .texOffs(293, 83).addBox(-5f, 0.5f, -4.5f, 10f, 2f, 9f),
                PartPose.offsetAndRotation(0f, 10.8f, 0f, 0.2f, 0f, 0f));
        PartDefinition claw0 = clawBase.addOrReplaceChild("claw0", CubeListBuilder.create()
                .texOffs(17, 96).addBox(-1.5f, 0f, -1.5f, 3f, 7f, 3f),
                PartPose.offsetAndRotation(-3.6f, 2.16f, -2.88f, -0.45f, 0f, 0.4f));
        PartDefinition claw0b = claw0.addOrReplaceChild("claw0b", CubeListBuilder.create()
                .texOffs(294, 107).addBox(-1f, 0f, -1f, 2f, 6f, 2f),
                PartPose.offsetAndRotation(0f, 5.76f, 0f, 0.585f, 0f, -0.48f));
        PartDefinition claw0c = claw0b.addOrReplaceChild("claw0c", CubeListBuilder.create()
                .texOffs(67, 117).addBox(-0.5f, 0f, -0.5f, 1f, 5f, 1f),
                PartPose.offsetAndRotation(0f, 5.04f, 0f, 0.54f, 0f, -0.4f));
        PartDefinition claw1 = clawBase.addOrReplaceChild("claw1", CubeListBuilder.create()
                .texOffs(30, 96).addBox(-1.5f, 0f, -1.5f, 3f, 7f, 3f),
                PartPose.offsetAndRotation(3.6f, 2.16f, -2.88f, -0.45f, 0f, -0.4f));
        PartDefinition claw1b = claw1.addOrReplaceChild("claw1b", CubeListBuilder.create()
                .texOffs(303, 107).addBox(-1f, 0f, -1f, 2f, 6f, 2f),
                PartPose.offsetAndRotation(0f, 5.76f, 0f, 0.585f, 0f, 0.48f));
        PartDefinition claw1c = claw1b.addOrReplaceChild("claw1c", CubeListBuilder.create()
                .texOffs(72, 117).addBox(-0.5f, 0f, -0.5f, 1f, 5f, 1f),
                PartPose.offsetAndRotation(0f, 5.04f, 0f, 0.54f, 0f, 0.4f));
        PartDefinition claw2 = clawBase.addOrReplaceChild("claw2", CubeListBuilder.create()
                .texOffs(43, 96).addBox(-1.5f, 0f, -1.5f, 3f, 7f, 3f),
                PartPose.offsetAndRotation(0f, 2.16f, 3.6f, 0.55f, 0f, 0f));
        PartDefinition claw2b = claw2.addOrReplaceChild("claw2b", CubeListBuilder.create()
                .texOffs(312, 107).addBox(-1f, 0f, -1f, 2f, 6f, 2f),
                PartPose.offsetAndRotation(0f, 5.76f, 0f, -0.715f, 0f, 0f));
        PartDefinition claw2c = claw2b.addOrReplaceChild("claw2c", CubeListBuilder.create()
                .texOffs(77, 117).addBox(-0.5f, 0f, -0.5f, 1f, 5f, 1f),
                PartPose.offsetAndRotation(0f, 5.04f, 0f, -0.66f, 0f, 0f));
        PartDefinition armChain0 = leftForearm.addOrReplaceChild("arm_chain_0", CubeListBuilder.create()
                .texOffs(407, 96).addBox(-2.5f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(416, 96).addBox(1f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(188, 124).addBox(-1f, 0f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(197, 124).addBox(-1f, 5f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(5.04f, 2.16f, 0f, 0.55f, 0f, -0.12f));
        PartDefinition armChain1 = armChain0.addOrReplaceChild("arm_chain_1", CubeListBuilder.create()
                .texOffs(425, 96).addBox(-0.5f, 0f, -2.5f, 2f, 7f, 2f)
                .texOffs(434, 96).addBox(-0.5f, 0f, 1f, 2f, 7f, 2f)
                .texOffs(206, 124).addBox(-0.5f, 0f, -1f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(215, 124).addBox(-0.5f, 5f, -1f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, 4.68f, 0f, 0f, 0f, 0f));
        PartDefinition armChain2 = armChain1.addOrReplaceChild("arm_chain_2", CubeListBuilder.create()
                .texOffs(443, 96).addBox(-2.5f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(452, 96).addBox(1f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(224, 124).addBox(-1f, 0f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(233, 124).addBox(-1f, 5f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, 4.68f, 0f, 0f, 0f, 0f));
        PartDefinition armChain3 = armChain2.addOrReplaceChild("arm_chain_3", CubeListBuilder.create()
                .texOffs(461, 96).addBox(-0.5f, 0f, -2.5f, 2f, 7f, 2f)
                .texOffs(470, 96).addBox(-0.5f, 0f, 1f, 2f, 7f, 2f)
                .texOffs(242, 124).addBox(-0.5f, 0f, -1f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(251, 124).addBox(-0.5f, 5f, -1f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, 4.68f, 0f, 0f, 0f, 0f));
        PartDefinition armChain4 = armChain3.addOrReplaceChild("arm_chain_4", CubeListBuilder.create()
                .texOffs(479, 96).addBox(-2.5f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(488, 96).addBox(1f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(260, 124).addBox(-1f, 0f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(269, 124).addBox(-1f, 5f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, 4.68f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChain0 = leftPauldron.addOrReplaceChild("shoulder_chain_0", CubeListBuilder.create()
                .texOffs(497, 96).addBox(-2.5f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(0, 107).addBox(1f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(278, 124).addBox(-1f, 0f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(287, 124).addBox(-1f, 5f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(2.88f, 2.88f, -7.2f, 0.15f, 0f, -0.12f));
        PartDefinition shoulderChain1 = shoulderChain0.addOrReplaceChild("shoulder_chain_1", CubeListBuilder.create()
                .texOffs(9, 107).addBox(-0.5f, 0f, -2.5f, 2f, 7f, 2f)
                .texOffs(18, 107).addBox(-0.5f, 0f, 1f, 2f, 7f, 2f)
                .texOffs(296, 124).addBox(-0.5f, 0f, -1f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(305, 124).addBox(-0.5f, 5f, -1f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, 4.68f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChain2 = shoulderChain1.addOrReplaceChild("shoulder_chain_2", CubeListBuilder.create()
                .texOffs(27, 107).addBox(-2.5f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(36, 107).addBox(1f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(314, 124).addBox(-1f, 0f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(323, 124).addBox(-1f, 5f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, 4.68f, 0f, 0f, 0f, 0f));
        PartDefinition shoulderChain3 = shoulderChain2.addOrReplaceChild("shoulder_chain_3", CubeListBuilder.create()
                .texOffs(45, 107).addBox(-0.5f, 0f, -2.5f, 2f, 7f, 2f)
                .texOffs(54, 107).addBox(-0.5f, 0f, 1f, 2f, 7f, 2f)
                .texOffs(332, 124).addBox(-0.5f, 0f, -1f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(341, 124).addBox(-0.5f, 5f, -1f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, 4.68f, 0f, 0f, 0f, 0f));
        PartDefinition hipChain0 = hips.addOrReplaceChild("hip_chain_0", CubeListBuilder.create()
                .texOffs(63, 107).addBox(-2.5f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(72, 107).addBox(1f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(350, 124).addBox(-1f, 0f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(359, 124).addBox(-1f, 5f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(-7.2f, 1.44f, -6.48f, -0.1f, 0f, 0.2f));
        PartDefinition hipChain1 = hipChain0.addOrReplaceChild("hip_chain_1", CubeListBuilder.create()
                .texOffs(81, 107).addBox(-0.5f, 0f, -2.5f, 2f, 7f, 2f)
                .texOffs(90, 107).addBox(-0.5f, 0f, 1f, 2f, 7f, 2f)
                .texOffs(368, 124).addBox(-0.5f, 0f, -1f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(377, 124).addBox(-0.5f, 5f, -1f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, 4.68f, 0f, 0f, 0f, 0f));
        PartDefinition hipChain2 = hipChain1.addOrReplaceChild("hip_chain_2", CubeListBuilder.create()
                .texOffs(99, 107).addBox(-2.5f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(108, 107).addBox(1f, 0f, -0.5f, 2f, 7f, 2f)
                .texOffs(386, 124).addBox(-1f, 0f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f))
                .texOffs(395, 124).addBox(-1f, 5f, -0.5f, 2f, 2f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, 4.68f, 0f, 0f, 0f, 0f));
        PartDefinition rubble0 = torso.addOrReplaceChild("rubble0", CubeListBuilder.create()
                .texOffs(438, 107).addBox(-1f, -2.5f, -1f, 2f, 5f, 2f)
                .texOffs(15, 129).addBox(-0.5f, 2f, -0.5f, 2f, 1f, 2f),
                PartPose.offsetAndRotation(-12.24f, -37.44f, 4.32f, 0.4f, 0.6f, 0.7f));
        PartDefinition rubble1 = torso.addOrReplaceChild("rubble1", CubeListBuilder.create()
                .texOffs(321, 107).addBox(-1.5f, -2f, -1.5f, 3f, 5f, 3f)
                .texOffs(24, 129).addBox(-1f, 2f, -1f, 2f, 1f, 2f, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(11.52f, -39.6f, 5.76f, 0.3f, 0.2f, -0.6f));
        PartDefinition rubble2 = torso.addOrReplaceChild("rubble2", CubeListBuilder.create()
                .texOffs(82, 117).addBox(-1f, -2f, -1f, 2f, 4f, 2f)
                .texOffs(33, 129).addBox(-0.5f, 1.5f, -0.5f, 2f, 1f, 2f),
                PartPose.offsetAndRotation(3.6f, -41.76f, 8.64f, 0.8f, 1f, 0.4f));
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
        // захват: grab > 0, пока босс хватает игрока (удара молотом в это время нет)
        float grab = entity.grabProgress(age - entity.tickCount);
        boolean missed = entity.grabMissed();
        // насколько босс занят атакой: плавно гасит ходьбу и «дыхание»
        float busy = t > 0 ? keys(t, 0, 0, 6, 1, end - 10, 1, end, 0) : 0;
        if (grab > 0) {
            float total = missed ? AshenArchitectEntity.GRAB_MISS : AshenArchitectEntity.GRAB;
            busy = keys(grab, 0, 0, 6, 1, total - 10, 1, total, 0);
        }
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
        // 0.29 подобрано под длину ноги, чтобы ступни не скользили по полу
        float step = limbSwing * 0.29f;
        float sin = Mth.sin(step);
        float cos = Mth.cos(step);
        leftLeg.xRot += sin * 0.34f * walk;
        rightLeg.xRot -= sin * 0.34f * walk;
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

        // ---------- захват: наклонился и схватил клешнёй, поднял перед собой, замах, молотом по голове ----------
        float jaws = 0; // >0 клешня раскрыта, <0 сжата
        if (grab > 0) {
            float g = grab;
            float smash = AshenArchitectEntity.GRAB_SMASH;
            float after = g - smash;
            if (!missed && after > 0) {
                shake = (float) Math.exp(-after / 4.0f) * Mth.sin(after * 1.2f) * Math.max(0, 1 - after / 20.0f);
                since = after;
            }
            if (missed) {
                leftArm.xRot += at(-1, g, 0, 0, 12, -1.31f, 14, -1.31f, 34, 0);
                leftArm.yRot += at(-1, g, 0, 0, 12, -0.12f, 14, -0.12f, 34, 0);
                torso.xRot += at(-1, g, 0, 0, 12, 0.77f, 14, 0.77f, 34, 0);
                torso.yRot += at(-1, g, 0, 0, 12, 0.6f, 14, 0.6f, 34, 0);
                hips.y += at(-1, g, 0, 0, 12, 6.2f, 14, 6.2f, 34, 0);
                jaws = at(-1, g, 0, 0, 9, 1, 12, 1, 15, -1, 34, 0);
            } else {
                float end2 = AshenArchitectEntity.GRAB;
                leftArm.xRot += at(smash, g, 0, 0, 12, -1.31f, 14, -1.31f, 32, -1.56f, smash + 4, -1.56f, end2, 0);
                leftArm.yRot += at(smash, g, 0, 0, 12, -0.12f, 14, -0.12f, 32, 0.5f, smash + 4, 0.5f, end2, 0);
                leftArm.zRot += at(smash, g, 0, 0, 12, -0.03f, 14, -0.03f, 32, 0.24f, smash + 4, 0.24f, end2, 0);
                leftForearm.xRot += at(smash, g, 0, 0, 14, 0, 32, 0.23f, smash + 4, 0.23f, end2, 0);
                torso.xRot += at(smash, g, 0, 0, 12, 0.77f, 14, 0.77f, 32, 0.4f, 46, 0.3f, smash, 0.53f, smash + 8, 0.53f, end2, 0);
                torso.yRot += at(smash, g, 0, 0, 12, 0.6f, 14, 0.6f, 32, 0.07f, smash + 8, 0.07f, end2, 0);
                hips.y += at(smash, g, 0, 0, 12, 6.2f, 14, 6.2f, 32, 0.6f, 46, -1.0f, smash, 0.6f, smash + 8, 1.5f, end2, 0) + shake * 1.5f;
                rightArm.xRot += at(smash, g, 0, 0, 14, 0.1f, 32, -1.0f, 46, -2.74f, smash, -1.74f, smash + 8, -1.7f, end2, 0);
                rightArm.yRot += at(smash, g, 0, 0, 32, -0.3f, 46, -0.35f, smash, -0.85f, smash + 8, -0.85f, end2, 0);
                rightArm.zRot += at(smash, g, 0, 0, 14, 0.1f, 46, -0.11f, smash, 0.03f, end2, 0);
                rightForearm.xRot += at(smash, g, 0, 0, 32, -0.2f, 46, 0.1f, smash, 0.13f, end2, 0);
                rightForearm.zRot += at(smash, g, 0, 0, 46, 0.07f, smash, -0.1f, end2, 0);
                hammer.xRot += at(smash, g, 0, 0, 46, -0.34f, smash, -0.31f, smash + 8, -0.31f, end2, 0);
                head.xRot += at(smash, g, 0, 0, 12, -0.4f, 32, -0.15f, smash, 0.1f, end2, 0);
                jaws = at(smash, g, 0, 0, 9, 1, 12, 1, 15, -1, smash, -1, smash + 5, 0.8f, end2, 0);
                for (ModelPart stack : new ModelPart[]{stackL, stackM, stackR}) stack.y += shake * 2.0f;
            }
        }
        claw0.zRot += jaws * 0.4f;
        claw1.zRot -= jaws * 0.4f;
        claw2.xRot += jaws * 0.4f;

        // ---------- горнило «дышит»: рёбра расходятся, на ударе раскрываются ----------
        float open = (0.5f + 0.5f * breath) * 0.06f + (t > 0 ? at(hit, t, 0, 0, hit - 4, 0.3f, hit, 0.05f, end, 0) : 0)
                + (grab > 0 && !missed ? at(-1, grab, 0, 0, 32, 0.05f, 46, 0.3f, AshenArchitectEntity.GRAB_SMASH, 0.05f, AshenArchitectEntity.GRAB, 0) : 0);
        for (ModelPart rib : new ModelPart[]{ribL0, ribL1, ribL2}) rib.yRot -= open;
        for (ModelPart rib : new ModelPart[]{ribR0, ribR1, ribR2}) rib.yRot += open;

        // ---------- обломки парят и крутятся вокруг головы ----------
        ModelPart[] rubble = {rubble0, rubble1, rubble2};
        for (int i = 0; i < rubble.length; i++) {
            rubble[i].y += Mth.sin(age * 0.05f + i * 2.1f) * 2.0f + shake * 4.0f;
            rubble[i].yRot += age * (0.012f + i * 0.005f);
            rubble[i].xRot += Mth.sin(age * 0.03f + i) * 0.3f;
        }

        // ---------- цепи: волна бежит по звеньям, на шаге и ударе раскачиваются сильнее ----------
        float armPitch = leftArm.xRot - leftArm.getInitialPose().xRot + leftForearm.xRot - leftForearm.getInitialPose().xRot;
        float armRoll = leftArm.zRot - leftArm.getInitialPose().zRot;
        float torsoPitch = torso.xRot - torso.getInitialPose().xRot;
        // сколько тиков осталось до конца атаки: волна по цепям успевает затухнуть
        float left = t > 0 ? end - t : grab > 0 && !missed ? AshenArchitectEntity.GRAB - grab : 0;
        armChain0.xRot -= (armPitch + torsoPitch) * 0.9f;
        armChain0.zRot -= armRoll * 0.9f;
        shoulderChain0.xRot -= torsoPitch * 0.9f;
        swing(age, step, walk, since, left, 0.0f, 1, armChain0, armChain1, armChain2, armChain3, armChain4);
        swing(age, step, walk, since, left, 1.7f, 1, shoulderChain0, shoulderChain1, shoulderChain2, shoulderChain3);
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
