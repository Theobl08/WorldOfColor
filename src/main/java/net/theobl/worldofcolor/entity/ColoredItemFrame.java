package net.theobl.worldofcolor.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.theobl.worldofcolor.item.ModItems;

public class ColoredItemFrame extends ItemFrame {
    protected final DyeColor color;
    public ColoredItemFrame(EntityType<? extends ItemFrame> entityType, Level level, DyeColor color) {
        super(entityType, level);
        this.color = color;
    }

    public ColoredItemFrame(Level level, BlockPos pos, Direction facingDirection, DyeColor color) {
        this(ModEntityType.COLORED_ITEM_FRAMES.pick(color).get(), level, pos, facingDirection, color);
    }

    public ColoredItemFrame(EntityType<? extends ItemFrame> type, Level level, BlockPos pos, Direction facingDirection, DyeColor color) {
        super(type, level, pos, facingDirection);
        this.color = color;
    }

    @Override
    protected ItemStack getFrameItemStack() {
        return new ItemStack(ModItems.COLORED_ITEM_FRAMES.pick(this.color).get());
    }

    public DyeColor getColor() {
        return color;
    }
}
