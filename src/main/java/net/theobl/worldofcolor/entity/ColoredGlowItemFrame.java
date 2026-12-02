package net.theobl.worldofcolor.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.theobl.worldofcolor.item.ModItems;

public class ColoredGlowItemFrame extends ColoredItemFrame {
    public ColoredGlowItemFrame(EntityType<? extends ItemFrame> type, Level level, DyeColor color) {
        super(type, level, color);
    }

    public ColoredGlowItemFrame(Level level, BlockPos pos, Direction direction, DyeColor color) {
        super(ModEntityType.COLORED_GLOW_ITEM_FRAMES.pick(color).get(), level, pos, direction, color);
    }

    @Override
    public SoundEvent getRemoveItemSound() {
        return SoundEvents.GLOW_ITEM_FRAME_REMOVE_ITEM;
    }

    @Override
    public SoundEvent getBreakSound() {
        return SoundEvents.GLOW_ITEM_FRAME_BREAK;
    }

    @Override
    public SoundEvent getPlaceSound() {
        return SoundEvents.GLOW_ITEM_FRAME_PLACE;
    }

    @Override
    public SoundEvent getAddItemSound() {
        return SoundEvents.GLOW_ITEM_FRAME_ADD_ITEM;
    }

    @Override
    public SoundEvent getRotateItemSound() {
        return SoundEvents.GLOW_ITEM_FRAME_ROTATE_ITEM;
    }

    @Override
    protected ItemStack getFrameItemStack() {
        return new ItemStack(ModItems.COLORED_GLOW_ITEM_FRAMES.pick(color).get());
    }
}
