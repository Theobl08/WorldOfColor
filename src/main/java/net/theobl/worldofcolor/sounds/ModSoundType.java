package net.theobl.worldofcolor.sounds;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.theobl.worldofcolor.WorldOfColor;

public class ModSoundType {
    public static final ResourceKey<BlockSoundSet> POTONE = key("potone");
    public static final ResourceKey<BlockSoundSet> LEGACY_GLASS = key("legacy_glass");

    public static void bootstrap(BootstrapContext<BlockSoundSet> context) {
        context.register(POTONE, new BlockSoundSet(ModSoundEvents.POTONE));
        context.register(LEGACY_GLASS, new BlockSoundSet(ModSoundEvents.LEGACY_GLASS));
    }

    private static ResourceKey<BlockSoundSet> key(String id) {
        return ResourceKey.create(Registries.BLOCK_SOUND_SET, WorldOfColor.asResource(id));
    }
}
