package net.theobl.worldofcolor.compat.jade;

import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.DyedItemColor;
import net.neoforged.neoforge.fluids.FluidInstance;
import net.theobl.worldofcolor.block.entity.DyedWaterLiquidBlockEntity;
import net.theobl.worldofcolor.fluids.ModFluids;
import org.jspecify.annotations.Nullable;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.StreamServerDataProvider;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.fluid.JadeFluidObject;
import snownee.jade.api.ui.Element;
import snownee.jade.api.ui.JadeUI;

public class DyedWaterLiquidProvider implements StreamServerDataProvider<BlockAccessor, DyedItemColor> {
    protected static final DyedWaterLiquidProvider INSTANCE = new DyedWaterLiquidProvider();

    @Override
    public @Nullable DyedItemColor streamData(BlockAccessor accessor) {
        DyedWaterLiquidBlockEntity blockEntity = accessor.typedBlockEntity();
        return blockEntity.getColor();
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, DyedItemColor> streamCodec() {
        return DyedItemColor.STREAM_CODEC.cast();
    }

    @Override
    public Identifier getUid() {
        return WorldOfColorJadePlugin.DYED_WATER_LIQUID;
    }

    public static class Client implements IBlockComponentProvider {
        protected static final Client INSTANCE = new Client();

        @Override
        public @Nullable Element getIcon(BlockAccessor accessor, IPluginConfig config, @Nullable Element currentIcon) {
            DyedItemColor color = DyedWaterLiquidProvider.INSTANCE.decodeFromData(accessor).orElse(null);
            if(color == null)
                return null;
            return JadeUI.fluid(
                    new JadeFluidObject(
                            ModFluids.DYED_WATER,
                            FluidInstance.BUCKET_VOLUME,
                            DataComponentPatch.builder().set(DataComponents.DYED_COLOR, color).build()
                    )
            );
        }

        @Override
        public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig iPluginConfig) {
            DyedItemColor data = DyedWaterLiquidProvider.INSTANCE.decodeFromData(accessor).orElse(null);
            if(data == null) return;
            data.addToTooltip(Item.TooltipContext.EMPTY, tooltip::add, TooltipFlag.ADVANCED, DataComponentMap.EMPTY);
        }

        @Override
        public Identifier getUid() {
            return WorldOfColorJadePlugin.DYED_WATER_LIQUID;
        }
    }
}
