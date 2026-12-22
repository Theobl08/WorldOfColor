package net.theobl.worldofcolor.datagen;

import net.minecraft.client.renderer.texture.atlas.sources.SingleFile;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.AtlasIds;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.data.SpriteSourceProvider;
import net.theobl.worldofcolor.WorldOfColor;
import net.theobl.worldofcolor.client.renderer.ModSpriteId;

import java.util.concurrent.CompletableFuture;

public class ModSpriteSourceProvider extends SpriteSourceProvider {
    public ModSpriteSourceProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void gather() {
        //atlas(BLOCKS_ATLAS).addSource(new NamespacedDirectoryLister(WorldOfColor.MODID, "entity/decorated_pot/side", "entity/decorated_pot/side/"));
//        ModUtil.COLORS.forEach(color -> atlas(AtlasIds.BLOCKS).addSource(new SingleFile(WorldOfColor.asResource("entity/decorated_pot/decorated_pot_side_" + color.getName()))));
//        atlas(AtlasIds.BLOCKS).addSource(new SingleFile(WorldOfColor.asResource("entity/shulker/shulker_rgb")));
        atlas(AtlasIds.BANNER_PATTERNS).addSource(new SingleFile(WorldOfColor.asResource("entity/banner/rgb")));
        atlas(ModSpriteId.RGB_SHEET_ID).addSource(new SingleFile(WorldOfColor.asResource("entity/cushion/rgb_cushion")));
        atlas(ModSpriteId.RGB_SHEET_ID).addSource(new SingleFile(WorldOfColor.asResource("entity/equipment/happy_ghast_body/rgb_harness")));
        atlas(ModSpriteId.RGB_SHEET_ID).addSource(new SingleFile(WorldOfColor.asResource("entity/equipment/llama_body/rgb")));
    }
}
