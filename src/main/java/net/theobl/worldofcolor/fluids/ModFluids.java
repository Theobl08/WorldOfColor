package net.theobl.worldofcolor.fluids;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Util;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.level.material.WaterFluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.theobl.worldofcolor.WorldOfColor;
import net.theobl.worldofcolor.block.ModBlocks;
import net.theobl.worldofcolor.item.ModItems;

public class ModFluids {
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, WorldOfColor.MODID);

    public static final DeferredHolder<Fluid, DyedWaterFluid> DYED_WATER = FLUIDS.register(
            "dyed_water",
            () -> new DyedWaterFluid(
                    Fluid.Properties.of()
                            .bucketItem(ModItems.DYED_WATER_BUCKET.key())
                            .soundEvent(SoundEvents.BUCKET_FILL)
                            .dripParticle(ParticleTypes.DRIPPING_WATER)
                            .explosionResistance(100.0F)
                            .drag(0.8F)
                            .fogType(FogType.WATER)
                            .useCameraPositionForFogDetection()
                            .fallDistanceMultiplier(0.0F)
//                            .dripstoneTransferProbability(0.17578125)
                            .pathfindable()
                            // Neo: apply extended properties
                            .descriptionId(Util.makeDescriptionId("block", ModBlocks.DYED_WATER.getId()))
                            .canExtinguish(true)
                            .supportsBoating(true)
                            .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
                            .sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH)
                            .canHydrate(true),
                    ModBlocks.DYED_WATER
            )
    );
    public static final DeferredHolder<Fluid, BaseFlowingFluid> RGB_WATER = FLUIDS.register(
            "rgb_water",
            () -> new BaseFlowingFluid(
                    Fluid.Properties.of()
                            .bucketItem(ModItems.RGB_WATER_BUCKET.key())
                            .soundEvent(SoundEvents.BUCKET_FILL)
                            .dripParticle(ParticleTypes.DRIPPING_WATER)
                            .explosionResistance(100.0F)
                            .drag(0.8F)
                            .fogType(FogType.WATER)
                            .useCameraPositionForFogDetection()
                            .fallDistanceMultiplier(0.0F)
//                            .dripstoneTransferProbability(0.17578125)
                            .pathfindable()
                            // Neo: apply extended properties
                            .descriptionId(Util.makeDescriptionId("block", ModBlocks.RGB_WATER.getId()))
                            .canExtinguish(true)
                            .supportsBoating(true)
                            .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
                            .sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH)
                            .canHydrate(true),
                    ModBlocks.RGB_WATER
            ) {
                @Override
                protected boolean canConvertToSource(ServerLevel level) {
                    return level.getGameRules().get(GameRules.WATER_SOURCE_CONVERSION);
                }

                @Override
                public double getFlowScale(Level level) {
                    return WaterFluid.FLOW_SCALE;
                }
            }
    );

    public static void register(IEventBus eventBus) {
        FLUIDS.register(eventBus);
    }
}
