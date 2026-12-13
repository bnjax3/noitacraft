package org.bnjax3.noitacraft.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.bnjax3.noitacraft.Noitacraft;
import org.bnjax3.noitacraft.client.model.DiscModel;
import org.bnjax3.noitacraft.client.model.SawbladeModel;
import org.bnjax3.noitacraft.entity.projectiles.DiscProjectile;
import org.bnjax3.noitacraft.entity.projectiles.SawbladeProjectile;
import org.jetbrains.annotations.NotNull;


public class SawbladeRenderer<T extends SawbladeProjectile> extends EntityRenderer<T> {
    private final SawbladeModel<T> model;
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Noitacraft.MOD_ID, "textures/entity/sawblade.png");

    private static final float ROT_CHANGE = 360.0F / 15.0F;

    public SawbladeRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new SawbladeModel<>(context.bakeLayer(SawbladeModel.LAYER_LOCATION));
    }

    @Override
    public void render(T projectile, float yaw, float partialTick, PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, projectile.yRotO, projectile.getYRot())));

        poseStack.mulPose(Axis.ZP.rotationDegrees(0)); // Mth.lerp(partialTick, projectile.xRotO, projectile.getXRot())
        float rotation = (projectile.tickCount + partialTick) * ROT_CHANGE;

        poseStack.translate(0.0F, 9.0F / 16.0F, 0.0F);
        poseStack.mulPose(Axis.XP.rotationDegrees(rotation));
        poseStack.translate(0.0F, -9.0F / 16.0F, 0.0F);

        VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.entityCutout(TEXTURE));
        model.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
        super.render(projectile, yaw, partialTick, poseStack, buffer, packedLight);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T projectile) {
        return TEXTURE;
    }
}
