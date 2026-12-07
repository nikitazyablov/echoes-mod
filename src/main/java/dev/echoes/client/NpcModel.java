// Сгенерировано tools/gen_npc.py, править там
package dev.echoes.client;

import dev.echoes.EchoesMod;
import dev.echoes.NpcEntity;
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

import java.util.HashMap;
import java.util.Map;

/** Общая модель NPC: части и текстурная раскладка описаны в tools/gen_npc.py, отличия персонажей в видимости частей. */
public class NpcModel extends HierarchicalModel<NpcEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(EchoesMod.id("npc"), "main");
    public static final int TEX_W = 256;
    public static final int TEX_H = 128;

    private final ModelPart root;
    private final Map<String, ModelPart> parts = new HashMap<>();

    public NpcModel(ModelPart root) {
        this.root = root;
        ModelPart b_root = root;
        parts.put("root", b_root);
        ModelPart b_torso = b_root.getChild("torso");
        parts.put("torso", b_torso);
        ModelPart b_body = b_torso.getChild("body");
        parts.put("body", b_body);
        ModelPart b_body_wear = b_body.getChild("body_wear");
        parts.put("body_wear", b_body_wear);
        ModelPart b_head = b_torso.getChild("head");
        parts.put("head", b_head);
        ModelPart b_r_arm = b_torso.getChild("r_arm");
        parts.put("r_arm", b_r_arm);
        ModelPart b_l_arm = b_torso.getChild("l_arm");
        parts.put("l_arm", b_l_arm);
        ModelPart b_r_sleeve = b_r_arm.getChild("r_sleeve");
        parts.put("r_sleeve", b_r_sleeve);
        ModelPart b_l_sleeve = b_l_arm.getChild("l_sleeve");
        parts.put("l_sleeve", b_l_sleeve);
        ModelPart b_r_leg = b_root.getChild("r_leg");
        parts.put("r_leg", b_r_leg);
        ModelPart b_l_leg = b_root.getChild("l_leg");
        parts.put("l_leg", b_l_leg);
        ModelPart b_r_pant = b_r_leg.getChild("r_pant");
        parts.put("r_pant", b_r_pant);
        ModelPart b_l_pant = b_l_leg.getChild("l_pant");
        parts.put("l_pant", b_l_pant);
        ModelPart b_boot_r = b_r_leg.getChild("boot_r");
        parts.put("boot_r", b_boot_r);
        ModelPart b_boot_l = b_l_leg.getChild("boot_l");
        parts.put("boot_l", b_boot_l);
        ModelPart b_belt = b_body.getChild("belt");
        parts.put("belt", b_belt);
        ModelPart b_robe = b_root.getChild("robe");
        parts.put("robe", b_robe);
        ModelPart b_mantle = b_body.getChild("mantle");
        parts.put("mantle", b_mantle);
        ModelPart b_cape = b_body.getChild("cape");
        parts.put("cape", b_cape);
        ModelPart b_hood_top = b_head.getChild("hood_top");
        parts.put("hood_top", b_hood_top);
        ModelPart b_hood_back = b_head.getChild("hood_back");
        parts.put("hood_back", b_hood_back);
        ModelPart b_hood_l = b_head.getChild("hood_l");
        parts.put("hood_l", b_hood_l);
        ModelPart b_hood_r = b_head.getChild("hood_r");
        parts.put("hood_r", b_hood_r);
        ModelPart b_hood_brim = b_head.getChild("hood_brim");
        parts.put("hood_brim", b_hood_brim);
        ModelPart b_hood_tip = b_head.getChild("hood_tip");
        parts.put("hood_tip", b_hood_tip);
        ModelPart b_beard_a = b_head.getChild("beard_a");
        parts.put("beard_a", b_beard_a);
        ModelPart b_beard_b = b_beard_a.getChild("beard_b");
        parts.put("beard_b", b_beard_b);
        ModelPart b_moustache = b_head.getChild("moustache");
        parts.put("moustache", b_moustache);
        ModelPart b_staff = b_r_arm.getChild("staff");
        parts.put("staff", b_staff);
        ModelPart b_staff_head = b_staff.getChild("staff_head");
        parts.put("staff_head", b_staff_head);
        ModelPart b_staff_gem = b_staff.getChild("staff_gem");
        parts.put("staff_gem", b_staff_gem);
        ModelPart b_prong_l = b_staff.getChild("prong_l");
        parts.put("prong_l", b_prong_l);
        ModelPart b_prong_r = b_staff.getChild("prong_r");
        parts.put("prong_r", b_prong_r);
        ModelPart b_satchel = b_body.getChild("satchel");
        parts.put("satchel", b_satchel);
        ModelPart b_helmet = b_head.getChild("helmet");
        parts.put("helmet", b_helmet);
        ModelPart b_crest = b_head.getChild("crest");
        parts.put("crest", b_crest);
        ModelPart b_nasal = b_head.getChild("nasal");
        parts.put("nasal", b_nasal);
        ModelPart b_cheek_l = b_head.getChild("cheek_l");
        parts.put("cheek_l", b_cheek_l);
        ModelPart b_cheek_r = b_head.getChild("cheek_r");
        parts.put("cheek_r", b_cheek_r);
        ModelPart b_chest_plate = b_body.getChild("chest_plate");
        parts.put("chest_plate", b_chest_plate);
        ModelPart b_plate_rune = b_body.getChild("plate_rune");
        parts.put("plate_rune", b_plate_rune);
        ModelPart b_tabard = b_body.getChild("tabard");
        parts.put("tabard", b_tabard);
        ModelPart b_r_pauldron = b_r_arm.getChild("r_pauldron");
        parts.put("r_pauldron", b_r_pauldron);
        ModelPart b_l_pauldron = b_l_arm.getChild("l_pauldron");
        parts.put("l_pauldron", b_l_pauldron);
        ModelPart b_r_spike = b_r_arm.getChild("r_spike");
        parts.put("r_spike", b_r_spike);
        ModelPart b_l_spike = b_l_arm.getChild("l_spike");
        parts.put("l_spike", b_l_spike);
        ModelPart b_greave_r = b_r_leg.getChild("greave_r");
        parts.put("greave_r", b_greave_r);
        ModelPart b_greave_l = b_l_leg.getChild("greave_l");
        parts.put("greave_l", b_greave_l);
        ModelPart b_vambrace_r = b_r_arm.getChild("vambrace_r");
        parts.put("vambrace_r", b_vambrace_r);
        ModelPart b_vambrace_l = b_l_arm.getChild("vambrace_l");
        parts.put("vambrace_l", b_vambrace_l);
        ModelPart b_backpack = b_body.getChild("backpack");
        parts.put("backpack", b_backpack);
        ModelPart b_bedroll = b_body.getChild("bedroll");
        parts.put("bedroll", b_bedroll);
        ModelPart b_spear = b_r_arm.getChild("spear");
        parts.put("spear", b_spear);
        ModelPart b_spear_head = b_spear.getChild("spear_head");
        parts.put("spear_head", b_spear_head);
        ModelPart b_spear_tassel = b_spear.getChild("spear_tassel");
        parts.put("spear_tassel", b_spear_tassel);
        ModelPart b_shield = b_l_arm.getChild("shield");
        parts.put("shield", b_shield);
        ModelPart b_shield_boss = b_shield.getChild("shield_boss");
        parts.put("shield_boss", b_shield_boss);
        ModelPart b_apron = b_body.getChild("apron");
        parts.put("apron", b_apron);
        ModelPart b_strap_l = b_body.getChild("strap_l");
        parts.put("strap_l", b_strap_l);
        ModelPart b_strap_r = b_body.getChild("strap_r");
        parts.put("strap_r", b_strap_r);
        ModelPart b_bracer_r = b_r_arm.getChild("bracer_r");
        parts.put("bracer_r", b_bracer_r);
        ModelPart b_bracer_l = b_l_arm.getChild("bracer_l");
        parts.put("bracer_l", b_bracer_l);
        ModelPart b_goggles = b_head.getChild("goggles");
        parts.put("goggles", b_goggles);
        ModelPart b_lens_l = b_head.getChild("lens_l");
        parts.put("lens_l", b_lens_l);
        ModelPart b_lens_r = b_head.getChild("lens_r");
        parts.put("lens_r", b_lens_r);
        ModelPart b_hammer = b_r_arm.getChild("hammer");
        parts.put("hammer", b_hammer);
        ModelPart b_hammer_head = b_hammer.getChild("hammer_head");
        parts.put("hammer_head", b_hammer_head);
        ModelPart b_hammer_core = b_hammer.getChild("hammer_core");
        parts.put("hammer_core", b_hammer_core);
        ModelPart b_tongs = b_body.getChild("tongs");
        parts.put("tongs", b_tongs);
        ModelPart b_pad_r = b_r_arm.getChild("pad_r");
        parts.put("pad_r", b_pad_r);
        ModelPart b_pad_l = b_l_arm.getChild("pad_l");
        parts.put("pad_l", b_pad_l);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition d_root = mesh.getRoot();
        PartDefinition d_torso = d_root.addOrReplaceChild("torso", CubeListBuilder.create(), PartPose.offsetAndRotation(0F, 12F, 0F, 0F, 0F, 0F));
        PartDefinition d_body = d_torso.addOrReplaceChild("body", CubeListBuilder.create().texOffs(134, 0).addBox(-4F, 0F, -2F, 8F, 12F, 4F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, -12F, 0F, 0F, 0F, 0F));
        PartDefinition d_body_wear = d_body.addOrReplaceChild("body_wear", CubeListBuilder.create().texOffs(158, 0).addBox(-4F, 0F, -2F, 8F, 12F, 4F, new CubeDeformation(0.3F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_head = d_torso.addOrReplaceChild("head", CubeListBuilder.create().texOffs(182, 0).addBox(-4F, -8F, -4F, 8F, 8F, 8F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, -12F, 0F, 0F, 0F, 0F));
        PartDefinition d_r_arm = d_torso.addOrReplaceChild("r_arm", CubeListBuilder.create().texOffs(214, 0).addBox(-3F, -2F, -2F, 4F, 12F, 4F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5F, -10F, 0F, 0F, 0F, 0F));
        PartDefinition d_l_arm = d_torso.addOrReplaceChild("l_arm", CubeListBuilder.create().texOffs(230, 0).addBox(-1F, -2F, -2F, 4F, 12F, 4F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5F, -10F, 0F, 0F, 0F, 0F));
        PartDefinition d_r_sleeve = d_r_arm.addOrReplaceChild("r_sleeve", CubeListBuilder.create().texOffs(0, 39).addBox(-3F, -2F, -2F, 4F, 12F, 4F, new CubeDeformation(0.28F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_l_sleeve = d_l_arm.addOrReplaceChild("l_sleeve", CubeListBuilder.create().texOffs(16, 39).addBox(-1F, -2F, -2F, 4F, 12F, 4F, new CubeDeformation(0.28F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_r_leg = d_root.addOrReplaceChild("r_leg", CubeListBuilder.create().texOffs(32, 39).addBox(-2F, 0F, -2F, 4F, 12F, 4F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9F, 12F, 0F, 0F, 0F, 0F));
        PartDefinition d_l_leg = d_root.addOrReplaceChild("l_leg", CubeListBuilder.create().texOffs(48, 39).addBox(-2F, 0F, -2F, 4F, 12F, 4F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9F, 12F, 0F, 0F, 0F, 0F));
        PartDefinition d_r_pant = d_r_leg.addOrReplaceChild("r_pant", CubeListBuilder.create().texOffs(64, 39).addBox(-2F, 0F, -2F, 4F, 12F, 4F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_l_pant = d_l_leg.addOrReplaceChild("l_pant", CubeListBuilder.create().texOffs(80, 39).addBox(-2F, 0F, -2F, 4F, 12F, 4F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_boot_r = d_r_leg.addOrReplaceChild("boot_r", CubeListBuilder.create().texOffs(238, 55).addBox(-2F, 8F, -2F, 4F, 4F, 4F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_boot_l = d_l_leg.addOrReplaceChild("boot_l", CubeListBuilder.create().texOffs(0, 66).addBox(-2F, 8F, -2F, 4F, 4F, 4F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_belt = d_body.addOrReplaceChild("belt", CubeListBuilder.create().texOffs(180, 66).addBox(-4F, 9F, -2F, 8F, 2F, 4F, new CubeDeformation(0.4F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_robe = d_root.addOrReplaceChild("robe", CubeListBuilder.create().texOffs(44, 0).addBox(-4.5F, 0F, -2.5F, 9F, 12F, 5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 11F, 0F, 0F, 0F, 0F));
        PartDefinition d_mantle = d_body.addOrReplaceChild("mantle", CubeListBuilder.create().texOffs(92, 55).addBox(-8F, -1F, -3F, 16F, 3F, 6F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_cape = d_body.addOrReplaceChild("cape", CubeListBuilder.create().texOffs(72, 0).addBox(-5F, 0F, 0F, 10F, 16F, 1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 1F, 2.3F, 0F, 0F, 0F));
        PartDefinition d_hood_top = d_head.addOrReplaceChild("hood_top", CubeListBuilder.create().texOffs(166, 39).addBox(-4.5F, -9.4F, -4.5F, 9F, 2F, 9F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_hood_back = d_head.addOrReplaceChild("hood_back", CubeListBuilder.create().texOffs(42, 55).addBox(-4.5F, -7.4F, 2.6F, 9F, 8F, 2F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_hood_l = d_head.addOrReplaceChild("hood_l", CubeListBuilder.create().texOffs(94, 0).addBox(4.1F, -7.4F, -4.5F, 1F, 8F, 9F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_hood_r = d_head.addOrReplaceChild("hood_r", CubeListBuilder.create().texOffs(114, 0).addBox(-5.1F, -7.4F, -4.5F, 1F, 8F, 9F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_hood_brim = d_head.addOrReplaceChild("hood_brim", CubeListBuilder.create().texOffs(100, 74).addBox(-4.5F, -9.4F, -5.3F, 9F, 1F, 1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_hood_tip = d_head.addOrReplaceChild("hood_tip", CubeListBuilder.create().texOffs(16, 66).addBox(-1.5F, -1F, 0F, 3F, 5F, 3F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, -9F, 3.6F, 0.55F, 0F, 0F));
        PartDefinition d_beard_a = d_head.addOrReplaceChild("beard_a", CubeListBuilder.create().texOffs(164, 66).addBox(-3F, -2F, -4.9F, 6F, 5F, 2F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_beard_b = d_beard_a.addOrReplaceChild("beard_b", CubeListBuilder.create().texOffs(136, 55).addBox(-2F, 0F, -1F, 4F, 7F, 2F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 3F, -3.9F, 0F, 0F, 0F));
        PartDefinition d_moustache = d_head.addOrReplaceChild("moustache", CubeListBuilder.create().texOffs(14, 74).addBox(-3F, -3.3F, -4.9F, 6F, 2F, 2F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_staff = d_r_arm.addOrReplaceChild("staff", CubeListBuilder.create().texOffs(4, 0).addBox(-1F, -22F, -1F, 2F, 34F, 2F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1F, 10F, -2.5F, 0F, 0F, 0F));
        PartDefinition d_staff_head = d_staff.addOrReplaceChild("staff_head", CubeListBuilder.create().texOffs(204, 66).addBox(-2F, -24F, -2F, 4F, 2F, 4F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_staff_gem = d_staff.addOrReplaceChild("staff_gem", CubeListBuilder.create().texOffs(28, 66).addBox(-1.5F, -29F, -1.5F, 3F, 5F, 3F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_prong_l = d_staff.addOrReplaceChild("prong_l", CubeListBuilder.create().texOffs(220, 66).addBox(1.6F, -28F, -0.5F, 1F, 5F, 1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, -0.25F));
        PartDefinition d_prong_r = d_staff.addOrReplaceChild("prong_r", CubeListBuilder.create().texOffs(224, 66).addBox(-2.6F, -28F, -0.5F, 1F, 5F, 1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.25F));
        PartDefinition d_satchel = d_body.addOrReplaceChild("satchel", CubeListBuilder.create().texOffs(202, 39).addBox(0F, 0F, -2.5F, 3F, 6F, 5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9F, 8F, 0F, 0F, 0F, 0F));
        PartDefinition d_helmet = d_head.addOrReplaceChild("helmet", CubeListBuilder.create().texOffs(218, 39).addBox(-4F, -8F, -4F, 8F, 3F, 8F, new CubeDeformation(0.65F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_crest = d_head.addOrReplaceChild("crest", CubeListBuilder.create().texOffs(0, 55).addBox(-0.5F, -12.2F, -4F, 1F, 3F, 8F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_nasal = d_head.addOrReplaceChild("nasal", CubeListBuilder.create().texOffs(252, 66).addBox(-0.5F, -4.5F, -4.9F, 1F, 4F, 1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_cheek_l = d_head.addOrReplaceChild("cheek_l", CubeListBuilder.create().texOffs(64, 55).addBox(4.6F, -4F, -3F, 1F, 4F, 6F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_cheek_r = d_head.addOrReplaceChild("cheek_r", CubeListBuilder.create().texOffs(78, 55).addBox(-5.6F, -4F, -3F, 1F, 4F, 6F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_chest_plate = d_body.addOrReplaceChild("chest_plate", CubeListBuilder.create().texOffs(18, 55).addBox(-4F, 0F, -2F, 8F, 7F, 4F, new CubeDeformation(0.7F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_plate_rune = d_body.addOrReplaceChild("plate_rune", CubeListBuilder.create().texOffs(0, 74).addBox(-2F, 1.5F, -2.9F, 4F, 4F, 1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_tabard = d_body.addOrReplaceChild("tabard", CubeListBuilder.create().texOffs(148, 55).addBox(-3F, 0F, -0.5F, 6F, 8F, 1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 11F, -2.7F, 0F, 0F, 0F));
        PartDefinition d_r_pauldron = d_r_arm.addOrReplaceChild("r_pauldron", CubeListBuilder.create().texOffs(162, 55).addBox(-3.5F, -3.6F, -2.5F, 5F, 4F, 5F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_l_pauldron = d_l_arm.addOrReplaceChild("l_pauldron", CubeListBuilder.create().texOffs(182, 55).addBox(-1.5F, -3.6F, -2.5F, 5F, 4F, 5F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_r_spike = d_r_arm.addOrReplaceChild("r_spike", CubeListBuilder.create().texOffs(30, 74).addBox(-1.5F, -7F, -0.5F, 1F, 3F, 1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, -0.3F));
        PartDefinition d_l_spike = d_l_arm.addOrReplaceChild("l_spike", CubeListBuilder.create().texOffs(34, 74).addBox(0.5F, -7F, -0.5F, 1F, 3F, 1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.3F));
        PartDefinition d_greave_r = d_r_leg.addOrReplaceChild("greave_r", CubeListBuilder.create().texOffs(202, 55).addBox(-2F, 3F, -2F, 4F, 5F, 4F, new CubeDeformation(0.5F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_greave_l = d_l_leg.addOrReplaceChild("greave_l", CubeListBuilder.create().texOffs(218, 55).addBox(-2F, 3F, -2F, 4F, 5F, 4F, new CubeDeformation(0.5F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_vambrace_r = d_r_arm.addOrReplaceChild("vambrace_r", CubeListBuilder.create().texOffs(40, 66).addBox(-3F, 6F, -2F, 4F, 4F, 4F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_vambrace_l = d_l_arm.addOrReplaceChild("vambrace_l", CubeListBuilder.create().texOffs(56, 66).addBox(-1F, 6F, -2F, 4F, 4F, 4F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_backpack = d_body.addOrReplaceChild("backpack", CubeListBuilder.create().texOffs(112, 39).addBox(-3.5F, 1F, 2F, 7F, 9F, 4F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_bedroll = d_body.addOrReplaceChild("bedroll", CubeListBuilder.create().texOffs(228, 66).addBox(-4.5F, -2.4F, 2.4F, 9F, 3F, 3F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_spear = d_r_arm.addOrReplaceChild("spear", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -26F, -0.5F, 1F, 38F, 1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1F, 10F, -2.5F, 0F, 0F, 0F));
        PartDefinition d_spear_head = d_spear.addOrReplaceChild("spear_head", CubeListBuilder.create().texOffs(72, 66).addBox(-1.5F, -33F, -0.5F, 3F, 7F, 1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_spear_tassel = d_spear.addOrReplaceChild("spear_tassel", CubeListBuilder.create().texOffs(10, 74).addBox(-0.5F, -26F, -1.3F, 1F, 4F, 1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_shield = d_l_arm.addOrReplaceChild("shield", CubeListBuilder.create().texOffs(12, 0).addBox(0F, -6F, -5F, 2F, 12F, 10F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2F, 5F, 0F, 0F, 0F, 0F));
        PartDefinition d_shield_boss = d_shield.addOrReplaceChild("shield_boss", CubeListBuilder.create().texOffs(80, 66).addBox(1.6F, -2F, -2F, 2F, 4F, 4F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_apron = d_body.addOrReplaceChild("apron", CubeListBuilder.create().texOffs(96, 39).addBox(-3.5F, 0F, -0.5F, 7F, 13F, 1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 1.5F, -2.7F, 0F, 0F, 0F));
        PartDefinition d_strap_l = d_body.addOrReplaceChild("strap_l", CubeListBuilder.create().texOffs(38, 74).addBox(1.5F, -1F, -2.6F, 1F, 3F, 1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_strap_r = d_body.addOrReplaceChild("strap_r", CubeListBuilder.create().texOffs(42, 74).addBox(-2.5F, -1F, -2.6F, 1F, 3F, 1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_bracer_r = d_r_arm.addOrReplaceChild("bracer_r", CubeListBuilder.create().texOffs(92, 66).addBox(-3F, 6F, -2F, 4F, 4F, 4F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_bracer_l = d_l_arm.addOrReplaceChild("bracer_l", CubeListBuilder.create().texOffs(108, 66).addBox(-1F, 6F, -2F, 4F, 4F, 4F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_goggles = d_head.addOrReplaceChild("goggles", CubeListBuilder.create().texOffs(70, 74).addBox(-4F, -7F, -4.7F, 8F, 2F, 1F, new CubeDeformation(0.35F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_lens_l = d_head.addOrReplaceChild("lens_l", CubeListBuilder.create().texOffs(88, 74).addBox(1F, -7F, -5.3F, 2F, 2F, 1F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_lens_r = d_head.addOrReplaceChild("lens_r", CubeListBuilder.create().texOffs(94, 74).addBox(-3F, -7F, -5.3F, 2F, 2F, 1F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_hammer = d_r_arm.addOrReplaceChild("hammer", CubeListBuilder.create().texOffs(36, 0).addBox(-1F, -4F, -1F, 2F, 18F, 2F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1F, 10F, -3F, 0F, 0F, 0F));
        PartDefinition d_hammer_head = d_hammer.addOrReplaceChild("hammer_head", CubeListBuilder.create().texOffs(134, 39).addBox(-5F, -10F, -3F, 10F, 6F, 6F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_hammer_core = d_hammer.addOrReplaceChild("hammer_core", CubeListBuilder.create().texOffs(46, 74).addBox(-5F, -8F, -1F, 10F, 2F, 2F, new CubeDeformation(0.3F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_tongs = d_body.addOrReplaceChild("tongs", CubeListBuilder.create().texOffs(234, 55).addBox(-0.5F, 0F, -0.5F, 1F, 8F, 1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8F, 9F, -1F, 0F, 0F, 0.1F));
        PartDefinition d_pad_r = d_r_arm.addOrReplaceChild("pad_r", CubeListBuilder.create().texOffs(124, 66).addBox(-3.5F, -3.2F, -2.5F, 5F, 3F, 5F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition d_pad_l = d_l_arm.addOrReplaceChild("pad_l", CubeListBuilder.create().texOffs(144, 66).addBox(-1.5F, -3.2F, -2.5F, 5F, 3F, 5F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, TEX_W, TEX_H);
    }

    private ModelPart p(String name) {
        return parts.get(name);
    }

    private void applyVariant(String v) {
        switch (v) {
            case "elder" -> {
                p("robe").visible = true;
                p("mantle").visible = true;
                p("cape").visible = true;
                p("hood_top").visible = true;
                p("hood_back").visible = true;
                p("hood_l").visible = true;
                p("hood_r").visible = true;
                p("hood_brim").visible = true;
                p("hood_tip").visible = true;
                p("beard_a").visible = true;
                p("beard_b").visible = true;
                p("moustache").visible = true;
                p("staff").visible = true;
                p("staff_head").visible = true;
                p("staff_gem").visible = true;
                p("prong_l").visible = true;
                p("prong_r").visible = true;
                p("satchel").visible = true;
                p("helmet").visible = false;
                p("crest").visible = false;
                p("nasal").visible = false;
                p("cheek_l").visible = false;
                p("cheek_r").visible = false;
                p("chest_plate").visible = false;
                p("plate_rune").visible = false;
                p("tabard").visible = false;
                p("r_pauldron").visible = false;
                p("l_pauldron").visible = false;
                p("r_spike").visible = false;
                p("l_spike").visible = false;
                p("greave_r").visible = false;
                p("greave_l").visible = false;
                p("vambrace_r").visible = false;
                p("vambrace_l").visible = false;
                p("backpack").visible = false;
                p("bedroll").visible = false;
                p("spear").visible = false;
                p("spear_head").visible = false;
                p("spear_tassel").visible = false;
                p("shield").visible = false;
                p("shield_boss").visible = false;
                p("apron").visible = false;
                p("strap_l").visible = false;
                p("strap_r").visible = false;
                p("bracer_r").visible = false;
                p("bracer_l").visible = false;
                p("goggles").visible = false;
                p("lens_l").visible = false;
                p("lens_r").visible = false;
                p("hammer").visible = false;
                p("hammer_head").visible = false;
                p("hammer_core").visible = false;
                p("tongs").visible = false;
                p("pad_r").visible = false;
                p("pad_l").visible = false;
            }
            case "sentinel" -> {
                p("robe").visible = false;
                p("mantle").visible = false;
                p("cape").visible = false;
                p("hood_top").visible = false;
                p("hood_back").visible = false;
                p("hood_l").visible = false;
                p("hood_r").visible = false;
                p("hood_brim").visible = false;
                p("hood_tip").visible = false;
                p("beard_a").visible = false;
                p("beard_b").visible = false;
                p("moustache").visible = false;
                p("staff").visible = false;
                p("staff_head").visible = false;
                p("staff_gem").visible = false;
                p("prong_l").visible = false;
                p("prong_r").visible = false;
                p("satchel").visible = false;
                p("helmet").visible = true;
                p("crest").visible = true;
                p("nasal").visible = true;
                p("cheek_l").visible = true;
                p("cheek_r").visible = true;
                p("chest_plate").visible = true;
                p("plate_rune").visible = true;
                p("tabard").visible = true;
                p("r_pauldron").visible = true;
                p("l_pauldron").visible = true;
                p("r_spike").visible = true;
                p("l_spike").visible = true;
                p("greave_r").visible = true;
                p("greave_l").visible = true;
                p("vambrace_r").visible = true;
                p("vambrace_l").visible = true;
                p("backpack").visible = true;
                p("bedroll").visible = true;
                p("spear").visible = true;
                p("spear_head").visible = true;
                p("spear_tassel").visible = true;
                p("shield").visible = true;
                p("shield_boss").visible = true;
                p("apron").visible = false;
                p("strap_l").visible = false;
                p("strap_r").visible = false;
                p("bracer_r").visible = false;
                p("bracer_l").visible = false;
                p("goggles").visible = false;
                p("lens_l").visible = false;
                p("lens_r").visible = false;
                p("hammer").visible = false;
                p("hammer_head").visible = false;
                p("hammer_core").visible = false;
                p("tongs").visible = false;
                p("pad_r").visible = false;
                p("pad_l").visible = false;
            }
            case "smith" -> {
                p("robe").visible = false;
                p("mantle").visible = false;
                p("cape").visible = false;
                p("hood_top").visible = false;
                p("hood_back").visible = false;
                p("hood_l").visible = false;
                p("hood_r").visible = false;
                p("hood_brim").visible = false;
                p("hood_tip").visible = false;
                p("beard_a").visible = false;
                p("beard_b").visible = false;
                p("moustache").visible = false;
                p("staff").visible = false;
                p("staff_head").visible = false;
                p("staff_gem").visible = false;
                p("prong_l").visible = false;
                p("prong_r").visible = false;
                p("satchel").visible = false;
                p("helmet").visible = false;
                p("crest").visible = false;
                p("nasal").visible = false;
                p("cheek_l").visible = false;
                p("cheek_r").visible = false;
                p("chest_plate").visible = false;
                p("plate_rune").visible = false;
                p("tabard").visible = false;
                p("r_pauldron").visible = false;
                p("l_pauldron").visible = false;
                p("r_spike").visible = false;
                p("l_spike").visible = false;
                p("greave_r").visible = false;
                p("greave_l").visible = false;
                p("vambrace_r").visible = false;
                p("vambrace_l").visible = false;
                p("backpack").visible = false;
                p("bedroll").visible = false;
                p("spear").visible = false;
                p("spear_head").visible = false;
                p("spear_tassel").visible = false;
                p("shield").visible = false;
                p("shield_boss").visible = false;
                p("apron").visible = true;
                p("strap_l").visible = true;
                p("strap_r").visible = true;
                p("bracer_r").visible = true;
                p("bracer_l").visible = true;
                p("goggles").visible = true;
                p("lens_l").visible = true;
                p("lens_r").visible = true;
                p("hammer").visible = true;
                p("hammer_head").visible = true;
                p("hammer_core").visible = true;
                p("tongs").visible = true;
                p("pad_r").visible = true;
                p("pad_l").visible = true;
            }
            default -> { }
        }
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(NpcEntity e, float limbSwing, float limbSwingAmount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        String v = e.variant();
        applyVariant(v);

        ModelPart torso = p("torso");
        ModelPart head = p("head");
        ModelPart ra = p("r_arm");
        ModelPart la = p("l_arm");
        ModelPart rl = p("r_leg");
        ModelPart ll = p("l_leg");

        boolean talk = e.isTalking();
        float breathe = Mth.sin(age * 0.07f);
        float walk = limbSwing * 0.6662f;
        float swing = limbSwingAmount;
        float arms = Mth.cos(walk) * 0.9f * swing;

        float lean;
        switch (v) {
            case "elder" -> lean = 0.22f;
            case "smith" -> lean = 0.08f;
            default -> lean = -0.02f;
        }
        torso.xRot = lean + breathe * 0.012f;
        head.xRot = -lean * 0.8f + Mth.clamp(pitch, -30f, 30f) * 0.0174533f;
        head.yRot = Mth.clamp(yaw, -50f, 50f) * 0.0174533f;
        if (talk) {
            head.xRot += Mth.sin(age * 0.33f) * 0.05f;
            head.yRot += Mth.sin(age * 0.11f) * 0.08f;
        }

        rl.xRot = Mth.cos(walk) * 1.2f * swing;
        ll.xRot = -Mth.cos(walk) * 1.2f * swing;
        ra.xRot = arms;
        la.xRot = -arms;
        ra.zRot = 0.04f + breathe * 0.01f;
        la.zRot = -0.04f - breathe * 0.01f;

        switch (v) {
            case "elder" -> {
                ra.xRot = -0.35f + arms * 0.3f;
                p("staff").xRot = -ra.xRot - lean;
                la.xRot = -0.12f - arms;
                if (talk) {
                    la.xRot = -0.95f + Mth.sin(age * 0.26f) * 0.32f;
                    la.zRot = -0.25f;
                }
                p("beard_b").xRot = Mth.sin(age * 0.05f) * 0.05f + swing * 0.3f;
                p("cape").xRot = 0.06f + swing * 0.7f + breathe * 0.02f;
                p("robe").xRot = Mth.cos(walk) * 0.12f * swing;
                p("hood_tip").xRot = 0.55f + Mth.sin(age * 0.04f) * 0.04f;
            }
            case "sentinel" -> {
                ra.xRot = -0.18f + arms * 0.3f;
                p("spear").xRot = -ra.xRot - lean;
                la.xRot = -0.55f;
                la.zRot = -0.05f;
                p("tabard").xRot = swing * 0.5f + Mth.sin(age * 0.04f) * 0.02f;
                if (talk) {
                    ra.zRot = 0.2f + Mth.sin(age * 0.3f) * 0.05f;
                }
            }
            case "smith" -> {
                float c = (age % 72f) / 72f;
                float arm;
                if (talk) {
                    arm = -0.5f;
                } else if (c < 0.5f) {
                    arm = -0.5f - 1.5f * Mth.sin(c / 0.5f * 1.5708f);
                } else if (c < 0.62f) {
                    arm = -2.0f + (c - 0.5f) / 0.12f * 1.6f;
                } else {
                    arm = -0.4f;
                }
                ra.xRot = arm + arms * 0.2f;
                p("hammer").xRot = 0.0f;
                la.xRot = -0.2f - arms;
                if (talk) {
                    la.xRot = -0.9f + Mth.sin(age * 0.28f) * 0.3f;
                    la.zRot = -0.2f;
                }
                p("apron").xRot = swing * 0.4f + breathe * 0.01f;
            }
            default -> { }
        }
    }
}
