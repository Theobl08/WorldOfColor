package net.theobl.worldofcolor.item;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.util.ARGB;
import net.minecraft.util.CommonColors;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import net.minecraft.world.level.block.entity.BannerPatterns;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.theobl.worldofcolor.WorldOfColor;
import net.theobl.worldofcolor.block.ModBlocks;
import net.theobl.worldofcolor.block.entity.ModBannerPatterns;
import net.theobl.worldofcolor.util.ModUtil;
import org.apache.commons.lang3.ArrayUtils;

import java.util.Arrays;
import java.util.List;

public class ModCreativeModeTabs {
    // Create a Deferred Register to hold CreativeModeTabs which will all be registered under the "worldofcolor" namespace
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, WorldOfColor.MODID);

    // Creates a creative tab with the id "worldofcolor:main_tab" for the example item, that is placed after the combat tab
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN_TAB = CREATIVE_MODE_TABS.register("main_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.worldofcolor.main_tab"))
                    .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
                    .icon(() -> ModBlocks.QUILTED_CONCRETES.pick(DyeColor.WHITE).toStack())
                    .displayItems((parameters, output) -> {
                        for (DyeColor color : ModUtil.COLORS) {
                            output.accept(ModBlocks.COLORED_LEAVES.pick(color));
                            output.accept(ModBlocks.COLORED_LOGS.pick(color));
                            output.accept(ModBlocks.COLORED_WOODS.pick(color));
                            output.accept(ModBlocks.COLORED_STRIPPED_LOGS.pick(color));
                            output.accept(ModBlocks.COLORED_STRIPPED_WOODS.pick(color));
                            output.accept(ModBlocks.COLORED_PLANKS.pick(color));
                            output.accept(ModBlocks.COLORED_STAIRS.pick(color));
                            output.accept(ModBlocks.COLORED_SLABS.pick(color));
                            output.accept(ModBlocks.COLORED_FENCES.pick(color));
                            output.accept(ModBlocks.COLORED_FENCE_GATES.pick(color));
                            output.accept(ModBlocks.COLORED_DOORS.pick(color));
                            output.accept(ModBlocks.COLORED_TRAPDOORS.pick(color));
                            output.accept(ModBlocks.COLORED_PRESSURE_PLATES.pick(color));
                            output.accept(ModBlocks.COLORED_BUTTONS.pick(color));
                            output.accept(ModBlocks.COLORED_SIGNS.pick(color));
                            output.accept(ModBlocks.COLORED_HANGING_SIGNS.pick(color));
                            output.accept(ModItems.COLORED_BOATS.pick(color));
                            output.accept(ModItems.COLORED_CHEST_BOATS.pick(color));
                        }
                        for (DyeColor color : ModUtil.COLORS) {
                            output.accept(ModBlocks.COLORED_COPPER_BLOCKS.coloring().pick(color));
                            output.accept(ModBlocks.COLORED_CHISELED_COPPER.coloring().pick(color));
                            output.accept(ModBlocks.COLORED_COPPER_GRATES.coloring().pick(color));
                            output.accept(ModBlocks.COLORED_CUT_COPPER.coloring().pick(color));
                            output.accept(ModBlocks.COLORED_CUT_COPPER_STAIRS.coloring().pick(color));
                            output.accept(ModBlocks.COLORED_CUT_COPPER_SLABS.coloring().pick(color));
                            output.accept(ModBlocks.COLORED_COPPER_DOORS.coloring().pick(color));
                            output.accept(ModBlocks.COLORED_COPPER_TRAPDOORS.coloring().pick(color));
                            output.accept(ModBlocks.COLORED_COPPER_BULBS.coloring().pick(color));
                        }
                        for (DyeColor color : ModUtil.COLORS) {
                            output.accept(ModBlocks.COLORED_COPPER_BLOCKS.waxed().pick(color));
                            output.accept(ModBlocks.COLORED_CHISELED_COPPER.waxed().pick(color));
                            output.accept(ModBlocks.COLORED_COPPER_GRATES.waxed().pick(color));
                            output.accept(ModBlocks.COLORED_CUT_COPPER.waxed().pick(color));
                            output.accept(ModBlocks.COLORED_CUT_COPPER_STAIRS.waxed().pick(color));
                            output.accept(ModBlocks.COLORED_CUT_COPPER_SLABS.waxed().pick(color));
                            output.accept(ModBlocks.COLORED_COPPER_DOORS.waxed().pick(color));
                            output.accept(ModBlocks.COLORED_COPPER_TRAPDOORS.waxed().pick(color));
                            output.accept(ModBlocks.COLORED_COPPER_BULBS.waxed().pick(color));
                        }
                        for (DyeColor color : ModUtil.COLORS) {
                            output.accept(ModBlocks.COLORED_BRICKS.pick(color));
                            output.accept(ModBlocks.COLORED_BRICK_STAIRS.pick(color));
                            output.accept(ModBlocks.COLORED_BRICK_SLABS.pick(color));
                            output.accept(ModBlocks.COLORED_BRICK_WALLS.pick(color));
                        }
                        for (DeferredHolder<Block, ? extends Block> block : ModBlocks.BLOCKS.getEntries()) {
                            if(block.get().asItem() != Blocks.AIR.asItem()
                                    && block.get().asItem() != Items.CAULDRON
                                    && !block.getId().getPath().contains("rgb")
                                    && !block.getId().getPath().contains("missingno")
                                    && !ModBlocks.CLASSIC_WOOLS.contains(block)
                                    && !ModBlocks.CLASSIC_WOOL_STAIRS.contains(block)
                                    && !ModBlocks.CLASSIC_WOOL_SLABS.contains(block)
                                    && !ModBlocks.CLASSIC_CARPETS.contains(block)
                            ) {
                                if(block.is(ModBlocks.LIGHT_GRAY_TULIP.getId())) {
                                    output.accept(Blocks.WHITE_TULIP);
                                } else if (block.is(ModBlocks.YELLOW_TULIP.getId())) {
                                    output.accept(Blocks.RED_TULIP);
                                    output.accept(Blocks.ORANGE_TULIP);
                                }
                                acceptWithoutThrowing(output, block.get());
                                if(block.is(ModBlocks.MAGENTA_TULIP.getId())) {
                                    output.accept(Blocks.PINK_TULIP);
                                }
                            }
                        }
                        generateDyedWaterBucket(output);
                        generateDyedWaterBottle(output);
                        ModItems.ITEMS.getEntries().stream()
                                .filter(i -> !i.getId().getPath().contains("rgb_") && !i.getId().getPath().contains("missingno"))
                                .filter(i -> !i.is(ModItems.DYED_WATER_BOTTLE.getId()))
                                .filter(i -> !i.is(ModItems.DYED_WATER_BUCKET.getId()))
                                .map(DeferredHolder::get).forEach(i -> acceptWithoutThrowing(output, i));
                    }).build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> RGB_TAB = CREATIVE_MODE_TABS.register("rgb_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.worldofcolor.rgb_tab"))
                    .withTabsBefore(MAIN_TAB.getId())
                    .icon(ModBlocks.RGB_WOOL::toStack)
                    .displayItems((parameters, output) -> {
                        ModBlocks.BLOCKS.getEntries().stream()
                                .filter(b -> b.getId().getPath().contains("rgb_"))
                                .map(net.minecraft.core.Holder::value)
                                .map(ItemLike::asItem)
                                .filter(i -> i != Items.AIR)
                                .filter(i -> i.isEnabled(parameters.enabledFeatures()))
                                .forEach(item -> {
                                    acceptWithoutThrowing(output, item);
                                    if(item == ModBlocks.RGB_CANDLE.asItem())
                                        generateRGBBanner(output, parameters.holders().lookupOrThrow(Registries.BANNER_PATTERN));
                                });
                        ModItems.ITEMS.getEntries().stream()
                                .filter(i -> i.getId().getPath().contains("rgb_"))
                                .map(net.minecraft.core.Holder::value)
                                .map(ItemLike::asItem)
                                .filter(i -> i != Items.AIR)
                                .filter(i -> i.isEnabled(parameters.enabledFeatures()))
                                .forEach(i -> acceptWithoutThrowing(output, i));
                        ModBlocks.BLOCKS.getEntries().stream()
                                .filter(i -> i.getId().getPath().contains("missingno"))
                                .map(net.minecraft.core.Holder::value)
                                .map(ItemLike::asItem)
                                .filter(i -> i != Items.AIR)
                                .filter(i -> i.isEnabled(parameters.enabledFeatures()))
                                .forEach(item -> {
                                    acceptWithoutThrowing(output, item);
                                    if(item == ModBlocks.MISSINGNO_CANDLE.asItem())
                                        generateMissingnoBanner(output, parameters.holders().lookupOrThrow(Registries.BANNER_PATTERN));
                                });
                        ModItems.ITEMS.getEntries().stream()
                                .filter(i -> i.getId().getPath().contains("missingno"))
                                .map(net.minecraft.core.Holder::value)
                                .map(ItemLike::asItem)
                                .filter(i -> i != Items.AIR)
                                .filter(i -> i.isEnabled(parameters.enabledFeatures()))
                                .forEach(i -> acceptWithoutThrowing(output, i));
                    })
                    .build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CLASSIC_COLORED_BLOCKS = CREATIVE_MODE_TABS.register(
            "classic_colored_blocks",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.worldofcolor.classic_colored_blocks"))
                    .withTabsBefore(RGB_TAB.getId())
                    .icon(() -> ModBlocks.CLASSIC_WOOLS.get(12).toStack())
                    .displayItems((parameters, output) -> {
                        ModBlocks.CLASSIC_WOOLS.forEach(output::accept);
                        ModBlocks.CLASSIC_WOOL_STAIRS.forEach(output::accept);
                        ModBlocks.CLASSIC_WOOL_SLABS.forEach(output::accept);
                        ModBlocks.CLASSIC_CARPETS.forEach(output::accept);
                    })
                    .build()
    );

    @SuppressWarnings("deprecation")
    private static void generateMissingnoBanner(CreativeModeTab.Output output, HolderGetter<BannerPattern> patternGetter) {
        DataComponentPatch.Builder builder = DataComponentPatch.builder();
        BannerPatternLayers patterns = new BannerPatternLayers.Builder()
                .addIfRegistered(patternGetter, BannerPatterns.SQUARE_BOTTOM_RIGHT, DyeColor.BLACK)
                .addIfRegistered(patternGetter, BannerPatterns.SQUARE_BOTTOM_LEFT, DyeColor.MAGENTA)
                .addIfRegistered(patternGetter, BannerPatterns.SQUARE_TOP_RIGHT, DyeColor.MAGENTA)
                .addIfRegistered(patternGetter, BannerPatterns.SQUARE_TOP_LEFT, DyeColor.BLACK)
                .addIfRegistered(patternGetter, ModBannerPatterns.BOTTOM_RIGHT, DyeColor.BLACK)
                .addIfRegistered(patternGetter, ModBannerPatterns.BOTTOM_LEFT, DyeColor.MAGENTA)
                .addIfRegistered(patternGetter, ModBannerPatterns.TOP_RIGHT, DyeColor.MAGENTA)
                .addIfRegistered(patternGetter, ModBannerPatterns.TOP_LEFT, DyeColor.BLACK)
                .build();
        builder.set(DataComponents.BANNER_PATTERNS, patterns)
                .set(DataComponents.TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT.withHidden(DataComponents.BANNER_PATTERNS, true))
                .set(DataComponents.ITEM_NAME, Component.translatable("block.worldofcolor.missingno_banner"));
        output.accept(new ItemStackTemplate(Items.BANNER.white(), builder.build()).create());
    }

    @SuppressWarnings("deprecation")
    private static void generateRGBBanner(CreativeModeTab.Output output, HolderGetter<BannerPattern> patternGetter) {
        DataComponentPatch.Builder builder = DataComponentPatch.builder();
        BannerPatternLayers patterns = new BannerPatternLayers.Builder()
                .addIfRegistered(patternGetter, ModBannerPatterns.RGB, DyeColor.WHITE)
                .build();
        builder.set(DataComponents.BANNER_PATTERNS, patterns)
                .set(DataComponents.ITEM_NAME, Component.translatable("block.worldofcolor.rgb_banner"));
        output.accept(new ItemStackTemplate(Items.BANNER.white(), builder.build()).create());
    }

    private static void generateDyedWaterBottle(CreativeModeTab.Output output) {
        ModUtil.COLORS.forEach(color -> {
            ItemStack stack = new ItemStack(ModItems.DYED_WATER_BOTTLE.get());
            stack.set(DataComponents.DYED_COLOR, new DyedItemColor(ARGB.transparent(CommonColors.TEXTURE_TINT_COLORS.pick(color))));
            stack.set(DataComponents.ITEM_NAME, Component.translatable("item.worldofcolor." + color.getName() + "_water_bottle"));
            output.accept(stack);
        });
    }

    private static void generateDyedWaterBucket(CreativeModeTab.Output output) {
        ModUtil.COLORS.forEach(color -> {
            ItemStack stack = new ItemStack(ModItems.DYED_WATER_BUCKET.get());
            stack.set(DataComponents.DYED_COLOR, new DyedItemColor(ARGB.transparent(CommonColors.TEXTURE_TINT_COLORS.pick(color))));
            stack.set(DataComponents.ITEM_NAME, Component.translatable("item.worldofcolor." + color.getName() + "_water_bucket"));
            output.accept(stack);
        });
    }

    private static void acceptWithoutThrowing(CreativeModeTab.Output output, ItemLike item) {
        try {
            output.accept(item);
        } catch (Exception _) {}
    }

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
