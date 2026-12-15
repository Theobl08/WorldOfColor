package net.theobl.worldofcolor.fluids;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.InsideBlockEffectType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.WaterFluid;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.theobl.worldofcolor.block.entity.DyedWaterLiquidBlockEntity;
import net.theobl.worldofcolor.item.ModItems;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

@NullMarked
public class DyedWaterFluid extends BaseFlowingFluid {
    protected DyedWaterFluid(Properties properties, @Nullable Supplier<? extends LiquidBlock> block) {
        super(properties, block);
    }

    @Override
    protected void spreadTo(LevelAccessor level, BlockPos pos, BlockState state, Direction direction, FluidState target) {
        super.spreadTo(level, pos, state, direction, target);

        if(level.getBlockEntity(pos) instanceof DyedWaterLiquidBlockEntity blockEntity) {
            BlockPos sourcePos = pos.relative(direction.getOpposite());

            if(level.getBlockEntity(sourcePos) instanceof DyedWaterLiquidBlockEntity sourceBlockEntity) {
                blockEntity.setColor(sourceBlockEntity.getColor());
            }
        }
    }

    @Override
    protected boolean canConvertToSource(ServerLevel level) {
        return level.getGameRules().get(GameRules.WATER_SOURCE_CONVERSION);
    }

    @Override
    public double getFlowScale(Level level) {
        return WaterFluid.FLOW_SCALE;
    }

    @Override
    public ItemStack getBucket(FluidStack fluidStack) {
        ItemStack bucket = super.getBucket(fluidStack);
        bucket.copyFrom(DataComponents.DYED_COLOR, fluidStack);
        return bucket;
    }

    @Override
    public ItemStack getBucket(BlockGetter level, BlockPos pos, FluidState fluidState) {
        if (level.getBlockEntity(pos) instanceof DyedWaterLiquidBlockEntity blockEntity) {
            ItemStack stack = new ItemStack(ModItems.DYED_WATER_BUCKET.value());
            stack.set(DataComponents.DYED_COLOR, blockEntity.getColor());
            return stack;
        }

        return ItemStack.EMPTY;
    }

    @Override
    public void appendHoverText(FluidStack fluidStack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        DyedItemColor color = fluidStack.get(DataComponents.DYED_COLOR);
        if (color != null) {
            //Remove the alpha channel from the tooltip
            new DyedItemColor(ARGB.transparent(color.rgb())).addToTooltip(context, builder, tooltipFlag, fluidStack);
        }
    }

    @Override
    public void onPlace(LevelAccessor level, BlockPos pos, FluidState fluidState, FluidStack stack) {
        if(level.getBlockEntity(pos) instanceof DyedWaterLiquidBlockEntity blockEntity) {
            blockEntity.setColor(stack.getOrDefault(DataComponents.DYED_COLOR, DyedWaterLiquidBlockEntity.NORMAL_WATER_COLOR));
        }
    }

    @Override
    public FluidResource getFluidTypeFromLevel(BlockGetter level, BlockPos pos, FluidState fluidState) {
        if (level.getBlockEntity(pos) instanceof DyedWaterLiquidBlockEntity blockEntity) {
            return FluidResource.of(ModFluids.DYED_WATER, DataComponentPatch.builder()
                    .set(DataComponents.DYED_COLOR, blockEntity.getColor())
                    .build());
        }

        return FluidResource.EMPTY;
    }

    @Override
    public FluidStack getFluidStackFromItemStack(ItemStack stack) {
        FluidStack fluid = super.getFluidStackFromItemStack(stack);
        fluid.copyFrom(DataComponents.DYED_COLOR, stack);
        return fluid;
    }
}
