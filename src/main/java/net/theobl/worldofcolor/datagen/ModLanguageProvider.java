package net.theobl.worldofcolor.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.theobl.worldofcolor.WorldOfColor;
import net.theobl.worldofcolor.block.ModBlocks;
import net.theobl.worldofcolor.block.entity.ModBannerPatterns;
import net.theobl.worldofcolor.entity.ModEntityType;
import net.theobl.worldofcolor.item.ModCreativeModeTabs;
import net.theobl.worldofcolor.item.ModItems;
import net.theobl.worldofcolor.tags.ModTags;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

public class ModLanguageProvider extends LanguageProvider {
    List<String> translatedKeys = new ArrayList<>();

    public ModLanguageProvider(PackOutput output) {
        super(output, "en_us");
    }

    @Override
    protected void addTranslations() {
        addCreativeModeTab(ModCreativeModeTabs.MAIN_TAB, "World of Color");
        addCreativeModeTab(ModCreativeModeTabs.RGB_TAB, "RGB Blocks");
        addCreativeModeTab(ModCreativeModeTabs.CLASSIC_COLORED_BLOCKS, "Classic Colored Blocks");
        add("config.jade.plugin_worldofcolor.dyed_water_cauldron", "Dyed Water Cauldron Water Color");
        add("config.jade.plugin_worldofcolor.dyed_water_liquid", "Dyed Water Liquid Water Color");
        ColorCollection.zipApply(ColorCollection.VALUES, ModBlocks.COLORED_POTATO_PEELS_BLOCK, (color, block) -> addBlock(block, "Block of " + colorLang(color) + " Potato Peels"));
        addBlock(ModBlocks.RGB_CANDLE_CAKE, "Cake with RGB Candle");
        ModBlocks.BLOCKS.getEntries().forEach(this::lang);
        ModItems.ITEMS.getEntries().forEach(this::lang);
        ModEntityType.ENTITY_TYPES.getEntries().forEach(this::lang);

        ModTags.Blocks.COLORED_LOGS.forEach(this::lang);

        ModTags.Items.COLORED_LOGS.forEach(this::lang);

        DyeColor.VALUES.forEach(color -> add("item.worldofcolor." + color.getName() + "_water_bottle", colorLang(color) + " Water Bottle"));
        DyeColor.VALUES.forEach(color -> add("item.worldofcolor." + color.getName() + "_water_bucket", colorLang(color) + " Water Bucket"));
        addBannerPattern(ModBannerPatterns.BOTTOM_LEFT, "Per Base Dexter Canton");
        addBannerPattern(ModBannerPatterns.BOTTOM_RIGHT, "Per Base Sinister Canton");
        addBannerPattern(ModBannerPatterns.TOP_LEFT, "Per Chief Dexter Canton");
        addBannerPattern(ModBannerPatterns.TOP_RIGHT, "Per Chief Sinister Canton");
        add("block.worldofcolor.missingno_banner", "Missingno Banner");
    }

    /**
     * A method to capitalize a string and remove anything what's between it.
     * <a href="https://stackoverflow.com/questions/1892765/how-to-capitalize-the-first-character-of-each-word-in-a-string">Source</a>
     * @param string the string you want to capitalize.
     * @return a capitalized string.
     */
    private static @NotNull String capitalizeString(String string) {
        String[] words = string.split("_");

        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            if(!sb.isEmpty()) sb.append(' ');
            sb.append(word.substring(0, 1).toUpperCase()).append(word.substring(1).toLowerCase());
        }
        return sb.toString();
    }

    private static String colorLang(DyeColor color) {
        return capitalizeString(color.getName());
    }

    private <T> void lang(T key) {
        String descriptionId = switch (key) {
            case Block block -> block.getDescriptionId();
            case Item item -> item.getDescriptionId();
            case EntityType<?> entityType -> entityType.getDescriptionId();
            case TagKey<?> tagKey -> Tags.getTagTranslationKey(tagKey);
            case null, default -> "";
        };

        String value = capitalizeString(descriptionId.replace("block.worldofcolor.","")
                .replace("item.worldofcolor.","")
                .replace("entity.worldofcolor.","")
                .replace("tag.", "")
                .replace("chest_boat","boat_with_chest"))
                .replace("Rgb", "RGB")
                .replace(" With "," with ");

        add(descriptionId, value);
    }

    private <T> void lang(Supplier<T> key) {
        lang(key.get());
    }

    public void addCreativeModeTab(Supplier<? extends CreativeModeTab> key, String name) {
        add(key.get().getDisplayName().getString(), name);
    }

    private void addBannerPattern(ResourceKey<? extends BannerPattern> key, String name) {
        DyeColor.VALUES.forEach(color ->
                add("block.minecraft.banner." + key.identifier().toShortLanguageKey() + "." + color.getName(), colorLang(color) + " " + name)
        );
    }

    // Override the base method to only add non translated keys
    @Override
    public void add(String key, Component value) {
        if(!translatedKeys.contains(key)) {
            translatedKeys.add(key);
            super.add(key, value);
        }
    }
}
