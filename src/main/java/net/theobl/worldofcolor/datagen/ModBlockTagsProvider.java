package net.theobl.worldofcolor.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockItemTagId;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.theobl.worldofcolor.WorldOfColor;
import net.theobl.worldofcolor.block.ColoringColorCollection;
import net.theobl.worldofcolor.block.ModBlocks;
import net.theobl.worldofcolor.tags.ModTags;
import net.theobl.worldofcolor.util.ModUtil;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.*;
import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected IntrinsicHolderTagAppender<Block> tag(TagKey<Block> tag) {
        return new IntrinsicHolderTagAppender<>(super.tag(tag));
    }

    private IntrinsicHolderTagAppender<Block> tag(BlockItemTagId tag) {
        return tag(tag.block());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void addTags(HolderLookup.Provider provider) {
        new ModBlockItemTagsProvider(tag -> ModBlockItemTagsProvider.wrapForBlocks(this.tag(tag))).run();
        for (DeferredHolder<Block, ? extends Block> block : ModBlocks.BLOCKS.getEntries()) {
            if(mineableWithPickaxe((DeferredBlock<Block>) block) || block == ModBlocks.RGB_TERRACOTTA) {
                this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(block);
            }

            if (ModUtil.name(block).contains("copper") && !(block.get() instanceof LanternBlock)){
                this.tag(BlockTags.NEEDS_STONE_TOOL).add(block);
            }

            if (block.get() instanceof WallSignBlock) {
                this.tag(BlockTags.WALL_SIGNS).add(block);
            }
            else if (block.get() instanceof WallHangingSignBlock) {
                this.tag(BlockTags.WALL_HANGING_SIGNS).add(block);
            }
            else if (block.get() instanceof FlowerPotBlock) {
                this.tag(BlockTags.FLOWER_POTS).add(block);
            }
        }
        this.tag(BlockTags.BLOCKS_MOTION_NO_LEAVES)
                .add(ModBlocks.RGB_STAINED_GLASS, ModBlocks.MISSINGNO_STAINED_GLASS)
                .add(ModBlocks.RGB_STAINED_GLASS_PANE, ModBlocks.MISSINGNO_STAINED_GLASS_PANE)
                .add(ModBlocks.HARDENED_GLASS)
                .addAll(ModBlocks.HARDENED_STAINED_GLASS)
                .add(ModBlocks.HARDENED_GLASS_PANE)
                .addAll(ModBlocks.HARDENED_STAINED_GLASS_PANE);
        this.tag(BlockTags.IMPERMEABLE).add(ModBlocks.RGB_STAINED_GLASS).add(ModBlocks.MISSINGNO_STAINED_GLASS);
        this.tag(BlockTags.CANDLE_CAKES).add(ModBlocks.RGB_CANDLE_CAKE).add(ModBlocks.MISSINGNO_CANDLE_CAKE);
        this.tag(BlockTags.BANNERS).add(ModBlocks.RGB_BANNER, ModBlocks.RGB_WALL_BANNER);

        for (DyeColor color : ModUtil.COLORS) {
            this.tag(BlockTags.CAULDRONS)
                    .add(ModBlocks.COLORED_CAULDRONS.pick(color))
                    .add(ModBlocks.COLORED_WATER_CAULDRONS.pick(color))
                    .add(ModBlocks.COLORED_LAVA_CAULDRONS.pick(color))
                    .add(ModBlocks.COLORED_POWDER_SNOW_CAULDRONS.pick(color));
        }

        List<ColorCollection<DeferredBlock<Block>>> dyeableBlocks = dyeableBlocks();
        dyeableBlocks.forEach(this::addColored);
        addColored(ModBlocks.SIMPLE_COLORED_BLOCKS);
        addColored(ModBlocks.COLORED_BRICKS);
        addColored(ModBlocks.COLORED_BRICK_STAIRS);
        addColored(ModBlocks.COLORED_BRICK_SLABS);
        addColored(ModBlocks.COLORED_BRICK_WALLS);
        addColored(ModBlocks.COLORED_COPPER_BLOCKS.coloring());
        addColored(ModBlocks.COLORED_CHISELED_COPPER.coloring());
        addColored(ModBlocks.COLORED_COPPER_GRATES.coloring());
        addColored(ModBlocks.COLORED_CUT_COPPER.coloring());
        addColored(ModBlocks.COLORED_CUT_COPPER_STAIRS.coloring());
        addColored(ModBlocks.COLORED_CUT_COPPER_SLABS.coloring());
        addColored(ModBlocks.COLORED_COPPER_DOORS.coloring());
        addColored(ModBlocks.COLORED_COPPER_TRAPDOORS.coloring());
        addColored(ModBlocks.COLORED_COPPER_BULBS.coloring());
        addColored(ModBlocks.COLORED_COPPER_BLOCKS.waxed());
        addColored(ModBlocks.COLORED_CHISELED_COPPER.waxed());
        addColored(ModBlocks.COLORED_COPPER_GRATES.waxed());
        addColored(ModBlocks.COLORED_CUT_COPPER.waxed());
        addColored(ModBlocks.COLORED_CUT_COPPER_STAIRS.waxed());
        addColored(ModBlocks.COLORED_CUT_COPPER_SLABS.waxed());
        addColored(ModBlocks.COLORED_COPPER_DOORS.waxed());
        addColored(ModBlocks.COLORED_COPPER_TRAPDOORS.waxed());
        addColored(ModBlocks.COLORED_COPPER_BULBS.waxed());
        addColored(ModBlocks.COLORED_LIGHTNING_RODS.coloring());
        addColored(ModBlocks.COLORED_CAULDRONS);
        addColored(ModBlocks.COLORED_WATER_CAULDRONS);
        addColored(ModBlocks.COLORED_LAVA_CAULDRONS);
        addColored(ModBlocks.COLORED_POWDER_SNOW_CAULDRONS);
        addColored(ModBlocks.GLAZED_CONCRETES);
        addColored(ModBlocks.QUILTED_CONCRETES);
        addColored(ModBlocks.COLORED_SLIME_BLOCKS);
        addColored(ModBlocks.COLORED_SAPLINGS);
        addColored(ModBlocks.COLORED_LEAVES);
        addColored(ModBlocks.COLORED_LOGS);
        addColored(ModBlocks.COLORED_STRIPPED_LOGS);
        addColored(ModBlocks.COLORED_WOODS);
        addColored(ModBlocks.COLORED_STRIPPED_WOODS);
        addColored(ModBlocks.COLORED_PLANKS);
        addColored(ModBlocks.COLORED_STAIRS);
        addColored(ModBlocks.COLORED_SLABS);
        addColored(ModBlocks.COLORED_FENCES);
        addColored(ModBlocks.COLORED_FENCE_GATES);
        addColored(ModBlocks.COLORED_DOORS);
        addColored(ModBlocks.COLORED_TRAPDOORS);
        addColored(ModBlocks.COLORED_PRESSURE_PLATES);
        addColored(ModBlocks.COLORED_BUTTONS);
        addColored(ModBlocks.COLORED_SIGNS);
        addColored(ModBlocks.COLORED_WALL_SIGNS);
        addColored(ModBlocks.COLORED_HANGING_SIGNS);
        addColored(ModBlocks.COLORED_WALL_HANGING_SIGNS);
    }
    private boolean mineableWithPickaxe(DeferredBlock<Block> block) {
        return (ModUtil.name(block).contains("concrete") && !(block.get() instanceof ConcretePowderBlock)) ||
                ModUtil.name(block).contains("copper") ||
                ModUtil.name(block).contains("brick") ||
                ModUtil.name(block).contains("terracotta") ||
                block.get() instanceof LightningRodBlock ||
                block.get() instanceof GlazedTerracottaBlock ||
                ModBlocks.SIMPLE_COLORED_BLOCKS.asList().contains(block);
    }

    private void addColored(ColorCollection<DeferredBlock<Block>> collection) {
        ColorCollection.zipApply(Tags.BlockItems.DYED_COLORS.map(this::tag), collection, IntrinsicHolderTagAppender::add);
    }

    @SuppressWarnings("unchecked")
    protected static List<ColorCollection<DeferredBlock<Block>>> dyeableBlocks() {
        List<ColorCollection<DeferredBlock<Block>>> collections = new ArrayList<>();

        for(Field field : ModBlocks.class.getDeclaredFields()) {
            if(Modifier.isPublic(field.getModifiers()) && Modifier.isStatic(field.getModifiers()) && Modifier.isFinal(field.getModifiers())) {
                try {
                    if(ColorCollection.class.isAssignableFrom(field.getType())) {
                        ColorCollection<?> colorCollection = (ColorCollection<?>) field.get(null);
                        if(colorCollection.black() instanceof DeferredBlock<?>) {
                            collections.add((ColorCollection<DeferredBlock<Block>>) colorCollection);
                        }
                    } else if(ColoringColorCollection.class.isAssignableFrom(field.getType())) {
                        ColoringColorCollection<?> colorCollection = (ColoringColorCollection<?>) field.get(null);
                        if(colorCollection.coloring().black() instanceof DeferredBlock<?>) {
                            collections.add((ColorCollection<DeferredBlock<Block>>) colorCollection.coloring());
                            collections.add((ColorCollection<DeferredBlock<Block>>) colorCollection.waxed());
                        }
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        collections.addAll(ModBlocks.COLORED_POTTED_PLANTS.values());
//        collections.sort(Comparator.comparing(c -> c.black().key().identifier().getPath().replace("black_","")));
        return collections;
    }
}
