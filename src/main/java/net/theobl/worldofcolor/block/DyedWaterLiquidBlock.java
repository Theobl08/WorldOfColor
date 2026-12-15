package net.theobl.worldofcolor.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.neoforged.neoforge.fluids.FluidInstance;
import net.neoforged.neoforge.fluids.FluidStack;
import net.theobl.worldofcolor.block.entity.DyedWaterLiquidBlockEntity;
import org.jspecify.annotations.Nullable;

public class DyedWaterLiquidBlock extends LiquidBlock implements EntityBlock {
    public DyedWaterLiquidBlock(FlowingFluid fluid, Properties properties) {
        super(fluid, properties);
    }

    @Override
    public FluidStack pickupFluid(@Nullable LivingEntity user, Level level, BlockPos pos, BlockState state) {
        if (state.getValue(LEVEL) == 0) {
            FluidStack result = new FluidStack(this.fluid, FluidInstance.BUCKET_VOLUME);
            if(level.getBlockEntity(pos) instanceof DyedWaterLiquidBlockEntity blockEntity) {
                result.set(DataComponents.DYED_COLOR, blockEntity.getColor());
            }
            level.setBlock(pos, Blocks.AIR.defaultBlockState(), UPDATE_NEIGHBORS | UPDATE_CLIENTS | UPDATE_IMMEDIATE);
            return result;
        } else {
            return FluidStack.EMPTY;
        }
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new DyedWaterLiquidBlockEntity(worldPosition, blockState);
    }
}
