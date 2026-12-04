package org.bnjax3.noitacraft.client.model;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.15 - 1.16 with Mojang mappings
// Paste this class into your mod and generate all required imports

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import org.bnjax3.noitacraft.Noitacraft;
import org.bnjax3.noitacraft.entity.projectiles.SparkBoltProjectile;
import org.jetbrains.annotations.NotNull;

public class SparkBoltModel<T extends SparkBoltProjectile> extends EntityModel<T> {
    private final ModelPart model;
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Noitacraft.MOD_ID, "spark_bolt"), "main");

    public SparkBoltModel(ModelPart root) {
        this.model = root.getChild("model");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("model", CubeListBuilder.create()
            .texOffs(8, 4).addBox(-4.75F, 0.9167F, -0.9167F, 1.0F, 2.0F, 2.0F)
            .texOffs(0, 2).addBox(-3.75F, -0.0833F, -0.9167F, 2.0F, 4.0F, 2.0F)
            .texOffs(8, 8).addBox(-3.75F, 0.9167F, 1.0833F, 2.0F, 2.0F, 1.0F)
            .texOffs(8, 11).addBox(-3.75F, 0.9167F, -1.9167F, 2.0F, 2.0F, 1.0F)
            .texOffs(0, 14).addBox(-1.75F, 0.9167F, 1.0833F, 1.0F, 1.0F, 1.0F)
            .texOffs(4, 14).addBox(-1.75F, -0.0833F, 0.0833F, 1.0F, 1.0F, 1.0F)
            .texOffs(14, 4).addBox(-1.75F, 1.9167F, -1.9167F, 1.0F, 1.0F, 1.0F)
            .texOffs(14, 6).addBox(-1.75F, 2.9167F, -0.9167F, 1.0F, 1.0F, 1.0F)
            .texOffs(0, 8).addBox(-1.75F, 0.9167F, -0.9167F, 2.0F, 2.0F, 2.0F)
            .texOffs(8, 2).addBox(0.25F, 1.9167F, 0.0833F, 4.0F, 1.0F, 1.0F)
            .texOffs(0, 0).addBox(0.25F, 0.9167F, -0.9167F, 8.0F, 1.0F, 1.0F)
            .texOffs(0, 12).addBox(0.25F, 1.9167F, -0.9167F, 2.0F, 1.0F, 1.0F),
            PartPose.ZERO);

        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        model.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}


