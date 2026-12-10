package org.bnjax3.noitacraft.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import org.bnjax3.noitacraft.Noitacraft;
import org.bnjax3.noitacraft.entity.projectiles.DiscProjectile;
import org.jetbrains.annotations.NotNull;

public class DiscModel<T extends DiscProjectile> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Noitacraft.MOD_ID, "disc"), "main");
    private final ModelPart model;

    public DiscModel(ModelPart root) {
        ModelPart pivot = root.getChild("pivot");
        this.model = pivot.getChild("model");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition root = meshdefinition.getRoot();

        PartDefinition pivot = root.addOrReplaceChild("pivot", CubeListBuilder.create(), PartPose.ZERO);

        PartDefinition model = pivot.addOrReplaceChild("model", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -4.0F, -2.0F, 1.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
            .texOffs(10, 0).addBox(-0.5F, -3.0F, -3.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(0, 12).addBox(-0.5F, -2.0F, 3.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(4, 12).addBox(-0.5F, -2.0F, -4.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(10, 7).addBox(-0.5F, -3.0F, 2.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(14, 9).addBox(-0.5F, 2.0F, -4.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(12, 16).addBox(-0.5F, 3.0F, 2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(14, 3).addBox(-0.5F, 4.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
            .texOffs(8, 14).addBox(-0.5F, 0.0F, -5.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(12, 14).addBox(-0.5F, -4.0F, -3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(14, 0).addBox(-0.5F, -5.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
            .texOffs(14, 11).addBox(-0.5F, -3.0F, 3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(14, 6).addBox(-0.5F, -2.0F, 4.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
            PartPose.offset(0.0F, 5, 0.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void setupAnim(@NotNull DiscProjectile entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

    }

    @Override
    public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int i, int i1, int i2) {
        model.render(poseStack, vertexConsumer, i, i1, i2);
    }
}