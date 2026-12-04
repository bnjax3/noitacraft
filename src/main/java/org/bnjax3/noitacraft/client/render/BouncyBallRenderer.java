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
import org.bnjax3.noitacraft.client.model.BouncyBallModel;
import org.bnjax3.noitacraft.entity.projectiles.BouncyBallProjectile;
import org.jetbrains.annotations.NotNull;

public class BouncyBallRenderer<T extends BouncyBallProjectile> extends EntityRenderer<T> {
    private final BouncyBallModel<T> model;
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Noitacraft.MOD_ID, "textures/entity/bouncy_ball.png");

    public BouncyBallRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new BouncyBallModel<>(context.bakeLayer(BouncyBallModel.LAYER_LOCATION));
    }

    @Override
    public void render(T projectile, float yaw, float partialTick, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTick, projectile.yRotO, projectile.getYRot()) - 90.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(partialTick, projectile.xRotO, projectile.getXRot())));
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));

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
