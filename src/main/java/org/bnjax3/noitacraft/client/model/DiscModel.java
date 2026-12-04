package org.bnjax3.noitacraft.client.model;// Made with Blockbench 5.1.3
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
import org.bnjax3.noitacraft.entity.projectiles.DiscProjectile;
import org.jetbrains.annotations.NotNull;

public class DiscModel<T extends DiscProjectile> extends EntityModel<T> {
    private final ModelPart model;

    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Noitacraft.MOD_ID, "disc"), "main");

    public DiscModel(ModelPart root) {
        this.model = root.getChild("model");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("model", CubeListBuilder.create()
            .texOffs(0, 0).addBox(0.0F, -2.0F, -2.0F, 1.0F, 4.0F, 4.0F)
            .texOffs(0, 8).addBox(0.0F, -3.0F, -2.0F, 1.0F, 1.0F, 1.0F)
            .texOffs(10, 0).addBox(0.0F, -1.0F, -3.0F, 1.0F, 1.0F, 1.0F)
            .texOffs(10, 2).addBox(0.0F, 1.0F, -3.0F, 1.0F, 1.0F, 1.0F)
            .texOffs(4, 8).addBox(0.0F, -3.0F, 0.0F, 1.0F, 1.0F, 1.0F)
            .texOffs(8, 8).addBox(0.0F, -2.0F, 2.0F, 1.0F, 1.0F, 1.0F)
            .texOffs(0, 10).addBox(0.0F, 0.0F, 2.0F, 1.0F, 1.0F, 1.0F)
            .texOffs(4, 10).addBox(0.0F, 2.0F, -1.0F, 1.0F, 1.0F, 1.0F)
            .texOffs(10, 4).addBox(0.0F, 2.0F, 1.0F, 1.0F, 1.0F, 1.0F),
            PartPose.offset(0.5F, 3.0F, 0.0F));

        return LayerDefinition.create(mesh, 16, 16);
    }

    @Override
    public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        model.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}