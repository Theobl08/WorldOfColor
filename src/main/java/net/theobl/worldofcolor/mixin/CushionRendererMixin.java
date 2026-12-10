package net.theobl.worldofcolor.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.CushionRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.CushionRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.theobl.worldofcolor.client.renderer.ModSpriteId;
import net.theobl.worldofcolor.entity.ModEntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

///Simple mixin class that allows the {@code RGB Cushion}'s texture to be correctly animated with the use of texture atlases
@Mixin(CushionRenderer.class)
public abstract class CushionRendererMixin {
    @Definition(id = "submitModel", method = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;III)V")
    @Expression("?.submitModel(?,?,?,?,?,?,?)")
    @WrapOperation(method = "submit(Lnet/minecraft/client/renderer/entity/state/CushionRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
            at = @At("MIXINEXTRAS:EXPRESSION"))
    private void test(SubmitNodeCollector instance, Model<CushionRenderState> model, Object o, PoseStack poseStack, RenderType renderType, int lightCoords, int overlayCoords, int outlineColor, Operation<Void> original) {
        if(o instanceof CushionRenderState state && state.entityType == ModEntityType.RGB_CUSHION.get()) {
            instance.submitModel(
                    model, state, poseStack, state.lightCoords, overlayCoords, -1, ModSpriteId.RGB_ENTITIES_MAPPER.apply(state.texture), Minecraft.getInstance().getAtlasManager(), state.outlineColor
            );
        }
        else {
            original.call(instance, model, o, poseStack, renderType, lightCoords, overlayCoords, outlineColor);
        }
    }
}
