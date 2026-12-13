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
import org.bnjax3.noitacraft.entity.projectiles.SawbladeProjectile;
import org.jetbrains.annotations.NotNull;

public class SawbladeModel<T extends SawbladeProjectile> extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Noitacraft.MOD_ID, "sawblade"), "main");
    private final ModelPart model;

    public SawbladeModel(ModelPart root) {
        ModelPart pivot = root.getChild("pivot");
        this.model = pivot.getChild("model");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition root = meshdefinition.getRoot();

        PartDefinition pivot = root.addOrReplaceChild("pivot", CubeListBuilder.create(), PartPose.ZERO);

        // largest model yet
        PartDefinition model = pivot.addOrReplaceChild("model", CubeListBuilder.create()
            .texOffs(0, 10).addBox(-0.5F, -5.0F, -4.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
            .texOffs(14, 0).addBox(-0.5F, -4.0F, -4.0F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
            .texOffs(22, 15).addBox(-0.5F, -2.0F, -2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
            .texOffs(24, 25).addBox(-0.5F, -1.0F, -2.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(14, 16).addBox(-0.5F, -4.0F, 1.0F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.0F))
            .texOffs(0, 0).addBox(-0.5F, 1.0F, -2.0F, 1.0F, 4.0F, 6.0F, new CubeDeformation(0.0F))
            .texOffs(14, 7).addBox(-0.5F, -2.0F, -5.0F, 1.0F, 6.0F, 3.0F, new CubeDeformation(0.0F))
            .texOffs(8, 17).addBox(-0.5F, -4.0F, 4.0F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(8, 24).addBox(-0.5F, -2.0F, -6.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(0, 25).addBox(-0.5F, -3.0F, -7.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(12, 24).addBox(-0.5F, -1.0F, 5.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(16, 24).addBox(-0.5F, 0.0F, 6.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(4, 25).addBox(-0.5F, 3.0F, 4.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(20, 25).addBox(-0.5F, -5.0F, -5.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(0, 17).addBox(-0.5F, 5.0F, -2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
            .texOffs(22, 11).addBox(-0.5F, 6.0F, -3.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
            .texOffs(22, 22).addBox(-0.5F, 4.0F, -5.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
            .texOffs(22, 19).addBox(-0.5F, -5.0F, 3.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
            .texOffs(26, 0).addBox(-0.5F, -4.0F, 5.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(26, 2).addBox(-0.5F, 5.0F, 3.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(4, 28).addBox(-0.5F, -6.0F, -4.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(26, 4).addBox(-0.5F, 3.0F, -6.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
            .texOffs(0, 21).addBox(-0.5F, -6.0F, -1.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
            .texOffs(22, 7).addBox(-0.5F, -7.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)),
            PartPose.offset(0.0F, 9.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int i, int i1, int i2) {
        model.render(poseStack, vertexConsumer, i, i1, i2);
    }

    @Override
    public void setupAnim(@NotNull T t, float v, float v1, float v2, float v3, float v4) {

    }
}