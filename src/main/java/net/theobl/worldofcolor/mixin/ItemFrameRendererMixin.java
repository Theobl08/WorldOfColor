package net.theobl.worldofcolor.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.entity.ItemFrameRenderer;
import net.minecraft.client.renderer.entity.state.ItemFrameRenderState;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.level.block.state.BlockState;
import net.theobl.worldofcolor.client.resources.model.ModBlockStateDefinitions;
import net.theobl.worldofcolor.entity.ColoredItemFrame;
import net.theobl.worldofcolor.entity.ModEntityType;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemFrameRenderer.class)
public abstract class ItemFrameRendererMixin {
    @Shadow
    @Final
    private BlockModelResolver blockModelResolver;

    @Definition(id = "entity", local = @Local(type = ItemFrame.class, name = "entity", argsOnly = true))
    @Definition(id = "is", method = "Lnet/minecraft/world/entity/decoration/ItemFrame;is(Ljava/lang/Object;)Z")
    @Definition(id = "GLOW_ITEM_FRAME", field = "Lnet/minecraft/world/entity/EntityTypes;GLOW_ITEM_FRAME:Lnet/minecraft/world/entity/EntityType;")
    @Expression("entity.is(GLOW_ITEM_FRAME)")
    @ModifyExpressionValue(method = {
                    "extractRenderState(Lnet/minecraft/world/entity/decoration/ItemFrame;Lnet/minecraft/client/renderer/entity/state/ItemFrameRenderState;F)V",
                    "getBlockLightLevel(Lnet/minecraft/world/entity/decoration/ItemFrame;Lnet/minecraft/core/BlockPos;)I"
            }, at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean isGlowing(boolean original, ItemFrame entity) {
        return original || ModEntityType.COLORED_GLOW_ITEM_FRAMES.map(Holder::value).asList().contains(entity.getType());
    }

    @Definition(id = "updateForItemFrame", method = "Lnet/minecraft/client/renderer/block/BlockModelResolver;updateForItemFrame(Lnet/minecraft/client/renderer/block/BlockModelRenderState;ZZ)V")
    @Definition(id = "blockModelResolver", field = "Lnet/minecraft/client/renderer/entity/ItemFrameRenderer;blockModelResolver:Lnet/minecraft/client/renderer/block/BlockModelResolver;")
    @Expression("this.blockModelResolver.updateForItemFrame(?, ?, ?)")
    @WrapOperation(method = "extractRenderState(Lnet/minecraft/world/entity/decoration/ItemFrame;Lnet/minecraft/client/renderer/entity/state/ItemFrameRenderState;F)V",
            at = @At("MIXINEXTRAS:EXPRESSION"))
    private void getColoredItemFrameFakeBlockstate(BlockModelResolver instance, BlockModelRenderState renderState, boolean isGlowing, boolean map, Operation<Void> original, @Local(argsOnly = true) ItemFrame entity, @Local(argsOnly = true) ItemFrameRenderState state) {
        if(entity instanceof ColoredItemFrame itemFrame) {
            BlockState fakeState = ModBlockStateDefinitions.getItemFrameFakeState(itemFrame.getColor(), isGlowing, state.mapId != null);
            this.blockModelResolver.update(renderState, fakeState, ItemFrameRenderer.BLOCK_DISPLAY_CONTEXT);
            return;
        }
        original.call(instance, renderState, isGlowing, map);
    }
}
