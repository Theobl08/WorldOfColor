package net.theobl.worldofcolor.fluids;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.InsideBlockEffectType;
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
import net.theobl.worldofcolor.block.entity.DyedWaterLiquidBlockEntity;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.Map;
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

    private static boolean isSameColor(FluidState fluidState, Fluid other, BlockGetter level, BlockPos pos, BlockPos relativePos) {
        return //fluidState.getType().isSame(other)
                /*&&*/ level.getBlockEntity(pos) instanceof DyedWaterLiquidBlockEntity blockEntity
                && level.getBlockEntity(relativePos) instanceof DyedWaterLiquidBlockEntity relativeBlockEntity
                && blockEntity.getColor() == relativeBlockEntity.getColor();
    }
}
