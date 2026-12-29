package com.example.noholograms.mixin;

import com.example.noholograms.NoHologramsClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.decoration.DisplayEntity;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderer.class)
public abstract class HideHologramsMixin<T extends Entity, S extends EntityRenderState> {

    @Inject(method = "renderLabelIfPresent", at = @At("HEAD"), cancellable = true)
    private void hideLabels(S state, Text text, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, CallbackInfo ci) {
        if (NoHologramsClient.hideHolograms) {
            ci.cancel();
        }
    }

    @Inject(method = "hasLabel", at = @At("HEAD"), cancellable = true)
    private void disableHologramCheck(T entity, double squaredDistanceToCamera, CallbackInfoReturnable<Boolean> cir) {
        if (NoHologramsClient.hideHolograms && (entity instanceof ArmorStandEntity && entity.isInvisible() || entity instanceof DisplayEntity.TextDisplayEntity)) {
            cir.setReturnValue(false);
        }
    }
}