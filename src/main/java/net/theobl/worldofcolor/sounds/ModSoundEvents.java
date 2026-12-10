package net.theobl.worldofcolor.sounds;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.sounds.BlockSoundCollection;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.theobl.worldofcolor.WorldOfColor;

import java.util.Optional;

public class ModSoundEvents {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =  DeferredRegister.create(Registries.SOUND_EVENT, WorldOfColor.MODID);

    public static final DeferredHolder<SoundEvent, SoundEvent> POTONE_BREAK = registerSoundEvent("block.potone.break");
    public static final DeferredHolder<SoundEvent, SoundEvent> POTONE_STEP = registerSoundEvent("block.potone.step");
    public static final DeferredHolder<SoundEvent, SoundEvent> POTONE_PLACE = registerSoundEvent("block.potone.place");
    public static final DeferredHolder<SoundEvent, SoundEvent> POTONE_HIT = registerSoundEvent("block.potone.hit");
    public static final DeferredHolder<SoundEvent, SoundEvent> POTONE_FALL = registerSoundEvent("block.potone.fall");

    public static final BlockSoundCollection<Optional<Holder<SoundEvent>>> POTONE = new BlockSoundCollection<>(
            Optional.of(POTONE_BREAK),
            Optional.of(POTONE_STEP),
            Optional.of(POTONE_PLACE),
            Optional.of(POTONE_HIT),
            Optional.of(POTONE_FALL)
    );

    public static final BlockSoundCollection<Optional<Holder<SoundEvent>>> LEGACY_GLASS = new BlockSoundCollection<>(
            SoundEvents.GLASS.breakSound(),
            SoundEvents.GLASS.stepSound(),
            SoundEvents.GLASS.stepSound(),
            SoundEvents.GLASS.hitSound(),
            SoundEvents.GLASS.fallSound()
    );

    private static DeferredHolder<SoundEvent, SoundEvent> registerSoundEvent(String id) {
        return SOUND_EVENTS.register(id, () -> SoundEvent.createVariableRangeEvent(WorldOfColor.asResource(id)));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }
}
