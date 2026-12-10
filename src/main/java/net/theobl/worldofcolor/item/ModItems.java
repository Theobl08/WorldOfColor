package net.theobl.worldofcolor.item;

import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.*;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ColorCollection;
import net.minecraft.world.level.block.CopperGolemStatueBlock;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import net.minecraft.world.level.block.entity.PotDecorations;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.theobl.worldofcolor.WorldOfColor;
import net.theobl.worldofcolor.block.ModBlocks;
import net.theobl.worldofcolor.entity.ModEntityType;
import net.theobl.worldofcolor.fluids.ModFluids;
import net.theobl.worldofcolor.item.equipement.ModEquipmentAssets;
import net.theobl.worldofcolor.util.ColorCollectionUtil;

import java.util.*;

public class ModItems {
    // Create a Deferred Register to hold Items which will all be registered under the "worldofcolor" namespace
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(WorldOfColor.MODID);

    public static final ColorCollection<DeferredItem<Item>> COLORED_SIGNS = ColorCollectionUtil.register(
            createSimpleColored("sign"),
            (name, color) -> ITEMS.registerItem(name,
                    p -> new StandingAndWallBlockItem(ModBlocks.COLORED_SIGNS.pick(color).get(), ModBlocks.COLORED_WALL_SIGNS.pick(color).get(), Direction.DOWN, p),
                    p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_LARGE).stacksTo(16).useBlockDescriptionPrefix().signText())
    );
    public static final ColorCollection<DeferredItem<Item>> COLORED_HANGING_SIGNS = ColorCollectionUtil.register(
            createSimpleColored("hanging_sign"),
            (name, color) -> ITEMS.registerItem(name,
                    p -> new HangingSignItem(ModBlocks.COLORED_HANGING_SIGNS.pick(color).get(), ModBlocks.COLORED_WALL_HANGING_SIGNS.pick(color).get(), p),
                    p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_HANGING_SIGNS).stacksTo(16).useBlockDescriptionPrefix().signText())
    );
    public static final ColorCollection<DeferredItem<Item>> COLORED_BOATS = ColorCollectionUtil.register(
            createSimpleColored("boat"),
            (name, color) -> ITEMS.registerItem(name,
                    BoatItem::new,
                    p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_BOATS).stacksTo(1).spawns(ModEntityType.COLORED_BOATS.pick(color).get()).dispensed(DispenseBehaviorIds.BOAT))
    );
    public static final ColorCollection<DeferredItem<Item>> COLORED_CHEST_BOATS = ColorCollectionUtil.register(
            createSimpleColored("chest_boat"),
            (name, color) -> ITEMS.registerItem(name,
                    BoatItem::new,
                    p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_BOATS).stacksTo(1).spawns(ModEntityType.COLORED_CHEST_BOATS.pick(color).get()).dispensed(DispenseBehaviorIds.BOAT))
    );
    public static final ColorCollection<DeferredItem<Item>> COLORED_COPPER_GOLEM_STATUES = ColorCollectionUtil.register(
            createSimpleColored("copper_golem_statue"),
            (name, color) -> ITEMS.registerItem(name,
                    p -> new BlockItem(ModBlocks.COLORED_COPPER_GOLEM_STATUES.coloring().pick(color).get(), p),
                    p -> p.component(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(CopperGolemStatueBlock.POSE, CopperGolemStatueBlock.Pose.STANDING)).useBlockDescriptionPrefix())
    );
    public static final ColorCollection<DeferredItem<Item>> COLORED_WAXED_COPPER_GOLEM_STATUES = ColorCollectionUtil.register(
            createSimpleColored("copper_golem_statue").map(((name) -> "waxed_" + name)),
            (name, color) -> ITEMS.registerItem(name,
                    p -> new BlockItem(ModBlocks.COLORED_COPPER_GOLEM_STATUES.waxed().pick(color).get(), p),
                    p -> p.component(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(CopperGolemStatueBlock.POSE, CopperGolemStatueBlock.Pose.STANDING)).useBlockDescriptionPrefix())
    );
    public static final ColorCollection<DeferredItem<Item>> COLORED_CAULDRONS = ColorCollectionUtil.register(
            createSimpleColored("cauldron"),
            (name, color) -> ITEMS.registerItem(name,
                    p -> new BlockItem(ModBlocks.COLORED_CAULDRONS.pick(color).get(), p) {
                        public void registerBlocks(Map<Block, Item> map, Item self) {
                            super.registerBlocks(map, self);
                            map.put(ModBlocks.COLORED_WATER_CAULDRONS.pick(color).get(), self);
                            map.put(ModBlocks.COLORED_LAVA_CAULDRONS.pick(color).get(), self);
                            map.put(ModBlocks.COLORED_POWDER_SNOW_CAULDRONS.pick(color).get(), self);
                            map.put(ModBlocks.COLORED_DYED_WATER_CAULDRONS.pick(color).get(), self);
                        }
                    }, Item.Properties::useBlockDescriptionPrefix)
    );
    public static final ColorCollection<DeferredItem<Item>> COLORED_DECORATED_POTS = ColorCollectionUtil.register(
            createSimpleColored("decorated_pot"),
            (name, color) -> ITEMS.registerItem(name,
                    p -> new BlockItem(ModBlocks.COLORED_DECORATED_POTS.pick(color).get(), p),
                    p -> p.component(DataComponents.POT_DECORATIONS, PotDecorations.EMPTY).component(DataComponents.CONTAINER, ItemContainerContents.EMPTY).useBlockDescriptionPrefix())
    );
    public static final ColorCollection<DeferredItem<Item>> COLORED_ITEM_FRAMES = ColorCollectionUtil.register(
            createSimpleColored("item_frame"),
            (name, color) -> ITEMS.registerItem(name,p -> new ItemFrameItem(ModEntityType.COLORED_ITEM_FRAMES.pick(color).get(), p))
    );
    public static final ColorCollection<DeferredItem<Item>> COLORED_GLOW_ITEM_FRAMES = ColorCollectionUtil.register(
            createSimpleColored("glow_item_frame"),
            (name, color) -> ITEMS.registerItem(name, p -> new ItemFrameItem(ModEntityType.COLORED_GLOW_ITEM_FRAMES.pick(color).get(), p))
    );
    public static final DeferredItem<Item> DYED_WATER_BUCKET = ITEMS.registerItem(
            "dyed_water_bucket",
            p -> new DyedWaterBucketItem(ModFluids.DYED_WATER.get(), p),
            p -> p.stacksTo(1)
                    .craftRemainder(Items.BUCKET)
    );
    public static final DeferredItem<Item> DYED_WATER_BOTTLE = ITEMS.registerSimpleItem(
            "dyed_water_bottle",
            p -> p.stacksTo(1)
                    .component(DataComponents.CONSUMABLE, Consumables.DEFAULT_DRINK)
                    .usingConvertsTo(Items.GLASS_BOTTLE)
    );
    public static final DeferredItem<Item> RGB_WATER_BUCKET = ITEMS.registerItem(
            "rgb_water_bucket",
            p -> new BucketItem(ModFluids.RGB_WATER.get(), p),
            p -> p.stacksTo(1)
                    .craftRemainder(Items.BUCKET)
    );
    public static final ColorCollection<DeferredItem<Item>> COLORED_POTATO_PEELS = ColorCollectionUtil.register(
            createSimpleColored("potato_peels"),
            (name, color) -> ITEMS.registerSimpleItem(name, p -> p.food(Foods.POTATO).compostable(ContextIntProviders.COMPOSTABLE_MEDIUM))
    );
    public static final DeferredItem<BlockItem> RGB_SHULKER_BOX = ITEMS.registerItem(
            "rgb_shulker_box",
            p -> new BlockItem(ModBlocks.RGB_SHULKER_BOX.get(), p),
            p -> p.stacksTo(1).component(DataComponents.CONTAINER, ItemContainerContents.EMPTY).useBlockDescriptionPrefix().dispensed(DispenseBehaviorIds.SHULKER_BOX)
    );
    public static final DeferredItem<Item> RGB_CUSHION = ITEMS.registerItem(
            "rgb_cushion",
            p -> new ModCushionItem(ModEntityType.RGB_CUSHION.get(), p),
            p -> p.stacksTo(16).cookingFuel(ContextIntProviders.COOKING_TIME_WOOL_SLABS)
    );
    public static final DeferredItem<Item> RGB_DYE = ITEMS.registerItem("rgb_dye", RgbDyeItem::new);
    public static final DeferredItem<Item> RGB_BUNDLE = ITEMS.registerItem(
            "rgb_bundle",
            BundleItem::new,
            p -> p.stacksTo(1).component(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY)
    );
    public static final DeferredItem<Item> RGB_BANNER = ITEMS.registerItem(
            "rgb_banner",
            p -> new BannerItem(ModBlocks.RGB_BANNER.get(), ModBlocks.RGB_WALL_BANNER.get(), p),
            p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS).stacksTo(16).component(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY).useBlockDescriptionPrefix()
    );
    public static final DeferredItem<Item> RGB_HARNESS = ITEMS.registerSimpleItem(
            "rgb_harness",
            p -> p.stacksTo(1)
                    .delayedComponent(DataComponents.EQUIPPABLE,
                            context ->  Equippable.builder(EquipmentSlot.BODY)
                                    .setEquipSound(SoundEvents.HARNESS_EQUIP)
                                    .setAsset(ModEquipmentAssets.RGB_HARNESS)
                                    .setAllowedEntities(context.getOrThrow(EntityTypeTags.CAN_EQUIP_HARNESS))
                                    .setEquipOnInteract(true)
                                    .setCanBeSheared(true)
                                    .setShearingSound(SoundEvents.HARNESS_UNEQUIP)
                                    .build())
                    .dispensed(DispenseBehaviorIds.EQUIPMENT)
    );
    public static final DeferredItem<BlockItem> MISSINGNO_SHULKER_BOX = ITEMS.registerItem(
            "missingno_shulker_box",
            p -> new BlockItem(ModBlocks.MISSINGNO_SHULKER_BOX.get(), p),
            p -> p.stacksTo(1).component(DataComponents.CONTAINER, ItemContainerContents.EMPTY).useBlockDescriptionPrefix().dispensed(DispenseBehaviorIds.SHULKER_BOX)
    );
    public static final DeferredItem<Item> MISSINGNO_CUSHION = ITEMS.registerItem(
            "missingno_cushion",
            p -> new ModCushionItem(ModEntityType.MISSINGNO_CUSHION.get(), p),
            p -> p.stacksTo(16).cookingFuel(ContextIntProviders.COOKING_TIME_WOOL_SLABS)
    );
    public static final DeferredItem<Item> MISSINGNO_BUNDLE = ITEMS.registerItem(
            "missingno_bundle",
            BundleItem::new,
            p -> p.stacksTo(1).component(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY)
    );
    public static final DeferredItem<Item> MISSINGNO_HARNESS = ITEMS.registerSimpleItem(
            "missingno_harness",
            p -> p.stacksTo(1)
                    .delayedComponent(DataComponents.EQUIPPABLE,
                            context -> Equippable.builder(EquipmentSlot.BODY)
                                    .setEquipSound(SoundEvents.HARNESS_EQUIP)
                                    .setAsset(ModEquipmentAssets.MISSINGNO_HARNESS)
                                    .setAllowedEntities(context.getOrThrow(EntityTypeTags.CAN_EQUIP_HARNESS))
                                    .setEquipOnInteract(true)
                                    .setCanBeSheared(true)
                                    .setShearingSound(SoundEvents.HARNESS_UNEQUIP)
                                    .build())
                    .dispensed(DispenseBehaviorIds.EQUIPMENT)
    );

    private static ColorCollection<String> createSimpleColored(String baseName) {
        return ColorCollection.prefixWithColor(ColorCollection.create(baseName));
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
