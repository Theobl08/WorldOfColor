package net.theobl.worldofcolor.datagen;

import net.minecraft.data.tags.BlockItemTagsProvider;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.tags.*;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.theobl.worldofcolor.block.ModBlocks;
import net.theobl.worldofcolor.tags.ModTags;
import net.theobl.worldofcolor.util.ModUtil;

import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;
import java.util.stream.Stream;

///A specialized version of [BlockItemTagsProvider]
public class ModBlockItemTagsProvider {
    private final Function<BlockItemTagId, IntrinsicHolderCombinedAppender> tagSupplier;

    public ModBlockItemTagsProvider(Function<BlockItemTagId, IntrinsicHolderCombinedAppender> tagSupplier) {
        this.tagSupplier = tagSupplier;
    }

    protected IntrinsicHolderCombinedAppender tag(BlockItemTagId tag) {
        return this.tagSupplier.apply(tag);
    }

    public void run() {
        for (DeferredHolder<Block, ? extends Block> block : ModBlocks.BLOCKS.getEntries()) {
            if(block.get() instanceof SaplingBlock) {
                this.tag(BlockItemTags.SAPLINGS).add(block);
            }
            else if(block.get() instanceof LeavesBlock) {
                this.tag(BlockItemTags.LEAVES).add(block);
            }
            else if (block.get() instanceof StairBlock) {
                if(!ModBlocks.COLORED_STAIRS.asList().contains(block)) this.tag(BlockItemTags.STAIRS).add(block);
            }
            else if (block.get() instanceof SlabBlock) {
                if(!ModBlocks.COLORED_SLABS.asList().contains(block)) this.tag(BlockItemTags.SLABS).add(block);
            }
            else if (block.get() instanceof WallBlock) {
                this.tag(BlockItemTags.WALLS).add(block);
            }
            else if (block.get() instanceof DoorBlock && !ModBlocks.COLORED_DOORS.asList().contains(block)) {
                this.tag(BlockItemTags.DOORS).add(block);
            }
            else if (block.get() instanceof TrapDoorBlock && !ModBlocks.COLORED_TRAPDOORS.asList().contains(block)) {
                this.tag(BlockItemTags.TRAPDOORS).add(block);
            }
            else if (block.get() instanceof StandingSignBlock) {
                this.tag(BlockItemTags.SIGNS).add(block);
            }
            else if (block.get() instanceof CeilingHangingSignBlock) {
                this.tag(BlockItemTags.HANGING_SIGNS).add(block);
            }
            else if (block.get() instanceof ShelfBlock) {
                this.tag(BlockItemTags.WOODEN_SHELVES).add(block);
            }
            else if (block.get() instanceof SlimeBlock) {
                this.tag(Tags.BlockItems.STORAGE_BLOCKS_SLIME).add(block);
            }
            else if (block.get() instanceof IronBarsBlock && !block.getId().getPath().contains("glass")) {
                this.tag(BlockItemTags.BARS).add(block);
            }
            else if (block.get() instanceof ChainBlock) {
                this.tag(BlockItemTags.CHAINS).add(block);
            }
            else if (block.get() instanceof LanternBlock) {
                this.tag(BlockItemTags.LANTERNS).add(block);
            }
            else if(block.get() instanceof LightningRodBlock) {
                this.tag(BlockItemTags.LIGHTNING_RODS).add(block);
            }
            else if(block.get() instanceof CopperChestBlock) {
                this.tag(BlockItemTags.COPPER_CHESTS).add(block);
            }
            else if(block.get() instanceof CopperGolemStatueBlock) {
                this.tag(BlockItemTags.COPPER_GOLEM_STATUES).add(block);
            }
            else if(block.get() instanceof FlowerBlock) {
                this.tag(BlockItemTags.SMALL_FLOWERS).add(block);
                this.tag(BlockItemTags.BEE_FOOD).add(block);
            }
        }
        this.tag(BlockItemTags.WOOL).addAll(ModBlocks.CLASSIC_WOOLS).add(ModBlocks.RGB_WOOL).add(ModBlocks.MISSINGNO_WOOL);
        this.tag(BlockItemTags.WOOL_STAIRS).addAll(ModBlocks.CLASSIC_WOOL_STAIRS).add(ModBlocks.RGB_WOOL_STAIRS).add(ModBlocks.MISSINGNO_WOOL_STAIRS);
        this.tag(BlockItemTags.WOOL_SLABS).addAll(ModBlocks.CLASSIC_WOOL_SLABS).add(ModBlocks.RGB_WOOL_SLAB).add(ModBlocks.MISSINGNO_WOOL_SLAB);
        this.tag(BlockItemTags.WOOL_CARPETS).addAll(ModBlocks.CLASSIC_CARPETS).add(ModBlocks.RGB_CARPET).add(ModBlocks.MISSINGNO_CARPET);
        this.tag(Tags.BlockItems.STRIPPED_LOGS).addAll(ModBlocks.COLORED_STRIPPED_LOGS);
        this.tag(Tags.BlockItems.STRIPPED_WOODS).addAll(ModBlocks.COLORED_STRIPPED_WOODS);
        this.tag(BlockItemTags.PLANKS).addAll(ModBlocks.COLORED_PLANKS);
        this.tag(BlockItemTags.WOODEN_STAIRS).addAll(ModBlocks.COLORED_STAIRS);
        this.tag(BlockItemTags.WOODEN_SLABS).addAll(ModBlocks.COLORED_SLABS);
        this.tag(BlockItemTags.WOODEN_FENCES).addAll(ModBlocks.COLORED_FENCES);
        this.tag(BlockItemTags.FENCE_GATES).addAll(ModBlocks.COLORED_FENCE_GATES);
        this.tag(Tags.BlockItems.FENCE_GATES_WOODEN).addAll(ModBlocks.COLORED_FENCE_GATES);
        this.tag(BlockItemTags.WOODEN_DOORS).addAll(ModBlocks.COLORED_DOORS);
        this.tag(BlockItemTags.WOODEN_TRAPDOORS).addAll(ModBlocks.COLORED_TRAPDOORS);
        this.tag(BlockItemTags.WOODEN_PRESSURE_PLATES).addAll(ModBlocks.COLORED_PRESSURE_PLATES);
        this.tag(BlockItemTags.WOODEN_BUTTONS).addAll(ModBlocks.COLORED_BUTTONS);
        this.tag(BlockItemTags.TERRACOTTA).add(ModBlocks.RGB_TERRACOTTA).add(ModBlocks.MISSINGNO_TERRACOTTA);
        this.tag(BlockItemTags.CONCRETE_POWDERS).add(ModBlocks.RGB_CONCRETE_POWDER).add(ModBlocks.MISSINGNO_CONCRETE_POWDER);
        this.tag(BlockItemTags.SHULKER_BOXES).add(ModBlocks.RGB_SHULKER_BOX).add(ModBlocks.MISSINGNO_SHULKER_BOX);
        this.tag(BlockItemTags.CANDLES).add(ModBlocks.RGB_CANDLE).add(ModBlocks.MISSINGNO_CANDLE);
        this.tag(BlockItemTags.BEDS).add(ModBlocks.RGB_BED).add(ModBlocks.MISSINGNO_BED);
        this.tag(Tags.BlockItems.CONCRETES).add(ModBlocks.RGB_CONCRETE).add(ModBlocks.MISSINGNO_CONCRETE);
        this.tag(BlockItemTags.CONCRETE).add(ModBlocks.RGB_CONCRETE).add(ModBlocks.MISSINGNO_CONCRETE);
        this.tag(BlockItemTags.CONCRETE_STAIRS).add(ModBlocks.RGB_CONCRETE_STAIRS).add(ModBlocks.MISSINGNO_CONCRETE_STAIRS);
        this.tag(BlockItemTags.CONCRETE_SLABS).add(ModBlocks.RGB_CONCRETE_SLAB).add(ModBlocks.MISSINGNO_CONCRETE_SLAB);
        this.tag(Tags.BlockItems.GLASS_BLOCKS_CHEAP).add(ModBlocks.RGB_STAINED_GLASS).add(ModBlocks.MISSINGNO_STAINED_GLASS).add(ModBlocks.HARDENED_GLASS).addAll(ModBlocks.HARDENED_STAINED_GLASS);
        this.tag(Tags.BlockItems.GLASS_PANES).add(ModBlocks.RGB_STAINED_GLASS_PANE).add(ModBlocks.MISSINGNO_STAINED_GLASS_PANE).addAll(ModBlocks.HARDENED_STAINED_GLASS_PANE).add(ModBlocks.HARDENED_GLASS_PANE);
        this.tag(Tags.BlockItems.GLASS_BLOCKS_COLORLESS).add(ModBlocks.HARDENED_GLASS);
        this.tag(Tags.BlockItems.GLASS_PANES_COLORLESS).add(ModBlocks.HARDENED_GLASS_PANE);
        this.tag(Tags.BlockItems.GLAZED_TERRACOTTAS).add(ModBlocks.RGB_GLAZED_TERRACOTTA).add(ModBlocks.MISSINGNO_GLAZED_TERRACOTTA);
        this.tag(BlockItemTags.GLAZED_TERRACOTTA).add(ModBlocks.RGB_GLAZED_TERRACOTTA).add(ModBlocks.MISSINGNO_GLAZED_TERRACOTTA);

        for (DyeColor color : ModUtil.COLORS) {
            BlockItemTagId tagKey = new BlockItemTagId(ModTags.Blocks.COLORED_LOGS.pick(color), ModTags.Items.COLORED_LOGS.pick(color));
            this.tag(tagKey).add(ModBlocks.COLORED_LOGS.pick(color),
                    ModBlocks.COLORED_WOODS.pick(color),
                    ModBlocks.COLORED_STRIPPED_LOGS.pick(color),
                    ModBlocks.COLORED_STRIPPED_WOODS.pick(color));
            this.tag(BlockItemTags.LOGS_THAT_BURN).addTag(tagKey);
        }
    }

    public static IntrinsicHolderCombinedAppender wrapForBlocks(TagAppender<Block> appender) {
        return new IntrinsicHolderCombinedAppender(appender) {
            @Override
            IntrinsicHolderCombinedAppender addTag(BlockItemTagId id) {
                appender.addTag(id.block());
                return this;
            }
        };
    }

    public static IntrinsicHolderCombinedAppender wrapForItems(TagAppender<Item> appender) {
        return new IntrinsicHolderCombinedAppender(appender) {
            @Override
            IntrinsicHolderCombinedAppender addTag(BlockItemTagId id) {
                appender.addTag(id.item());
                return this;
            }
        };
    }

    public abstract static class IntrinsicHolderCombinedAppender {
        private final TagAppender<?> appender;
        public IntrinsicHolderCombinedAppender(TagAppender<?> appender) {
            this.appender = appender;
        }

        public <H extends DeferredHolder<?, ?>> IntrinsicHolderCombinedAppender addAll(Stream<H> ids) {
            ids.forEach(id -> appender.add(TagEntry.element(id.getId())));
            return this;
        }

        abstract IntrinsicHolderCombinedAppender addTag(BlockItemTagId id);

        public IntrinsicHolderCombinedAppender addTag(BlockItemTagId... ids) {
            for (BlockItemTagId id : ids) {
                this.addTag(id);
            }

            return this;
        }

        public final IntrinsicHolderCombinedAppender add(DeferredHolder<?, ?>... ids) {
            this.addAll(Arrays.stream(ids));
            return this;
        }

        public <H extends DeferredHolder<?, ?>> IntrinsicHolderCombinedAppender addAll(Collection<H> ids) {
            this.addAll(ids.stream());
            return this;
        }

        public <H extends DeferredHolder<?, ?>> IntrinsicHolderCombinedAppender addAll(Group<H> ids) {
            ids.forEach(this::add);
            return this;
        }
    }
}
