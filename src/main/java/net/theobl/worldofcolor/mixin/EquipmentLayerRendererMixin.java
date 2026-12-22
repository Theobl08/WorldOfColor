package net.theobl.worldofcolor.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.UvMapping;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.Identifier;
import net.theobl.worldofcolor.WorldOfColor;
import net.theobl.worldofcolor.client.renderer.ModSpriteId;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

///Simple mixin class that allows the {@code RGB Harness}'s texture to be correctly animated with the use of texture atlases
@Mixin(EquipmentLayerRenderer.class)
public abstract class EquipmentLayerRendererMixin {
    @Definition(id = "submitModel", method = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/UvMapping;I)V")
    @Expression("?.submitModel(?,?,?,?,?,?,?,?,?)")
    @WrapOperation(method = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)I",
            at = @At("MIXINEXTRAS:EXPRESSION"))
    private <S> void test(OrderedSubmitNodeCollector instance, Model<? super S> model, S state, PoseStack poseStack, RenderType renderType, int lightCoords, int overlayCoords, int color, @Nullable UvMapping uvMapping, int outlineColor, Operation<Void> original,
                          @Local(name = "layerTexture")/*false error, the local is correctly captured, it's just MCDEV complaining about nothing*/ Identifier layerTexture) {
        if(layerTexture.getPath().equals("textures/entity/equipment/happy_ghast_body/rgb_harness.png")) {
            instance.submitModel(
                    model, state, poseStack, lightCoords, overlayCoords, color, ModSpriteId.RGB_ENTITIES_MAPPER.apply(WorldOfColor.asResource("equipment/happy_ghast_body/rgb_harness")), Minecraft.getInstance().getAtlasManager(), outlineColor
            );
        }
        else if(layerTexture.getPath().equals("textures/entity/equipment/llama_body/rgb.png")) {
            instance.submitModel(
                    model, state, poseStack, lightCoords, overlayCoords, color, ModSpriteId.RGB_ENTITIES_MAPPER.apply(WorldOfColor.asResource("equipment/llama_body/rgb")), Minecraft.getInstance().getAtlasManager(), outlineColor
            );
        }
        else {
            original.call(instance, model, state, poseStack, renderType, lightCoords, overlayCoords, color, uvMapping, outlineColor);
        }
    }
}
