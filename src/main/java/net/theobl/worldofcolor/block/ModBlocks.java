package net.theobl.worldofcolor.block;

import net.minecraft.core.cauldron.CauldronInteractions;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.CommonColors;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.WeatheringCopper.WeatherState;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.theobl.worldofcolor.WorldOfColor;
import net.theobl.worldofcolor.block.grower.ModTreeGrower;
import net.theobl.worldofcolor.fluids.ModFluids;
import net.theobl.worldofcolor.item.ModItems;
import net.theobl.worldofcolor.sounds.ModSoundType;
import net.theobl.worldofcolor.util.ColorCollectionUtil;
import org.apache.commons.lang3.function.TriFunction;

import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

import static net.theobl.worldofcolor.util.ModUtil.*;

public class ModBlocks {
    // Create a Deferred Register to hold Blocks which will all be registered under the "worldofcolor" namespace
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(WorldOfColor.MODID);

    public static final List<DeferredBlock<Block>> CLASSIC_WOOLS = registerClassic(
            "wool",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).mapColor(MapColor.WOOL)
    );
    public static final List<DeferredBlock<Block>> CLASSIC_WOOL_STAIRS = registerClassic(
            "wool_stairs",
            p -> new StairBlock(Blocks.WOOL.white().defaultBlockState(), p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).mapColor(MapColor.WOOL).isViewBlocking(Blocks.NEAR_PLANE_INTERSECTS_OUTLINE)
    );
    public static final List<DeferredBlock<Block>> CLASSIC_WOOL_SLABS = registerClassic(
            "wool_slab",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).mapColor(MapColor.WOOL).isViewBlocking(Blocks.NEAR_PLANE_INTERSECTS_OUTLINE)
    );
    public static final List<DeferredBlock<Block>> CLASSIC_CARPETS = registerClassic(
            "carpet",
            CarpetBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.white()).mapColor(MapColor.WOOL)
    );
    public static final ColorCollection<DeferredBlock<Block>> SIMPLE_COLORED_BLOCKS = registerColored(
            "block",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE.white())
    );
    public static final ColorCollection<DeferredBlock<Block>> QUILTED_CONCRETES = registerColored(
            "quilted_concrete",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE.white())
    );
    public static final ColorCollection<DeferredBlock<Block>> GLAZED_CONCRETES = registerColored(
            "glazed_concrete",
            GlazedTerracottaBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.GLAZED_TERRACOTTA.white())
    );
    public static final ColoringColorCollection<DeferredBlock<Block>> COLORED_LIGHTNING_RODS = ColoringColorCollection.registerBlocks(
            createSimpleCopper("lightning_rod"),
            ModBlocks::registerBlock,
            (color, p) -> new LightningRodBlock(p),
            (color, p) -> new WeatheringLightningRodBlock(WeatherState.UNAFFECTED, p),
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.LIGHTNING_ROD.weathering().unaffected()).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
    );
    public static final DeferredBlock<Block> LIGHT_GRAY_TULIP = registerFlowerBlock(
            "light_gray_tulip",
            p -> new FlowerBlock(MobEffects.WEAKNESS, 7.0F, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_TULIP)
    );
    public static final DeferredBlock<Block> GRAY_TULIP = registerFlowerBlock(
            "gray_tulip",
            p -> new FlowerBlock(MobEffects.WEAKNESS, 7.0F, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_TULIP)
    );
    public static final DeferredBlock<Block> BLACK_TULIP = registerFlowerBlock(
            "black_tulip",
            p -> new FlowerBlock(MobEffects.WEAKNESS, 7.0F, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_TULIP)
    );
    public static final DeferredBlock<Block> BROWN_TULIP = registerFlowerBlock(
            "brown_tulip",
            p -> new FlowerBlock(MobEffects.WEAKNESS, 7.0F, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_TULIP)
    );
    public static final DeferredBlock<Block> YELLOW_TULIP = registerFlowerBlock(
            "yellow_tulip",
            p -> new FlowerBlock(MobEffects.WEAKNESS, 7.0F, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_TULIP)
    );
    public static final DeferredBlock<Block> LIME_TULIP = registerFlowerBlock(
            "lime_tulip",
            p -> new FlowerBlock(MobEffects.WEAKNESS, 7.0F, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_TULIP)
    );
    public static final DeferredBlock<Block> GREEN_TULIP = registerFlowerBlock(
            "green_tulip",
            p -> new FlowerBlock(MobEffects.WEAKNESS, 7.0F, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_TULIP)
    );
    public static final DeferredBlock<Block> CYAN_TULIP = registerFlowerBlock(
            "cyan_tulip",
            p -> new FlowerBlock(MobEffects.WEAKNESS, 7.0F, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_TULIP)
    );
    public static final DeferredBlock<Block> LIGHT_BLUE_TULIP = registerFlowerBlock(
            "light_blue_tulip",
            p -> new FlowerBlock(MobEffects.WEAKNESS, 7.0F, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_TULIP)
    );
    public static final DeferredBlock<Block> BLUE_TULIP = registerFlowerBlock(
            "blue_tulip",
            p -> new FlowerBlock(MobEffects.WEAKNESS, 7.0F, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_TULIP)
    );
    public static final DeferredBlock<Block> PURPLE_TULIP = registerFlowerBlock(
            "purple_tulip",
            p -> new FlowerBlock(MobEffects.WEAKNESS, 7.0F, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_TULIP)
    );
    public static final DeferredBlock<Block> MAGENTA_TULIP = registerFlowerBlock(
            "magenta_tulip",
            p -> new FlowerBlock(MobEffects.WEAKNESS, 7.0F, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.RED_TULIP)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_SAPLINGS = ColorCollectionUtil.registerBlocks(
            createSimpleColored("sapling"),
            ModBlocks::registerFlowerBlock,
            (color, p) -> new SaplingBlock(ModTreeGrower.COLORED_TREES.pick(color), p),
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_LEAVES = registerColored(
            "leaves",
            (color, p) -> new UntintedParticleLeavesBlock(0.01F, ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, CommonColors.TEXTURE_TINT_COLORS.pick(color)), Optional.empty(), p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_LOGS = registerColored(
            "log",
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_WOODS = registerColored(
            "wood",
            RotatedPillarBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WOOD)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_STRIPPED_LOGS = ColorCollectionUtil.registerBlocks(
            createSimpleColored("log").map(name -> "stripped_" + name),
            ModBlocks::registerBlock,
            (color, p) -> new RotatedPillarBlock(p),
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_STRIPPED_WOODS = ColorCollectionUtil.registerBlocks(
            createSimpleColored("wood").map(name -> "stripped_" + name),
            ModBlocks::registerBlock,
            (color, p) -> new RotatedPillarBlock(p),
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_WOOD).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_PLANKS = registerColored(
            "planks",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_STAIRS = registerColoredStairs("stairs", COLORED_PLANKS);
    public static final ColorCollection<DeferredBlock<Block>> COLORED_SLABS = registerColored(
            "slab",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_FENCES = registerColored(
            "fence",
            FenceBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_FENCE_GATES = registerColored(
            "fence_gate",
            p -> new FenceGateBlock(p, SoundEvents.FENCE_GATE_OPEN, SoundEvents.FENCE_GATE_CLOSE),
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE_GATE)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_DOORS = registerColored(
            "door",
            p -> new DoorBlock(BlockSetType.DEFAULT_WOOD, p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_TRAPDOORS = registerColored(
            "trapdoor",
            p -> new TrapDoorBlock(BlockSetType.DEFAULT_WOOD, p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_PRESSURE_PLATES = registerColored(
            "pressure_plate",
            p -> new PressurePlateBlock(BlockSetType.DEFAULT_WOOD, p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PRESSURE_PLATE)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_BUTTONS = registerColored(
            "button",
            p -> new ButtonBlock(BlockSetType.DEFAULT_WOOD, 30, p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_BUTTON)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_SIGNS = registerColored(
            "sign",
            BLOCKS::registerBlock,
            (color, p) -> new StandingSignBlock(ModWoodType.COLORED_WOODS.pick(color), p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_WALL_SIGNS = registerColored(
            "wall_sign",
            BLOCKS::registerBlock,
            (color, p) -> new WallSignBlock(ModWoodType.COLORED_WOODS.pick(color), p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_HANGING_SIGNS = registerColored(
            "hanging_sign",
            BLOCKS::registerBlock,
            (color, p) -> new CeilingHangingSignBlock(ModWoodType.COLORED_WOODS.pick(color), p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_WALL_HANGING_SIGNS = registerColored(
            "wall_hanging_sign",
            BLOCKS::registerBlock,
            (color, p) -> new WallHangingSignBlock(ModWoodType.COLORED_WOODS.pick(color), p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_SHELVES = registerColored(
            "shelf",
            ShelfBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SHELF)
    );
    public static final ColoringColorCollection<DeferredBlock<Block>> COLORED_COPPER_BLOCKS = ColoringColorCollection.registerBlocks(
            createSimpleCopper("copper_block"),
            ModBlocks::registerBlock,
            (color, p) -> new Block(p),
            (color, p) -> new WeatheringCopperFullBlock(WeatherState.UNAFFECTED, p),
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK.weathering().unaffected()).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
    );
    public static final ColoringColorCollection<DeferredBlock<Block>> COLORED_CHISELED_COPPER = ColoringColorCollection.registerBlocks(
            createSimpleCopper("chiseled_copper"),
            ModBlocks::registerBlock,
            (color, p) -> new Block(p),
            (color, p) -> new WeatheringCopperFullBlock(WeatherState.UNAFFECTED, p),
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK.weathering().unaffected()).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
    );
    public static final ColoringColorCollection<DeferredBlock<Block>> COLORED_COPPER_GRATES = ColoringColorCollection.registerBlocks(
            createSimpleCopper("copper_grate"),
            ModBlocks::registerBlock,
            (color, p) -> new WaterloggedTransparentBlock(p),
            (color, p) -> new WeatheringCopperGrateBlock(WeatherState.UNAFFECTED, p),
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_GRATE.weathering().unaffected()).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
    );
    public static final ColoringColorCollection<DeferredBlock<Block>> COLORED_CUT_COPPER = ColoringColorCollection.registerBlocks(
            createSimpleCopper("cut_copper"),
            ModBlocks::registerBlock,
            (color, p) -> new Block(p),
            (color, p) -> new WeatheringCopperFullBlock(WeatherState.UNAFFECTED, p),
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK.weathering().unaffected()).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
    );
    public static final ColoringColorCollection<DeferredBlock<Block>> COLORED_CUT_COPPER_STAIRS = ColoringColorCollection.registerBlocks(
            createSimpleCopper("cut_copper_stairs"),
            ModBlocks::registerBlock,
            (color, p) -> new StairBlock(COLORED_CUT_COPPER.waxed().pick(color).get().defaultBlockState(), p),
            (color, p) -> new WeatheringCopperStairBlock(WeatherState.UNAFFECTED, COLORED_CUT_COPPER.coloring().pick(color).get().defaultBlockState(), p),
            color -> BlockBehaviour.Properties.ofFullCopy(COLORED_CUT_COPPER.coloring().pick(color).get()).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
    );
    public static final ColoringColorCollection<DeferredBlock<Block>> COLORED_CUT_COPPER_SLABS = ColoringColorCollection.registerBlocks(
            createSimpleCopper("cut_copper_slab"),
            ModBlocks::registerBlock,
            (color, p) -> new SlabBlock(p),
            (color, p) -> new WeatheringCopperSlabBlock(WeatherState.UNAFFECTED, p),
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK.weathering().unaffected()).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
    );
    public static final ColoringColorCollection<DeferredBlock<Block>> COLORED_COPPER_DOORS = ColoringColorCollection.registerBlocks(
            createSimpleCopper("copper_door"),
            ModBlocks::registerBlock,
            (color, p) -> new DoorBlock(BlockSetType.COPPER, p),
            (color, p) -> new WeatheringCopperDoorBlock(BlockSetType.COPPER, WeatherState.UNAFFECTED, p),
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_DOOR.weathering().unaffected()).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
    );
    public static final ColoringColorCollection<DeferredBlock<Block>> COLORED_COPPER_TRAPDOORS = ColoringColorCollection.registerBlocks(
            createSimpleCopper("copper_trapdoor"),
            ModBlocks::registerBlock,
            (color, p) -> new TrapDoorBlock(BlockSetType.COPPER, p),
            (color, p) -> new WeatheringCopperTrapDoorBlock(BlockSetType.COPPER, WeatherState.UNAFFECTED, p),
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_TRAPDOOR.weathering().unaffected()).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
    );
    public static final ColoringColorCollection<DeferredBlock<Block>> COLORED_COPPER_BULBS = ColoringColorCollection.registerBlocks(
            createSimpleCopper("copper_bulb"),
            ModBlocks::registerBlock,
            (color, p) -> new CopperBulbBlock(p),
            (color, p) -> new WeatheringCopperBulbBlock(WeatherState.UNAFFECTED, p),
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BULB.weathering().unaffected()).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
    );
    public static final ColoringColorCollection<DeferredBlock<Block>> COLORED_COPPER_BARS = ColoringColorCollection.registerBlocks(
            createSimpleCopper("copper_bars"),
            ModBlocks::registerBlock,
            (color, p) -> new IronBarsBlock(p),
            (color, p) -> new WeatheringCopperBarsBlock(WeatherState.UNAFFECTED, p),
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BARS.weathering().unaffected()).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
    );
    public static final ColoringColorCollection<DeferredBlock<Block>> COLORED_COPPER_CHAINS = ColoringColorCollection.registerBlocks(
            createSimpleCopper("copper_chain"),
            ModBlocks::registerBlock,
            (color, p) -> new ChainBlock(p),
            (color, p) -> new WeatheringCopperChainBlock(WeatherState.UNAFFECTED, p),
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_CHAIN.weathering().unaffected()).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
    );
    public static final ColoringColorCollection<DeferredBlock<Block>> COLORED_COPPER_LANTERNS = ColoringColorCollection.registerBlocks(
            createSimpleCopper("copper_lantern"),
            ModBlocks::registerBlock,
            (color, p) -> new LanternBlock(p),
            (color, p) -> new WeatheringLanternBlock(WeatherState.UNAFFECTED, p),
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_LANTERN.weathering().unaffected()).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
    );
    public static final ColoringColorCollection<DeferredBlock<Block>> COLORED_COPPER_CHESTS = ColoringColorCollection.registerBlocks(
            createSimpleCopper("copper_chest"),
            ModBlocks::registerBlock,
            (color, p) -> new CopperChestBlock(WeatherState.OXIDIZED, SoundEvents.COPPER_CHEST_OPEN, SoundEvents.COPPER_CHEST_CLOSE, p),
            (color, p) -> new WeatheringCopperChestBlock(WeatherState.OXIDIZED, SoundEvents.COPPER_CHEST_OPEN, SoundEvents.COPPER_CHEST_CLOSE, p),
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_CHEST.weathering().unaffected()).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
    );
    public static final ColoringColorCollection<DeferredBlock<Block>> COLORED_COPPER_GOLEM_STATUES = ColoringColorCollection.registerBlocks(
            createSimpleCopper("copper_golem_statue"),
            BLOCKS::registerBlock,
            (color, p) -> new ColoredCopperGolemStatueBlock(WeatherState.OXIDIZED, color, p),
            (color, p) -> new ColoredWeatheringCopperGolemStatueBlock(WeatherState.OXIDIZED, color, p),
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_GOLEM_STATUE.weathering().unaffected()).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_CAULDRONS = registerColored(
            "cauldron",
            BLOCKS::registerBlock,
            ColoredCauldronBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_WATER_CAULDRONS = registerColored(
            "water_cauldron",
            BLOCKS::registerBlock,
            (color, p) -> new ColoredLayeredCauldronBlock(Biome.Precipitation.RAIN, CauldronInteractions.WATER, color, p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.WATER_CAULDRON)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_LAVA_CAULDRONS = registerColored(
            "lava_cauldron",
            BLOCKS::registerBlock,
            ColoredLavaCauldronBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.LAVA_CAULDRON)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_POWDER_SNOW_CAULDRONS = registerColored(
            "powder_snow_cauldron",
            BLOCKS::registerBlock,
            (color, p) -> new ColoredLayeredCauldronBlock(Biome.Precipitation.SNOW, CauldronInteractions.POWDER_SNOW, color, p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.POWDER_SNOW_CAULDRON)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_BRICKS = registerColored(
            "bricks",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_BRICK_STAIRS = registerColoredStairs("brick_stairs", COLORED_BRICKS);
    public static final ColorCollection<DeferredBlock<Block>> COLORED_BRICK_SLABS = registerColored(
            "brick_slab",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.BRICK_SLAB)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_BRICK_WALLS = registerColored(
            "brick_wall",
            WallBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BRICK_WALL)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_SLIME_BLOCKS = registerColored(
            "slime_block",
            ColoredSlimeBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.SLIME_BLOCK)
    );
    public static final DeferredBlock<Block> POTTED_LIGHT_GRAY_TULIP = registerPottedFlowerBlock(LIGHT_GRAY_TULIP);
    public static final DeferredBlock<Block> POTTED_GRAY_TULIP = registerPottedFlowerBlock(GRAY_TULIP);
    public static final DeferredBlock<Block> POTTED_BLACK_TULIP = registerPottedFlowerBlock(BLACK_TULIP);
    public static final DeferredBlock<Block> POTTED_BROWN_TULIP = registerPottedFlowerBlock(BROWN_TULIP);
    public static final DeferredBlock<Block> POTTED_YELLOW_TULIP = registerPottedFlowerBlock(YELLOW_TULIP);
    public static final DeferredBlock<Block> POTTED_LIME_TULIP = registerPottedFlowerBlock(LIME_TULIP);
    public static final DeferredBlock<Block> POTTED_GREEN_TULIP = registerPottedFlowerBlock(GREEN_TULIP);
    public static final DeferredBlock<Block> POTTED_CYAN_TULIP = registerPottedFlowerBlock(CYAN_TULIP);
    public static final DeferredBlock<Block> POTTED_LIGHT_BLUE_TULIP = registerPottedFlowerBlock(LIGHT_BLUE_TULIP);
    public static final DeferredBlock<Block> POTTED_BLUE_TULIP = registerPottedFlowerBlock(BLUE_TULIP);
    public static final DeferredBlock<Block> POTTED_PURPLE_TULIP = registerPottedFlowerBlock(PURPLE_TULIP);
    public static final DeferredBlock<Block> POTTED_MAGENTA_TULIP = registerPottedFlowerBlock(MAGENTA_TULIP);
    public static final ColorCollection<DeferredBlock<Block>> POTTED_COLORED_SAPLINGS = COLORED_SAPLINGS.map(ModBlocks::registerPottedFlowerBlock);
    public static final ColorCollection<DeferredBlock<FlowerPotBlock>> COLORED_FLOWER_POTS = registerColored(
            "flower_pot",
            p -> new FlowerPotBlock(p),
            BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWER_POT)
    );
    public static final Map<ResourceKey<Block>, ColorCollection<DeferredBlock<Block>>> COLORED_POTTED_PLANTS = registerColoredPottedPlant();
    public static final ColorCollection<DeferredBlock<ColoredDecoratedPotBlock>> COLORED_DECORATED_POTS = registerColored(
            "decorated_pot",
            BLOCKS::registerBlock,
            ColoredDecoratedPotBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.DECORATED_POT)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_REDSTONE_LAMPS = registerColored(
            "redstone_lamp",
            RedstoneLampBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_LAMP)
    );
    public static final DeferredBlock<LiquidBlock> DYED_WATER = BLOCKS.registerBlock(
            "dyed_water",
            p -> new DyedWaterLiquidBlock(ModFluids.DYED_WATER.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WATER)
    );
    public static final DeferredBlock<Block> DYED_WATER_CAULDRON = BLOCKS.registerBlock(
            "dyed_water_cauldron",
            p -> new DyedWaterCauldronBlock(null, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_DYED_WATER_CAULDRONS = registerColored(
            "dyed_water_cauldron",
            BLOCKS::registerBlock,
            DyedWaterCauldronBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON)
    );
    public static final DeferredBlock<LiquidBlock> RGB_WATER = BLOCKS.registerBlock(
            "rgb_water",
            p -> new LiquidBlock(ModFluids.RGB_WATER.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WATER)
    );
    public static final ColorCollection<DeferredBlock<Block>> COLORED_POTATO_PEELS_BLOCK = registerColored(
                "potato_peels_block",
                    Block::new,
                    BlockBehaviour.Properties.of()
                            .instrument(NoteBlockInstrument.BANJO)
                            .strength(2.0F)
                            .sound(ModSoundType.POTONE)
                            .ignitedByLava()
    );
    public static final DeferredBlock<Block> HARDENED_GLASS = registerBlock(
            "hardened_glass",
            TransparentBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)
                    .strength(10.0F, 9.0F)
                    .sound(ModSoundType.LEGACY_GLASS)
    );
    public static final ColorCollection<DeferredBlock<Block>> HARDENED_STAINED_GLASS = ColorCollectionUtil.registerBlocks(
            ColorCollection.NAMES.map(color -> "hardened_" + color + "_stained_glass"),
            ModBlocks::registerBlock,
            StainedGlassBlock::new,
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS.white())
                    .mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
                    .strength(10.0F, 9.0F)
                    .sound(ModSoundType.LEGACY_GLASS)
    );
    public static final DeferredBlock<Block> HARDENED_GLASS_PANE = registerBlock(
            "hardened_glass_pane",
            IronBarsBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE)
                    .strength(10.0F, 9.0F)
                    .sound(ModSoundType.LEGACY_GLASS)
    );
    public static final ColorCollection<DeferredBlock<Block>> HARDENED_STAINED_GLASS_PANE = ColorCollectionUtil.registerBlocks(
            ColorCollection.NAMES.map(color -> "hardened_" + color + "_stained_glass_pane"),
            ModBlocks::registerBlock,
            StainedGlassPaneBlock::new,
            color -> BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS_PANE.white())
                    .mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
                    .strength(10.0F, 9.0F)
                    .sound(ModSoundType.LEGACY_GLASS)
    );
    public static final DeferredBlock<Block> RGB_WOOL = registerBlock(
            "rgb_wool",
            Block::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white())
    );
    public static final DeferredBlock<Block> RGB_WOOL_STAIRS = registerStair("rgb_wool_stairs", RGB_WOOL);
    public static final DeferredBlock<Block> RGB_WOOL_SLAB = registerSlab("rgb_wool_slab", RGB_WOOL);
    public static final DeferredBlock<Block> RGB_CARPET = registerBlock(
            "rgb_carpet",
            CarpetBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.white())
    );
    public static final DeferredBlock<Block> RGB_TERRACOTTA = registerBlock(
            "rgb_terracotta",
            Block::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA)
    );
    public static final DeferredBlock<Block> RGB_CONCRETE = registerBlock(
            "rgb_concrete",
            Block::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE.white())
    );
    public static final DeferredBlock<Block> RGB_CONCRETE_STAIRS = registerStair("rgb_concrete_stairs", RGB_CONCRETE);
    public static final DeferredBlock<Block> RGB_CONCRETE_SLAB = registerSlab("rgb_concrete_slab", RGB_CONCRETE);
    public static final DeferredBlock<Block> RGB_CONCRETE_POWDER = registerBlock(
            "rgb_concrete_powder",
            p -> new ConcretePowderBlock(RGB_CONCRETE.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE_POWDER.white())
    );
    public static final DeferredBlock<Block> RGB_GLAZED_TERRACOTTA = registerBlock(
            "rgb_glazed_terracotta",
            GlazedTerracottaBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLAZED_TERRACOTTA.white())
    );
    public static final DeferredBlock<Block> RGB_STAINED_GLASS = registerBlock(
            "rgb_stained_glass",
            TransparentBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS.white())
    );
    public static final DeferredBlock<Block> RGB_STAINED_GLASS_PANE = registerBlock(
            "rgb_stained_glass_pane",
            IronBarsBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS_PANE.white())
    );
    public static final DeferredBlock<Block> RGB_BED = registerBlock(
            "rgb_bed",
            p -> new BedBlock(DyeColor.RED, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BED.red())
    );
    public static final DeferredBlock<Block> RGB_CANDLE = registerBlock(
            "rgb_candle",
            CandleBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CANDLE)
    );
    public static final DeferredBlock<Block> RGB_CANDLE_CAKE = BLOCKS.registerBlock(
            "rgb_candle_cake",
            p -> new CandleCakeBlock(RGB_CANDLE.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CANDLE_CAKE)
    );
    public static final DeferredBlock<Block> RGB_SHULKER_BOX = BLOCKS.registerBlock(
            "rgb_shulker_box",
            p -> new ShulkerBoxBlock(null, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SHULKER_BOX)
    );
    public static final DeferredBlock<Block> RGB_BANNER = BLOCKS.registerBlock(
            "rgb_banner",
            ColoredBannerBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BANNER.white())
    );
    public static final DeferredBlock<Block> RGB_WALL_BANNER = BLOCKS.registerBlock(
            "rgb_wall_banner",
            ColoredWallBannerBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WALL_BANNER.white())
                    .overrideLootTable(RGB_BANNER.get().getLootTable())
                    .overrideDescription(RGB_BANNER.get().getDescriptionId())
    );
    public static final DeferredBlock<Block> MISSINGNO = registerBlock(
            "missingno",
            Block::new,
            BlockBehaviour.Properties::of
    );
    public static final DeferredBlock<Block> MISSINGNO_WOOL = registerBlock(
            "missingno_wool",
            Block::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.black())
    );
    public static final DeferredBlock<Block> MISSINGNO_WOOL_STAIRS = registerStair("missingno_wool_stairs", MISSINGNO_WOOL);
    public static final DeferredBlock<Block> MISSINGNO_WOOL_SLAB = registerSlab("missingno_wool_slab", MISSINGNO_WOOL);
    public static final DeferredBlock<Block> MISSINGNO_CARPET = registerBlock(
            "missingno_carpet",
            CarpetBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.black())
    );
    public static final DeferredBlock<Block> MISSINGNO_TERRACOTTA = registerBlock(
            "missingno_terracotta",
            Block::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.black())
    );
    public static final DeferredBlock<Block> MISSINGNO_CONCRETE = registerBlock(
            "missingno_concrete",
            Block::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE.black())
    );
    public static final DeferredBlock<Block> MISSINGNO_CONCRETE_STAIRS = registerStair("missingno_concrete_stairs", MISSINGNO_CONCRETE);
    public static final DeferredBlock<Block> MISSINGNO_CONCRETE_SLAB = registerSlab("missingno_concrete_slab", MISSINGNO_CONCRETE);
    public static final DeferredBlock<Block> MISSINGNO_CONCRETE_POWDER = registerBlock(
            "missingno_concrete_powder",
            p -> new ConcretePowderBlock(MISSINGNO_CONCRETE.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE_POWDER.black())
    );
    public static final DeferredBlock<Block> MISSINGNO_GLAZED_TERRACOTTA = registerBlock(
            "missingno_glazed_terracotta",
            GlazedTerracottaBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.GLAZED_TERRACOTTA.black())
    );
    public static final DeferredBlock<Block> MISSINGNO_STAINED_GLASS = registerBlock(
            "missingno_stained_glass",
            TransparentBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS.black())
    );
    public static final DeferredBlock<Block> MISSINGNO_STAINED_GLASS_PANE = registerBlock(
            "missingno_stained_glass_pane",
            IronBarsBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS_PANE.black())
    );
    public static final DeferredBlock<Block> MISSINGNO_SHULKER_BOX = BLOCKS.registerBlock(
            "missingno_shulker_box",
            p -> new ShulkerBoxBlock(null, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SHULKER_BOX)
    );
    public static final DeferredBlock<Block> MISSINGNO_BED = registerBlock(
            "missingno_bed",
            p -> new BedBlock(DyeColor.RED, p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BED.black())
    );
    public static final DeferredBlock<Block> MISSINGNO_CANDLE = registerBlock(
            "missingno_candle",
            CandleBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_CANDLE.black())
    );
    public static final DeferredBlock<Block> MISSINGNO_CANDLE_CAKE = BLOCKS.registerBlock(
            "missingno_candle_cake",
            p -> new CandleCakeBlock(MISSINGNO_CANDLE.get(), p),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_CANDLE_CAKE.black())
    );

    private static List<DeferredBlock<Block>> registerClassic(String key, Function<BlockBehaviour.Properties, Block> block, BlockBehaviour.Properties properties) {
        List<DeferredBlock<Block>> blocks = new ArrayList<>();
        for (String color : CLASSIC_COLORS) {
            String name = color.concat("_").concat(key);
            DeferredBlock<Block> deferredBlock = registerBlock(name, block, () -> properties.mapColor(CLASSIC_COLORS_MAP_COLOR.get(CLASSIC_COLORS.indexOf(color))));
            blocks.add(deferredBlock);
        }
        return blocks;
    }

    private static Map<ResourceKey<Block>, ColorCollection<DeferredBlock<Block>>> registerColoredPottedPlant() {
        Map<ResourceKey<Block>, ColorCollection<DeferredBlock<Block>>> pottedPlants = new LinkedHashMap<>();
        for (ResourceKey<Block> plant : POTTABLE_PLANTS) {
            pottedPlants.put(plant, ColorCollectionUtil.registerBlocks(
                    createSimpleColored("potted_" + plant.identifier().getPath()),
                    BLOCKS::registerBlock,
                    (color, p) -> new ColoredFlowerPotBlock(COLORED_FLOWER_POTS.pick(color), DeferredBlock.createBlock(plant), color, p),
                    color -> BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWER_POT).mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color)).randomTicks()
            ));
        }
        return pottedPlants;
    }

    private static ColorCollection<DeferredBlock<Block>> registerColoredStairs(String name, ColorCollection<DeferredBlock<Block>> base) {
        return ColorCollection.zipMap(ColorCollection.VALUES, createSimpleColored(name), (color, id) -> registerStair(id, base.pick(color)));
    }

    private static <T extends Block> ColorCollection<DeferredBlock<T>> registerColored(
            String key,
            TriFunction<String, Function<BlockBehaviour.Properties, T>, Supplier<BlockBehaviour.Properties>, DeferredBlock<T>> register,
            BiFunction<DyeColor, BlockBehaviour.Properties, T> block,
            BlockBehaviour.Properties properties
    ) {
        return ColorCollectionUtil.registerBlocks(
                createSimpleColored(key),
                register,
                block,
                color -> properties.mapColor(MapColor.DYE_TO_DEFAULT_COLOR.pick(color))
        );
    }

    private static <T extends Block> ColorCollection<DeferredBlock<T>> registerColored(String key,  BiFunction<DyeColor, BlockBehaviour.Properties, T> block, BlockBehaviour.Properties properties) {
        return registerColored(key, ModBlocks::registerBlock, block, properties);
    }

    private static <T extends Block> ColorCollection<DeferredBlock<T>> registerColored(String key, Function<BlockBehaviour.Properties, ? extends T> block, BlockBehaviour.Properties properties) {
        return registerColored(key, (color, p) -> block.apply(p), properties);
    }

    private static String formatName(String key, DyeColor color) {
        String prefix = "";
        if(key.startsWith("waxed_")) {
            prefix = "waxed_";
            key = key.replace(prefix, "");
        }

        return prefix + color.getName() + "_" + key;
    }

    private static DeferredBlock<Block> registerFlowerBlock(String name, Function<BlockBehaviour.Properties, ? extends Block> block, Supplier<BlockBehaviour.Properties> properties) {
        DeferredBlock<Block> deferredBlock = registerBlock(name, block, properties);
        POTTABLE_PLANTS.add(deferredBlock.key());
        return deferredBlock;
    }

    private static DeferredBlock<Block> registerPottedFlowerBlock(DeferredBlock<? extends Block> flower) {
        return BLOCKS.registerBlock(
                "potted_" + name(flower),
                p -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, flower, p),
                p -> p.instabreak().noOcclusion().pushReaction(PushReaction.POPPED)
        );
    }

    private static <T extends Block> DeferredBlock<Block> registerStair(String name, DeferredBlock<T> base) {
        return registerBlock(name, p -> new StairBlock(base.get().defaultBlockState(), p), () -> BlockBehaviour.Properties.ofFullCopy(base.get()).isViewBlocking(Blocks.NEAR_PLANE_INTERSECTS_OUTLINE));
    }

    private static <T extends Block> DeferredBlock<Block> registerSlab(String name, DeferredBlock<T> base) {
        return registerBlock(name, SlabBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(base.get()).isViewBlocking(Blocks.NEAR_PLANE_INTERSECTS_OUTLINE));
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, ? extends T> block, Supplier<BlockBehaviour.Properties> properties) {
        DeferredBlock<T> deferredBlock = BLOCKS.registerBlock(name, block, properties);
        ModItems.ITEMS.registerSimpleBlockItem(deferredBlock);
        return deferredBlock;
    }

    private static ColorCollection<String> createSimpleColored(String baseName) {
        return ColorCollection.zipMap(ColorCollection.VALUES, ColorCollection.create(baseName), (color, id) -> formatName(id, color));
    }

    private static ColoringColorCollection<String> createSimpleCopper(String baseName) {
        return ColoringColorCollection.prefixWithState(ColoringColorCollection.create(baseName));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
