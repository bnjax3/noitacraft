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
import org.bnjax3.noitacraft.entity.projectiles.BouncyBallProjectile;
import org.jetbrains.annotations.NotNull;

public class BouncyBallModel<T extends BouncyBallProjectile> extends EntityModel<T> {
    private final ModelPart model;
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Noitacraft.MOD_ID, "bouncy_ball"), "main");

    public BouncyBallModel(ModelPart root) {
        this.model = root.getChild("model");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("model", CubeListBuilder.create()
            .texOffs(0, 0).addBox(0.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F)
            .texOffs(0, 4).addBox(0.0F, 1.0F, -1.0F, 2.0F, 1.0F, 2.0F)
            .texOffs(0, 7).addBox(0.0F, -2.0F, -1.0F, 2.0F, 1.0F, 2.0F)

            .texOffs(8, 0).addBox(2.0F, -1.0F, -1.0F, 2.0F, 1.0F, 2.0F)
            .texOffs(8, 3).addBox(0.0F, -1.0F, -3.0F, 2.0F, 1.0F, 2.0F)
            .texOffs(8, 0).addBox(0.0F, -1.0F, 1.0F, 2.0F, 1.0F, 2.0F)
            .texOffs(8, 9).addBox(-2.0F, -1.0F, -1.0F, 2.0F, 1.0F, 2.0F),
            PartPose.offset(0.0F, 2.0F, 0.0F));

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