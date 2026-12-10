// Сгенерировано tools/bb2java.py из .bbmodel, править модель в Blockbench и перегенерировать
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

public class ElderModel extends HierarchicalModel<NpcEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(EchoesMod.id("elder_bb"), "main");
    private final ModelPart root;

    public ElderModel(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(212, 11).addBox(-4F, -12F, -2F, 8F, 12F, 4F)
            .texOffs(236, 11).addBox(-4F, -10F, -3F, 3F, 10F, 1F)
            .texOffs(244, 11).addBox(1F, -10F, -3F, 3F, 10F, 1F)
            .texOffs(0, 27).addBox(-1F, -10F, -3F, 2F, 10F, 1F)
            .texOffs(6, 27).addBox(-4F, -12F, -3F, 8F, 2F, 1F)
            .texOffs(24, 27).addBox(-4F, -12F, 2F, 3F, 12F, 1F)
            .texOffs(32, 27).addBox(-1F, -12F, 2F, 2F, 12F, 1F)
            .texOffs(38, 27).addBox(1F, -12F, 2F, 3F, 12F, 1F)
            .texOffs(46, 27).addBox(-4F, -4F, -4F, 2F, 2F, 1F)
            .texOffs(52, 27).addBox(-2F, -4F, -4F, 2F, 2F, 1F)
            .texOffs(58, 27).addBox(0F, -4F, -4F, 2F, 2F, 1F)
            .texOffs(64, 27).addBox(2F, -4F, -4F, 2F, 2F, 1F)
            .texOffs(70, 27).addBox(-1F, -3F, -5F, 2F, 2F, 1F)
            .texOffs(76, 27).addBox(-2F, -3F, -4.5F, 1F, 2F, 1F)
            .texOffs(80, 27).addBox(1F, -3F, -4.5F, 1F, 2F, 1F)
            .texOffs(84, 27).addBox(-2F, -1F, -5F, 1F, 3F, 1F)
            .texOffs(88, 27).addBox(-2F, 2F, -4.5F, 1F, 3F, 1F)
            .texOffs(92, 27).addBox(-2F, 5F, -5F, 1F, 1F, 1F)
            .texOffs(96, 27).addBox(1F, -1F, -5F, 1F, 2F, 1F)
            .texOffs(100, 27).addBox(1F, 1F, -4.5F, 1F, 3F, 1F)
            .texOffs(104, 27).addBox(1F, 4F, -5F, 1F, 1F, 1F)
            .texOffs(108, 27).addBox(-4F, -1F, -5F, 2F, 4F, 2F)
            .texOffs(116, 27).addBox(-4F, -2F, -6F, 2F, 2F, 1F)
            .texOffs(122, 27).addBox(-3.5F, -1F, -7F, 1F, 1F, 1F)
            .texOffs(126, 27).addBox(3F, -2F, -5F, 1F, 5F, 1F)
            .texOffs(130, 27).addBox(2F, -1F, -5F, 1F, 1F, 1F)
            .texOffs(134, 27).addBox(4F, -1F, -5F, 1F, 1F, 1F)
            .texOffs(138, 27).addBox(2F, 1F, -5F, 1F, 1F, 1F)
            .texOffs(142, 27).addBox(4F, 1F, -5F, 1F, 1F, 1F)
            .texOffs(146, 27).addBox(3F, 2F, -6F, 1F, 1F, 1F)
            .texOffs(150, 27).addBox(3F, -2F, -6F, 1F, 1F, 1F)
            .texOffs(154, 27).addBox(-8.5F, -13F, -4F, 6F, 3F, 8F)
            .texOffs(182, 27).addBox(2.5F, -13F, -4F, 6F, 3F, 8F)
            .texOffs(210, 27).addBox(-2.5F, -13F, 0F, 5F, 3F, 4F)
            .texOffs(228, 27).addBox(-8.5F, -10F, -5F, 2F, 2F, 1F)
            .texOffs(234, 27).addBox(-8.5F, -10F, 4F, 2F, 3F, 1F)
            .texOffs(240, 27).addBox(-6.5F, -10F, -5F, 2F, 2F, 1F)
            .texOffs(246, 27).addBox(-6.5F, -10F, 4F, 2F, 3F, 1F)
            .texOffs(0, 40).addBox(-4.5F, -10F, -5F, 2F, 2F, 1F)
            .texOffs(6, 40).addBox(-4.5F, -10F, 4F, 2F, 3F, 1F)
            .texOffs(12, 40).addBox(-2.5F, -10F, -5F, 2F, 3F, 1F)
            .texOffs(18, 40).addBox(-2.5F, -10F, 4F, 2F, 3F, 1F)
            .texOffs(24, 40).addBox(-0.5F, -10F, -5F, 2F, 2F, 1F)
            .texOffs(30, 40).addBox(-0.5F, -10F, 4F, 2F, 3F, 1F)
            .texOffs(36, 40).addBox(1.5F, -10F, -5F, 2F, 2F, 1F)
            .texOffs(42, 40).addBox(1.5F, -10F, 4F, 2F, 3F, 1F)
            .texOffs(48, 40).addBox(3.5F, -10F, -5F, 2F, 3F, 1F)
            .texOffs(54, 40).addBox(3.5F, -10F, 4F, 2F, 3F, 1F)
            .texOffs(60, 40).addBox(5.5F, -10F, -5F, 2F, 2F, 1F)
            .texOffs(66, 40).addBox(5.5F, -10F, 4F, 2F, 3F, 1F)
            .texOffs(72, 40).addBox(7.5F, -10F, -5F, 1F, 2F, 1F)
            .texOffs(76, 40).addBox(7.5F, -10F, 4F, 1F, 3F, 1F)
            .texOffs(80, 40).addBox(-9.5F, -10F, -4F, 1F, 2F, 2F)
            .texOffs(86, 40).addBox(8.5F, -10F, -4F, 1F, 2F, 2F)
            .texOffs(92, 40).addBox(-9.5F, -10F, -2F, 1F, 3F, 2F)
            .texOffs(98, 40).addBox(8.5F, -10F, -2F, 1F, 2F, 2F)
            .texOffs(104, 40).addBox(-9.5F, -10F, 0F, 1F, 2F, 2F)
            .texOffs(110, 40).addBox(8.5F, -10F, 0F, 1F, 3F, 2F)
            .texOffs(116, 40).addBox(-9.5F, -10F, 2F, 1F, 3F, 2F)
            .texOffs(122, 40).addBox(8.5F, -10F, 2F, 1F, 3F, 2F)
            .texOffs(128, 40).addBox(-7F, -7F, 4F, 2F, 13F, 1F)
            .texOffs(134, 40).addBox(-7F, -6F, 3F, 2F, 12F, 1F)
            .texOffs(140, 40).addBox(-7F, 6F, 4F, 1F, 2F, 1F)
            .texOffs(144, 40).addBox(-6F, 6F, 4F, 1F, 2F, 1F)
            .texOffs(148, 40).addBox(-5F, -7F, 4F, 2F, 14F, 1F)
            .texOffs(154, 40).addBox(-5F, -6F, 3F, 2F, 13F, 1F)
            .texOffs(160, 40).addBox(-5F, 7F, 4F, 1F, 2F, 1F)
            .texOffs(164, 40).addBox(-4F, 7F, 4F, 1F, 1F, 1F)
            .texOffs(168, 40).addBox(-3F, -7F, 4F, 2F, 15F, 1F)
            .texOffs(174, 40).addBox(-3F, -6F, 3F, 2F, 14F, 1F)
            .texOffs(180, 40).addBox(-3F, 8F, 4F, 1F, 2F, 1F)
            .texOffs(184, 40).addBox(-2F, 8F, 4F, 1F, 2F, 1F)
            .texOffs(188, 40).addBox(-1F, -7F, 4F, 2F, 14F, 1F)
            .texOffs(194, 40).addBox(-1F, -6F, 3F, 2F, 13F, 1F)
            .texOffs(200, 40).addBox(-1F, 7F, 4F, 1F, 1F, 1F)
            .texOffs(204, 40).addBox(0F, 7F, 4F, 1F, 2F, 1F)
            .texOffs(208, 40).addBox(1F, -7F, 4F, 2F, 15F, 1F)
            .texOffs(214, 40).addBox(1F, -6F, 3F, 2F, 14F, 1F)
            .texOffs(220, 40).addBox(1F, 8F, 4F, 1F, 2F, 1F)
            .texOffs(224, 40).addBox(2F, 8F, 4F, 1F, 2F, 1F)
            .texOffs(228, 40).addBox(3F, -7F, 4F, 2F, 14F, 1F)
            .texOffs(234, 40).addBox(3F, -6F, 3F, 2F, 13F, 1F)
            .texOffs(240, 40).addBox(3F, 7F, 4F, 1F, 2F, 1F)
            .texOffs(244, 40).addBox(4F, 7F, 4F, 1F, 2F, 1F)
            .texOffs(248, 40).addBox(5F, -7F, 4F, 2F, 13F, 1F)
            .texOffs(0, 56).addBox(5F, -6F, 3F, 2F, 12F, 1F)
            .texOffs(6, 56).addBox(5F, 6F, 4F, 1F, 1F, 1F)
            .texOffs(10, 56).addBox(6F, 6F, 4F, 1F, 2F, 1F)
            .texOffs(14, 56).addBox(-8F, -7F, 3F, 1F, 14F, 2F)
            .texOffs(20, 56).addBox(7F, -7F, 3F, 1F, 14F, 2F),
            PartPose.offsetAndRotation(0F, 12F, 0F, Mth.DEG_TO_RAD * 8F, Mth.DEG_TO_RAD * 0F, Mth.DEG_TO_RAD * 0F));
        PartDefinition arm_s = body.addOrReplaceChild("arm_s", CubeListBuilder.create()
            .texOffs(26, 56).addBox(-2F, -1F, -2F, 4F, 9F, 4F)
            .texOffs(42, 56).addBox(-2.5F, 8F, -2.5F, 5F, 1F, 5F)
            .texOffs(62, 56).addBox(-2.5F, 9F, -2.5F, 5F, 3F, 5F)
            .texOffs(82, 56).addBox(-2F, 12F, -2F, 4F, 3F, 4F)
            .texOffs(98, 56).addBox(-2.5F, 12F, 1.5F, 1F, 2F, 1F)
            .texOffs(102, 56).addBox(-1.5F, 12F, 1.5F, 1F, 1F, 1F)
            .texOffs(106, 56).addBox(-0.5F, 12F, 1.5F, 1F, 2F, 1F)
            .texOffs(110, 56).addBox(0.5F, 12F, 1.5F, 1F, 1F, 1F)
            .texOffs(114, 56).addBox(1.5F, 12F, 1.5F, 1F, 1F, 1F)
            .texOffs(118, 56).addBox(-2.5F, 12F, -1.5F, 1F, 1F, 1F)
            .texOffs(122, 56).addBox(1.5F, 12F, -1.5F, 1F, 2F, 1F)
            .texOffs(126, 56).addBox(-2.5F, 12F, -0.5F, 1F, 1F, 1F)
            .texOffs(130, 56).addBox(1.5F, 12F, -0.5F, 1F, 1F, 1F)
            .texOffs(134, 56).addBox(-2.5F, 12F, 0.5F, 1F, 1F, 1F)
            .texOffs(138, 56).addBox(1.5F, 12F, 0.5F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(6F, -11F, 0F, Mth.DEG_TO_RAD * -35F, Mth.DEG_TO_RAD * 0F, Mth.DEG_TO_RAD * 0F));
        PartDefinition arm_f = body.addOrReplaceChild("arm_f", CubeListBuilder.create()
            .texOffs(142, 56).addBox(-2F, -1F, -2F, 4F, 9F, 4F)
            .texOffs(158, 56).addBox(-2.5F, 8F, -2.5F, 5F, 1F, 5F)
            .texOffs(178, 56).addBox(-2.5F, 9F, -2.5F, 5F, 3F, 5F)
            .texOffs(198, 56).addBox(-2F, 12F, -2F, 4F, 3F, 4F)
            .texOffs(214, 56).addBox(-2.5F, 12F, 1.5F, 1F, 1F, 1F)
            .texOffs(218, 56).addBox(-1.5F, 12F, 1.5F, 1F, 1F, 1F)
            .texOffs(222, 56).addBox(-0.5F, 12F, 1.5F, 1F, 2F, 1F)
            .texOffs(226, 56).addBox(0.5F, 12F, 1.5F, 1F, 1F, 1F)
            .texOffs(230, 56).addBox(1.5F, 12F, 1.5F, 1F, 2F, 1F)
            .texOffs(234, 56).addBox(-2.5F, 12F, -1.5F, 1F, 1F, 1F)
            .texOffs(238, 56).addBox(1.5F, 12F, -1.5F, 1F, 2F, 1F)
            .texOffs(242, 56).addBox(-2.5F, 12F, -0.5F, 1F, 2F, 1F)
            .texOffs(246, 56).addBox(1.5F, 12F, -0.5F, 1F, 2F, 1F)
            .texOffs(250, 56).addBox(-2.5F, 12F, 0.5F, 1F, 1F, 1F)
            .texOffs(0, 72).addBox(1.5F, 12F, 0.5F, 1F, 2F, 1F),
            PartPose.offsetAndRotation(-6F, -11F, 0F, Mth.DEG_TO_RAD * 6F, Mth.DEG_TO_RAD * 0F, Mth.DEG_TO_RAD * 0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(4, 72).addBox(-4.5F, -9F, -4.5F, 9F, 9F, 9F)
            .texOffs(40, 72).addBox(-1F, -5F, -5.5F, 2F, 3F, 1F)
            .texOffs(46, 72).addBox(-3.5F, -5F, -5.5F, 3F, 1F, 1F)
            .texOffs(54, 72).addBox(0.5F, -5F, -5.5F, 3F, 1F, 1F)
            .texOffs(62, 72).addBox(-3F, -2F, -6.5F, 3F, 1F, 2F)
            .texOffs(72, 72).addBox(0F, -2F, -6.5F, 3F, 1F, 2F)
            .texOffs(82, 72).addBox(-3F, -1F, -6.5F, 1F, 1F, 2F)
            .texOffs(88, 72).addBox(2F, -1F, -6.5F, 1F, 1F, 2F)
            .texOffs(94, 72).addBox(-4.5F, -9F, -5.5F, 3F, 1F, 1F)
            .texOffs(102, 72).addBox(-1.5F, -9F, -5.5F, 3F, 1F, 1F)
            .texOffs(110, 72).addBox(1.5F, -9F, -5.5F, 3F, 1F, 1F)
            .texOffs(118, 72).addBox(-5.5F, -8F, -5.5F, 1F, 7F, 1F)
            .texOffs(122, 72).addBox(4.5F, -8F, -5.5F, 1F, 7F, 1F)
            .texOffs(126, 72).addBox(-3F, -1F, -5.5F, 2F, 3F, 2F)
            .texOffs(134, 72).addBox(-1F, -1F, -5.5F, 2F, 3F, 2F)
            .texOffs(142, 72).addBox(1F, -1F, -5.5F, 2F, 3F, 2F)
            .texOffs(150, 72).addBox(-3F, 2F, -5.5F, 2F, 3F, 2F)
            .texOffs(158, 72).addBox(-1F, 2F, -5.5F, 2F, 3F, 2F)
            .texOffs(166, 72).addBox(1F, 2F, -5.5F, 2F, 3F, 2F)
            .texOffs(174, 72).addBox(-2F, 5F, -5.5F, 2F, 3F, 2F)
            .texOffs(182, 72).addBox(0F, 5F, -5.5F, 2F, 3F, 2F)
            .texOffs(190, 72).addBox(-6.5F, -11F, -5F, 13F, 2F, 12F)
            .texOffs(0, 90).addBox(-4.5F, -12F, -3F, 9F, 1F, 8F)
            .texOffs(34, 90).addBox(-6.5F, -10F, -6F, 13F, 1F, 1F)
            .texOffs(62, 90).addBox(-2F, -13F, 1F, 4F, 2F, 5F)
            .texOffs(80, 90).addBox(-1.5F, -14F, 5F, 3F, 2F, 3F)
            .texOffs(92, 90).addBox(-1F, -13F, 8F, 2F, 2F, 2F)
            .texOffs(100, 90).addBox(-6.5F, -9F, -4F, 2F, 4F, 9F)
            .texOffs(122, 90).addBox(-6.5F, -5F, -4F, 2F, 5F, 2F)
            .texOffs(130, 90).addBox(-6.5F, -5F, -2F, 2F, 5F, 2F)
            .texOffs(138, 90).addBox(-6.5F, -5F, 0F, 2F, 4F, 2F)
            .texOffs(146, 90).addBox(-6.5F, -5F, 2F, 2F, 4F, 2F)
            .texOffs(154, 90).addBox(-6.5F, -5F, 4F, 2F, 5F, 1F)
            .texOffs(160, 90).addBox(4.5F, -9F, -4F, 2F, 4F, 9F)
            .texOffs(182, 90).addBox(4.5F, -5F, -4F, 2F, 4F, 2F)
            .texOffs(190, 90).addBox(4.5F, -5F, -2F, 2F, 5F, 2F)
            .texOffs(198, 90).addBox(4.5F, -5F, 0F, 2F, 5F, 2F)
            .texOffs(206, 90).addBox(4.5F, -5F, 2F, 2F, 5F, 2F)
            .texOffs(214, 90).addBox(4.5F, -5F, 4F, 2F, 5F, 1F)
            .texOffs(220, 90).addBox(-6.5F, -9F, 5F, 13F, 4F, 1F)
            .texOffs(248, 90).addBox(-6.5F, -5F, 5.5F, 2F, 4F, 1F)
            .texOffs(0, 103).addBox(-4.5F, -5F, 5F, 2F, 5F, 1F)
            .texOffs(6, 103).addBox(-2.5F, -5F, 5.5F, 2F, 6F, 1F)
            .texOffs(12, 103).addBox(-0.5F, -5F, 5F, 2F, 6F, 1F)
            .texOffs(18, 103).addBox(1.5F, -5F, 5F, 2F, 6F, 1F)
            .texOffs(24, 103).addBox(3.5F, -5F, 5F, 2F, 6F, 1F)
            .texOffs(30, 103).addBox(5.5F, -5F, 5F, 1F, 4F, 1F)
            .texOffs(34, 103).addBox(-6.5F, -9F, -5F, 1F, 9F, 1F)
            .texOffs(38, 103).addBox(5.5F, -9F, -5F, 1F, 9F, 1F),
            PartPose.offsetAndRotation(0F, -11F, 0F, Mth.DEG_TO_RAD * 0F, Mth.DEG_TO_RAD * 0F, Mth.DEG_TO_RAD * 0F));
        PartDefinition leg_a = root.addOrReplaceChild("leg_a", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-1.5F, 0F, -2F, 3F, 7F, 4F)
            .texOffs(14, 0).addBox(-2.5F, 11F, -4F, 4F, 1F, 6F)
            .texOffs(34, 0).addBox(-2.5F, 8F, -3F, 4F, 3F, 5F)
            .texOffs(52, 0).addBox(-2.5F, 9F, -4F, 4F, 2F, 1F)
            .texOffs(62, 0).addBox(-3F, 7F, -3.5F, 5F, 1F, 6F)
            .texOffs(84, 0).addBox(-3F, 9F, -1F, 5F, 1F, 1F)
            .texOffs(96, 0).addBox(-2.5F, 9F, -1.5F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-2.5F, 12F, 0F, Mth.DEG_TO_RAD * 0F, Mth.DEG_TO_RAD * 0F, Mth.DEG_TO_RAD * 0F));
        PartDefinition leg_b = root.addOrReplaceChild("leg_b", CubeListBuilder.create()
            .texOffs(100, 0).addBox(-1.5F, 0F, -2F, 3F, 7F, 4F)
            .texOffs(114, 0).addBox(-1.5F, 11F, -4F, 4F, 1F, 6F)
            .texOffs(134, 0).addBox(-1.5F, 8F, -3F, 4F, 3F, 5F)
            .texOffs(152, 0).addBox(-1.5F, 9F, -4F, 4F, 2F, 1F)
            .texOffs(162, 0).addBox(-2F, 7F, -3.5F, 5F, 1F, 6F)
            .texOffs(184, 0).addBox(-2F, 9F, -1F, 5F, 1F, 1F)
            .texOffs(196, 0).addBox(1.5F, 9F, -1.5F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(2.5F, 12F, 0F, Mth.DEG_TO_RAD * 0F, Mth.DEG_TO_RAD * 0F, Mth.DEG_TO_RAD * 0F));
        PartDefinition statics = root.addOrReplaceChild("statics", CubeListBuilder.create()
            .texOffs(200, 0).addBox(-5F, -12F, -3F, 3F, 3F, 1F)
            .texOffs(208, 0).addBox(-5F, -9F, -3F, 3F, 1F, 1F)
            .texOffs(216, 0).addBox(-5F, -8F, -3.5F, 1F, 1F, 1F)
            .texOffs(220, 0).addBox(-4F, -8F, -3.5F, 1F, 4F, 1F)
            .texOffs(224, 0).addBox(-3F, -8F, -3F, 1F, 2F, 1F)
            .texOffs(228, 0).addBox(-2F, -12F, -3F, 4F, 3F, 1F)
            .texOffs(238, 0).addBox(-2F, -9F, -3F, 4F, 1F, 1F)
            .texOffs(248, 0).addBox(-2F, -8F, -3F, 1F, 4F, 1F)
            .texOffs(252, 0).addBox(-1F, -8F, -2.5F, 1F, 4F, 1F)
            .texOffs(0, 11).addBox(0F, -8F, -3F, 1F, 2F, 1F)
            .texOffs(4, 11).addBox(1F, -8F, -3.5F, 1F, 1F, 1F)
            .texOffs(8, 11).addBox(2F, -12F, -3F, 3F, 3F, 1F)
            .texOffs(16, 11).addBox(2F, -9F, -3F, 3F, 1F, 1F)
            .texOffs(24, 11).addBox(2F, -8F, -3F, 1F, 2F, 1F)
            .texOffs(28, 11).addBox(3F, -8F, -3F, 1F, 3F, 1F)
            .texOffs(32, 11).addBox(4F, -8F, -2.5F, 1F, 1F, 1F)
            .texOffs(36, 11).addBox(-5F, -12F, 2F, 3F, 3F, 1F)
            .texOffs(44, 11).addBox(-5F, -9F, 2F, 3F, 1F, 1F)
            .texOffs(52, 11).addBox(-5F, -8F, 2F, 1F, 2F, 1F)
            .texOffs(56, 11).addBox(-4F, -8F, 2F, 1F, 2F, 1F)
            .texOffs(60, 11).addBox(-3F, -8F, 1.5F, 1F, 2F, 1F)
            .texOffs(64, 11).addBox(-2F, -12F, 2F, 4F, 3F, 1F)
            .texOffs(74, 11).addBox(-2F, -9F, 2F, 4F, 1F, 1F)
            .texOffs(84, 11).addBox(-2F, -8F, 2F, 1F, 3F, 1F)
            .texOffs(88, 11).addBox(-1F, -8F, 2.5F, 1F, 2F, 1F)
            .texOffs(92, 11).addBox(0F, -8F, 2F, 1F, 1F, 1F)
            .texOffs(96, 11).addBox(1F, -8F, 2F, 1F, 2F, 1F)
            .texOffs(100, 11).addBox(2F, -12F, 2F, 3F, 3F, 1F)
            .texOffs(108, 11).addBox(2F, -9F, 2F, 3F, 1F, 1F)
            .texOffs(116, 11).addBox(2F, -8F, 1.5F, 1F, 2F, 1F)
            .texOffs(120, 11).addBox(3F, -8F, 2F, 1F, 4F, 1F)
            .texOffs(124, 11).addBox(4F, -8F, 2F, 1F, 1F, 1F)
            .texOffs(128, 11).addBox(-5F, -12F, -2F, 1F, 3F, 4F)
            .texOffs(138, 11).addBox(-5F, -9F, -2F, 1F, 1F, 4F)
            .texOffs(148, 11).addBox(-4.5F, -8F, -2F, 1F, 4F, 1F)
            .texOffs(152, 11).addBox(-5F, -8F, -1F, 1F, 2F, 1F)
            .texOffs(156, 11).addBox(-5F, -8F, 0F, 1F, 2F, 1F)
            .texOffs(160, 11).addBox(-5F, -8F, 1F, 1F, 3F, 1F)
            .texOffs(164, 11).addBox(4F, -12F, -2F, 1F, 3F, 4F)
            .texOffs(174, 11).addBox(4F, -9F, -2F, 1F, 1F, 4F)
            .texOffs(184, 11).addBox(4F, -8F, -2F, 1F, 2F, 1F)
            .texOffs(188, 11).addBox(4.5F, -8F, -1F, 1F, 3F, 1F)
            .texOffs(192, 11).addBox(4.5F, -8F, 0F, 1F, 3F, 1F)
            .texOffs(196, 11).addBox(4F, -8F, 1F, 1F, 2F, 1F)
            .texOffs(200, 11).addBox(-4F, -11.5F, -4F, 2F, 2F, 1F)
            .texOffs(206, 11).addBox(3F, -12F, -4F, 2F, 2F, 1F)
            .texOffs(42, 103).addBox(5.5F, -8F, -8.15F, 1F, 8F, 1F)
            .texOffs(46, 103).addBox(6F, -14F, -8.15F, 1F, 6F, 1F)
            .texOffs(50, 103).addBox(5.5F, -19F, -8.15F, 1F, 5F, 1F)
            .texOffs(54, 103).addBox(5F, -26F, -8.15F, 1F, 7F, 1F)
            .texOffs(58, 103).addBox(5.5F, -33F, -8.15F, 1F, 7F, 1F)
            .texOffs(62, 103).addBox(5F, -18F, -8.65F, 2F, 3F, 2F)
            .texOffs(70, 103).addBox(4.5F, -23F, -8.65F, 3F, 2F, 2F)
            .texOffs(80, 103).addBox(5F, -34F, -8.65F, 2F, 3F, 2F)
            .texOffs(88, 103).addBox(6.5F, -11F, -8.15F, 1F, 1F, 1F)
            .texOffs(92, 103).addBox(4.5F, -24F, -8.15F, 1F, 1F, 1F)
            .texOffs(96, 103).addBox(5.5F, -34F, -8.15F, 1F, 1F, 1F)
            .texOffs(100, 103).addBox(5.5F, -35F, -8.15F, 1F, 1F, 1F)
            .texOffs(104, 103).addBox(5.5F, -36F, -8.15F, 1F, 1F, 1F)
            .texOffs(108, 103).addBox(6.5F, -37F, -8.15F, 1F, 1F, 1F)
            .texOffs(112, 103).addBox(6.5F, -38F, -8.15F, 1F, 1F, 1F)
            .texOffs(116, 103).addBox(7.5F, -39F, -8.15F, 1F, 1F, 1F)
            .texOffs(120, 103).addBox(8.5F, -39F, -8.15F, 1F, 1F, 1F)
            .texOffs(124, 103).addBox(9.5F, -38F, -8.15F, 1F, 1F, 1F)
            .texOffs(128, 103).addBox(9.5F, -37F, -8.15F, 1F, 1F, 1F)
            .texOffs(132, 103).addBox(7.5F, -36F, -7.9F, 1F, 1F, 1F)
            .texOffs(136, 103).addBox(7.5F, -35F, -7.9F, 1F, 1F, 1F)
            .texOffs(140, 103).addBox(7F, -34F, -8.65F, 2F, 1F, 2F)
            .texOffs(148, 103).addBox(7F, -33F, -8.65F, 2F, 3F, 2F)
            .texOffs(156, 103).addBox(7F, -30F, -8.65F, 2F, 1F, 2F)
            .texOffs(164, 103).addBox(7.5F, -29F, -8.15F, 1F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 24F, 0F, Mth.DEG_TO_RAD * 0F, Mth.DEG_TO_RAD * 0F, Mth.DEG_TO_RAD * 0F));
        return LayerDefinition.create(mesh, 256, 256);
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
