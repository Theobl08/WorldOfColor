package net.theobl.worldofcolor.compat.jade;

import net.minecraft.resources.Identifier;
import net.theobl.worldofcolor.WorldOfColor;
import net.theobl.worldofcolor.block.DyedWaterCauldronBlock;
import net.theobl.worldofcolor.block.DyedWaterLiquidBlock;
import net.theobl.worldofcolor.block.entity.DyedWaterCauldronBlockEntity;
import net.theobl.worldofcolor.block.entity.DyedWaterLiquidBlockEntity;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class WorldOfColorJadePlugin implements IWailaPlugin {
    protected static Identifier DYED_WATER_CAULDRON = WorldOfColor.asResource("dyed_water_cauldron");
    protected static Identifier DYED_WATER_LIQUID = WorldOfColor.asResource("dyed_water_liquid");

    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(DyedWaterCauldronProvider.INSTANCE, DyedWaterCauldronBlockEntity.class);
        registration.registerBlockDataProvider(DyedWaterLiquidProvider.INSTANCE, DyedWaterLiquidBlockEntity.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(DyedWaterCauldronProvider.Client.INSTANCE, DyedWaterCauldronBlock.class);
        registration.registerBlockComponent(DyedWaterLiquidProvider.Client.INSTANCE, DyedWaterLiquidBlock.class);
        registration.registerBlockIcon(DyedWaterLiquidProvider.Client.INSTANCE, DyedWaterLiquidBlock.class);
    }
}
