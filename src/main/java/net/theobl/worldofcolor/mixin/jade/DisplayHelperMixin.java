package net.theobl.worldofcolor.mixin.jade;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.ARGB;
import net.minecraft.world.item.component.DyedItemColor;
import net.theobl.worldofcolor.fluids.ModFluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import snownee.jade.api.fluid.JadeFluidObject;
import snownee.jade.overlay.DisplayHelper;

@Mixin(DisplayHelper.class)
public class DisplayHelperMixin {
    @Definition(id = "col", local = @Local(type = int.class, name = "color"))
    @Definition(id = "color", method = "Lsnownee/jade/util/ClientProxy$FluidSpriteColor;color()I")
    @Expression("col = ?.color()")
    @ModifyVariable(method = "drawFluid(Lnet/minecraft/client/gui/GuiGraphicsExtractor;FFLsnownee/jade/api/fluid/JadeFluidObject;FFJF)V",
            at = @At(value = "MIXINEXTRAS:EXPRESSION", shift = At.Shift.AFTER), name = "color")
    private int test(int color, @Local(name = "fluid") JadeFluidObject fluid) {
        if(fluid.is(ModFluids.DYED_WATER)) {
            DyedItemColor dyedItemColor = fluid.getComponents().get(fluid.typeHolder().components(), DataComponents.DYED_COLOR);
            if (dyedItemColor != null) {
                return ARGB.opaque(dyedItemColor.rgb());
            }
        }
        return color;
    }
}
