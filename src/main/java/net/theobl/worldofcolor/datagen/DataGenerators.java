package net.theobl.worldofcolor.datagen;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.theobl.worldofcolor.WorldOfColor;
import net.theobl.worldofcolor.block.entity.ModBannerPatterns;
import net.theobl.worldofcolor.block.sounds.ModBlockSoundSets;
import net.theobl.worldofcolor.worldgen.ModBiomeModifiers;
import net.theobl.worldofcolor.worldgen.ModTreeFeatures;
import net.theobl.worldofcolor.worldgen.ModVegetationFeatures;
import net.theobl.worldofcolor.worldgen.ModVegetationPlacements;

@EventBusSubscriber(modid = WorldOfColor.MODID)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherDataRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.add(Registries.FEATURE, context -> {
            ModTreeFeatures.bootstrap(context);
            ModVegetationFeatures.bootstrap(context);
        })
                .add(Registries.PLACED_FEATURE, ModVegetationPlacements::bootstrap)
                .add(Registries.BANNER_PATTERN, ModBannerPatterns::bootstrap)
                .add(Registries.BLOCK_SOUND_SET, ModBlockSoundSets::bootstrap)
                .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ModBiomeModifiers::bootstrap)
                .lootTable(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK))
                .recipe(ModRecipeProvider::new);
    }
    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        event.addProvider(ModBlockTagsProvider::new);
        event.addProvider(ModItemTagsProvider::new);
        event.addProvider(ModBannerPatternTagsProvider::new);
        event.addProvider(ModEntityTypeTagsProvider::new);
        event.addProvider(ModFluidTagsProvider::new);
        event.addProvider(ModFeatureTagsProvider::new);
        event.addProvider(ModDataMapProvider::new);

        event.addProvider(ModModelProvider::new);
        event.addProvider(ModSpriteSourceProvider::new);
        event.addProvider(ModLanguageProvider::new);
        event.addProvider(ModSoundDefinitionsProvider::new);
        event.addProvider(ModEquipmentAssetProvider::new);
        event.addProvider(ResourceMetadataProvider::new);
    }
}
