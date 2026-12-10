package astro.sensible_inv_tweaks.blocks;

import astro.sensible_inv_tweaks.SensibleInventoryTweaks;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.type.BlockSetTypeBuilder;
import net.minecraft.block.*;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ColorCode;
import net.minecraft.util.Identifier;
import org.spongepowered.include.com.google.common.base.Function;

import static net.minecraft.block.Blocks.*;

public class ModBlocks {

    private static Block register(String name, Function<AbstractBlock.Settings, Block> factory, AbstractBlock.Settings settings) {
        final Identifier identifier = Identifier.of(SensibleInventoryTweaks.MOD_ID, name);
        final RegistryKey<Block> registryKey = RegistryKey.of(RegistryKeys.BLOCK, identifier);

        final Block block = Blocks.register(registryKey, factory, settings);
        Items.register(block);
        return block;
    }

    //Steel Related
    public static final Block RAW_CARBON_IRON_BLOCK = register(
            "raw_carbon_iron_block",
            Block::new, AbstractBlock.Settings.copy(Blocks.RAW_IRON_BLOCK).mapColor(MapColor.GRAY));
    public static final Block STEEL_BLOCK = register(
            "steel_block",
            Block::new, AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.GRAY));
    public static final Block STEEL_BARS = register(
            "steel_bars", PaneBlock::new, AbstractBlock.Settings.copy(Blocks.IRON_BARS));

    public static Block STEEL_TILES = register("steel_tiles",
            Block::new, AbstractBlock.Settings.copy(STEEL_BLOCK));
    public static Block STEEL_TILE_STAIRS = register("steel_tile_stairs",
            settings -> new StairsBlock(STEEL_TILES.getDefaultState(), settings),
            Block.Settings.copy(STEEL_TILES));
    public static SlabBlock STEEL_TILE_SLAB = (SlabBlock) register("steel_tile_slab",
            SlabBlock::new, Block.Settings.copy(STEEL_TILES));
    public static WallBlock STEEL_TILE_WALL = (WallBlock) register("steel_tile_wall",
            WallBlock::new, Block.Settings.copy(STEEL_TILES));
    public static final Block STEEL_DOOR = register(
            "steel_door",
            settings -> new DoorBlock(ModBlockSetTypes.STEEL, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.GRAY).strength(5.0F).nonOpaque().pistonBehavior(PistonBehavior.DESTROY)
    );
    public static final Block STEEL_TRAPDOOR = register(
            "steel_trapdoor",
            settings -> new TrapdoorBlock(ModBlockSetTypes.STEEL, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.GRAY).requiresTool().strength(5.0F).nonOpaque().allowsSpawning(Blocks::never)
    );

    //Polished Cobblestone
    public static Block POLISHED_COBBLESTONE = register("polished_cobblestone",
            Block::new, AbstractBlock.Settings.copy(COBBLESTONE));
    public static Block POLISHED_COBBLESTONE_STAIRS = register("polished_cobblestone_stairs",
            settings -> new StairsBlock(POLISHED_COBBLESTONE.getDefaultState(), settings),
            Block.Settings.copy(POLISHED_COBBLESTONE));
    public static SlabBlock POLISHED_COBBLESTONE_SLAB = (SlabBlock) register("polished_cobblestone_slab",
            SlabBlock::new, Block.Settings.copy(POLISHED_COBBLESTONE));
    public static WallBlock POLISHED_COBBLESTONE_WALL = (WallBlock) register("polished_cobblestone_wall",
            WallBlock::new, Block.Settings.copy(POLISHED_COBBLESTONE));

    //Lapis Blockset
    public static Block LAPIS_STAIRS = register("lapis_stairs",
            settings -> new StairsBlock(LAPIS_BLOCK.getDefaultState(), settings),
            Block.Settings.copy(LAPIS_BLOCK));
    public static SlabBlock LAPIS_SLAB = (SlabBlock) register("lapis_slab",
            SlabBlock::new, Block.Settings.copy(LAPIS_BLOCK));
    public static WallBlock LAPIS_WALL = (WallBlock) register("lapis_wall",
            WallBlock::new, Block.Settings.copy(LAPIS_BLOCK));
    public static Block CHISELED_LAPIS = register("chiseled_lapis",
            Block::new, AbstractBlock.Settings.copy(LAPIS_BLOCK));
    public static Block LAPIS_BRICKS = register("lapis_bricks",
            Block::new, AbstractBlock.Settings.copy(LAPIS_BLOCK));
    public static Block LAPIS_BRICK_STAIRS = register("lapis_brick_stairs",
            settings -> new StairsBlock(LAPIS_BRICKS.getDefaultState(), settings),
            Block.Settings.copy(LAPIS_BRICKS));
    public static SlabBlock LAPIS_BRICK_SLAB = (SlabBlock) register("lapis_brick_slab",
            SlabBlock::new, Block.Settings.copy(LAPIS_BRICKS));
    public static WallBlock LAPIS_BRICK_WALL = (WallBlock) register("lapis_brick_wall",
            WallBlock::new, Block.Settings.copy(LAPIS_BRICKS));
    public static Block LAPIS_PILLAR = register("lapis_pillar",
            PillarBlock::new, AbstractBlock.Settings.copy(LAPIS_BLOCK));
    public static Block SMOOTH_LAPIS = register("smooth_lapis",
            Block::new, AbstractBlock.Settings.copy(LAPIS_BLOCK));
    public static Block SMOOTH_LAPIS_STAIRS = register("smooth_lapis_stairs",
            settings -> new StairsBlock(SMOOTH_LAPIS.getDefaultState(), settings),
            Block.Settings.copy(SMOOTH_LAPIS));
    public static SlabBlock SMOOTH_LAPIS_SLAB = (SlabBlock) register("smooth_lapis_slab",
            SlabBlock::new, Block.Settings.copy(SMOOTH_LAPIS));
    public static WallBlock SMOOTH_LAPIS_WALL = (WallBlock) register("smooth_lapis_wall",
            WallBlock::new, Block.Settings.copy(SMOOTH_LAPIS));

    //Metal Decoration Blocks
    public static Block CHISELED_IRON_BRICKS = register("chiseled_iron_bricks",
            Block::new, AbstractBlock.Settings.copy(IRON_BLOCK));
    public static Block IRON_BRICKS = register("iron_bricks",
            Block::new, AbstractBlock.Settings.copy(IRON_BLOCK));
    public static Block IRON_BRICK_STAIRS = register("iron_brick_stairs",
            settings -> new StairsBlock(IRON_BRICKS.getDefaultState(), settings),
            Block.Settings.copy(IRON_BRICKS));
    public static SlabBlock IRON_BRICK_SLAB = (SlabBlock) register("iron_brick_slab",
            SlabBlock::new, Block.Settings.copy(IRON_BRICKS));
    public static WallBlock IRON_BRICK_WALL = (WallBlock) register("iron_brick_wall",
            WallBlock::new, Block.Settings.copy(IRON_BRICKS));

    public static Block CHISELED_GOLD_BRICKS = register("chiseled_gold_bricks",
            Block::new, AbstractBlock.Settings.copy(GOLD_BLOCK));
    public static Block GOLD_BRICKS = register("gold_bricks",
            Block::new, AbstractBlock.Settings.copy(GOLD_BLOCK));
    public static Block GOLD_BRICK_STAIRS = register("gold_brick_stairs",
            settings -> new StairsBlock(GOLD_BRICKS.getDefaultState(), settings),
            Block.Settings.copy(GOLD_BRICKS));
    public static SlabBlock GOLD_BRICK_SLAB = (SlabBlock) register("gold_brick_slab",
            SlabBlock::new, Block.Settings.copy(GOLD_BRICKS));
    public static WallBlock GOLD_BRICK_WALL = (WallBlock) register("gold_brick_wall",
            WallBlock::new, Block.Settings.copy(GOLD_BRICKS));

    public static Block CHISELED_EMERALD_BRICKS = register("chiseled_emerald_bricks",
            Block::new, AbstractBlock.Settings.copy(EMERALD_BLOCK));
    public static Block EMERALD_BRICKS = register("emerald_bricks",
            Block::new, AbstractBlock.Settings.copy(EMERALD_BLOCK));
    public static Block EMERALD_BRICK_STAIRS = register("emerald_brick_stairs",
            settings -> new StairsBlock(EMERALD_BRICKS.getDefaultState(), settings),
            Block.Settings.copy(EMERALD_BRICKS));
    public static SlabBlock EMERALD_BRICK_SLAB = (SlabBlock) register("emerald_brick_slab",
            SlabBlock::new, Block.Settings.copy(EMERALD_BRICKS));
    public static WallBlock EMERALD_BRICK_WALL = (WallBlock) register("emerald_brick_wall",
            WallBlock::new, Block.Settings.copy(EMERALD_BRICKS));

    public static Block CHISELED_DIAMOND_BRICKS = register("chiseled_diamond_bricks",
            Block::new, AbstractBlock.Settings.copy(DIAMOND_BLOCK));
    public static Block DIAMOND_BRICKS = register("diamond_bricks",
            Block::new, AbstractBlock.Settings.copy(DIAMOND_BLOCK));
    public static Block DIAMOND_BRICK_STAIRS = register("diamond_brick_stairs",
            settings -> new StairsBlock(DIAMOND_BRICKS.getDefaultState(), settings),
            Block.Settings.copy(DIAMOND_BRICKS));
    public static SlabBlock DIAMOND_BRICK_SLAB = (SlabBlock) register("diamond_brick_slab",
            SlabBlock::new, Block.Settings.copy(DIAMOND_BRICKS));
    public static WallBlock DIAMOND_BRICK_WALL = (WallBlock) register("diamond_brick_wall",
            WallBlock::new, Block.Settings.copy(DIAMOND_BRICKS));

    public static Block CHISELED_NETHERITE_BRICKS = register("chiseled_netherite_bricks",
            Block::new, AbstractBlock.Settings.copy(NETHERITE_BLOCK));
    public static Block NETHERITE_BRICKS = register("netherite_bricks",
            Block::new, AbstractBlock.Settings.copy(NETHERITE_BLOCK));
    public static Block NETHERITE_BRICK_STAIRS = register("netherite_brick_stairs",
            settings -> new StairsBlock(NETHERITE_BRICKS.getDefaultState(), settings),
            Block.Settings.copy(NETHERITE_BRICKS));
    public static SlabBlock NETHERITE_BRICK_SLAB = (SlabBlock) register("netherite_brick_slab",
            SlabBlock::new, Block.Settings.copy(NETHERITE_BRICKS));
    public static WallBlock NETHERITE_BRICK_WALL = (WallBlock) register("netherite_brick_wall",
            WallBlock::new, Block.Settings.copy(NETHERITE_BRICKS));

    //Compression Blocks
    public static Block BLAZE_PILLAR = register("blaze_pillar",
            PillarBlock::new, AbstractBlock.Settings.copy(IRON_BLOCK).luminance(state -> 14));
    public static Block BREEZE_PILLAR = register("breeze_pillar",
            BreezePillarBlock::new, AbstractBlock.Settings.copy(IRON_BLOCK));
    public static Block FEATHER_BLOCK = register("feather_block",
            HayBlock::new, AbstractBlock.Settings.copy(HAY_BLOCK).mapColor(MapColor.WHITE).sounds(BlockSoundGroup.WOOL));
    public static Block GUNPOWDER_BLOCK = register("gunpowder_block",
            settings -> new GunpowderBlock(new ColorCode(1768648059), settings),
            AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
    public static Block SUGAR_BLOCK = register("sugar_block",
            settings -> new ColoredFallingBlock(new ColorCode(-555884033), settings),
            AbstractBlock.Settings.create().mapColor(MapColor.WHITE).instrument(NoteBlockInstrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
    public static final Block STICK_BUNDLE = register("stick_bundle",
            PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(1.5F).sounds(BlockSoundGroup.WOOD).burnable());


    public static Block BUNDLED_THATCH = register("bundled_thatch",
            HayBlock::new, AbstractBlock.Settings.copy(HAY_BLOCK).mapColor(MapColor.RAW_IRON_PINK).sounds(BlockSoundGroup.GRASS));
    public static Block THATCH = register("thatch",
            ThatchBlock::new, AbstractBlock.Settings.copy(HAY_BLOCK).mapColor(MapColor.RAW_IRON_PINK).sounds(BlockSoundGroup.GRASS));
    public static Block THATCH_STAIRS = register("thatch_stairs",
            settings -> new StairsBlock(THATCH.getDefaultState(), settings),
            Block.Settings.copy(THATCH));
    public static SlabBlock THATCH_SLAB = (SlabBlock) register("thatch_slab",
            SlabBlock::new, Block.Settings.copy(THATCH));
    public static WallBlock THATCH_WALL = (WallBlock) register("thatch_wall",
            WallBlock::new, Block.Settings.copy(THATCH));

    public static Block WHEAT_SEED_SACK = register("wheat_seed_sack",
            SackBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).instrument(NoteBlockInstrument.BANJO).strength(0.5F).sounds(BlockSoundGroup.GRASS));
    public static Block PUMPKIN_SEED_SACK = register("pumpkin_seed_sack",
            SackBlock::new, AbstractBlock.Settings.copy(WHEAT_SEED_SACK));
    public static Block MELON_SEED_SACK = register("melon_seed_sack",
            SackBlock::new, AbstractBlock.Settings.copy(WHEAT_SEED_SACK));
    public static Block POTATO_SACK = register("potato_sack",
            SackBlock::new, AbstractBlock.Settings.copy(WHEAT_SEED_SACK));
    public static Block CARROT_SACK = register("carrot_sack",
            SackBlock::new, AbstractBlock.Settings.copy(WHEAT_SEED_SACK));
    public static Block APPLE_SACK = register("apple_sack",
            SackBlock::new, AbstractBlock.Settings.copy(WHEAT_SEED_SACK));

    public static final Block GLISTERING_MELON = register("glistering_melon",
            GlisteringMelonBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.YELLOW).strength(1.0F).sounds(BlockSoundGroup.WOOD).pistonBehavior(PistonBehavior.DESTROY).luminance(state -> 7));

    //Snow and Ice related blocks
    public static Block PACKED_SNOW = register("packed_snow",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.WHITE).requiresTool().strength(0.5F).sounds(BlockSoundGroup.SNOW));
    public static Block PACKED_SNOW_STAIRS = register("packed_snow_stairs",
            settings -> new StairsBlock(PACKED_SNOW.getDefaultState(), settings),
            Block.Settings.copy(PACKED_SNOW));
    public static SlabBlock PACKED_SNOW_SLAB = (SlabBlock) register("packed_snow_slab",
            SlabBlock::new, Block.Settings.copy(PACKED_SNOW));
    public static WallBlock PACKED_SNOW_WALL = (WallBlock) register("packed_snow_wall",
            WallBlock::new, Block.Settings.copy(PACKED_SNOW));

    public static Block CUT_PACKED_ICE = register("cut_packed_ice",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_PURPLE).requiresTool().slipperiness(0.98F).strength(0.5F).sounds(BlockSoundGroup.GLASS));
    public static Block CUT_PACKED_ICE_STAIRS = register("cut_packed_ice_stairs",
            settings -> new StairsBlock(CUT_PACKED_ICE.getDefaultState(), settings),
            Block.Settings.copy(CUT_PACKED_ICE));
    public static SlabBlock CUT_PACKED_ICE_SLAB = (SlabBlock) register("cut_packed_ice_slab",
            SlabBlock::new, Block.Settings.copy(CUT_PACKED_ICE));
    public static WallBlock CUT_PACKED_ICE_WALL = (WallBlock) register("cut_packed_ice_wall",
            WallBlock::new, Block.Settings.copy(CUT_PACKED_ICE));
    public static Block CHISELED_PACKED_ICE = register("chiseled_packed_ice",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_PURPLE).requiresTool().slipperiness(0.98F).strength(0.5F).sounds(BlockSoundGroup.GLASS));


    public static Block CUT_BLUE_ICE = register("cut_blue_ice",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_PURPLE).requiresTool().strength(2.8F).slipperiness(0.989F).sounds(BlockSoundGroup.GLASS));
    public static Block CUT_BLUE_ICE_STAIRS = register("cut_blue_ice_stairs",
            settings -> new StairsBlock(CUT_BLUE_ICE.getDefaultState(), settings),
            Block.Settings.copy(CUT_BLUE_ICE));
    public static SlabBlock CUT_BLUE_ICE_SLAB = (SlabBlock) register("cut_blue_ice_slab",
            SlabBlock::new, Block.Settings.copy(CUT_BLUE_ICE));
    public static WallBlock CUT_BLUE_ICE_WALL = (WallBlock) register("cut_blue_ice_wall",
            WallBlock::new, Block.Settings.copy(CUT_BLUE_ICE));
    public static Block CHISELED_BLUE_ICE = register("chiseled_blue_ice",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.PALE_PURPLE).requiresTool().strength(2.8F).slipperiness(0.989F).sounds(BlockSoundGroup.GLASS));

    //Redstone Lamp Variants
    public static final Block OCHRE_REDSTONE_LAMP = register("ochre_redstone_lamp",
            RedstoneLampBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_YELLOW).luminance(createLightLevelFromLitBlockState(15))
                    .strength(0.3F).sounds(BlockSoundGroup.GLASS).allowsSpawning(Blocks::always));
    public static final Block PEARLESCENT_REDSTONE_LAMP = register("pearlescent_redstone_lamp",
            RedstoneLampBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_PURPLE).luminance(createLightLevelFromLitBlockState(15))
                    .strength(0.3F).sounds(BlockSoundGroup.GLASS).allowsSpawning(Blocks::always));
    public static final Block SEA_REDSTONE_LAMP = register("sea_redstone_lamp",
            RedstoneLampBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_CYAN).luminance(createLightLevelFromLitBlockState(15))
                    .strength(0.3F).sounds(BlockSoundGroup.GLASS).allowsSpawning(Blocks::always));
    public static final Block VERDANT_REDSTONE_LAMP = register("verdant_redstone_lamp",
            RedstoneLampBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_LIME).luminance(createLightLevelFromLitBlockState(15))
                    .strength(0.3F).sounds(BlockSoundGroup.GLASS).allowsSpawning(Blocks::always));

    //Misc
    public static final Block FRAMED_GLASS = register("framed_glass",
            TransparentBlock::new, AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(1.0F, 6.0F).sounds(BlockSoundGroup.GLASS).nonOpaque()
                    .allowsSpawning(Blocks::never).solidBlock(Blocks::never).suffocates(Blocks::never).blockVision(Blocks::never));
    public static final Block FRAMED_GLASS_PANE = register("framed_glass_pane",
            PaneBlock::new, AbstractBlock.Settings.create().instrument(NoteBlockInstrument.HAT).strength(1.0F, 6.0F).sounds(BlockSoundGroup.GLASS).nonOpaque());

    public static final Block GLOWSTICK = register("glowstick",
            GlowstickBlock::new,
            AbstractBlock.Settings.create().noCollision().breakInstantly().luminance(state -> state.get(Properties.WATERLOGGED) ? 14 : 0).sounds(BlockSoundGroup.SLIME).pistonBehavior(PistonBehavior.DESTROY)
    );
    public static final Block WALL_GLOWSTICK = register(
            "wall_glowstick",
            WallGlowstickBlock::new,
            AbstractBlock.Settings.create().noCollision().breakInstantly().luminance(state -> state.get(Properties.WATERLOGGED) ? 14 : 0).sounds(BlockSoundGroup.SLIME).pistonBehavior(PistonBehavior.DESTROY)
    );


    public static Block QUARTZ_BRICK_STAIRS = register("quartz_brick_stairs",
            settings -> new StairsBlock(QUARTZ_BRICKS.getDefaultState(), settings),
            Block.Settings.copy(QUARTZ_BRICKS));
    public static SlabBlock QUARTZ_BRICK_SLAB = (SlabBlock) register("quartz_brick_slab",
            SlabBlock::new, Block.Settings.copy(QUARTZ_BRICKS));
    public static WallBlock QUARTZ_BRICK_WALL = (WallBlock) register("quartz_brick_wall",
            WallBlock::new, Block.Settings.copy(QUARTZ_BRICKS));

    public static void registerBlocks() {
        SensibleInventoryTweaks.LOGGER.info("Registering Blocks for " + SensibleInventoryTweaks.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.addBefore(Blocks.OAK_LOG, ModBlocks.STICK_BUNDLE);

            entries.addAfter(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE, ModBlocks.STEEL_BLOCK);
            entries.addAfter(ModBlocks.STEEL_BLOCK, ModBlocks.STEEL_TILES);
            entries.addAfter(ModBlocks.STEEL_TILES, ModBlocks.STEEL_TILE_STAIRS);
            entries.addAfter(ModBlocks.STEEL_TILE_STAIRS, ModBlocks.STEEL_TILE_SLAB);
            entries.addAfter(ModBlocks.STEEL_TILE_SLAB, ModBlocks.STEEL_TILE_WALL);
            entries.addAfter(ModBlocks.STEEL_TILE_WALL, ModBlocks.STEEL_BARS);
            entries.addAfter(ModBlocks.STEEL_BARS, ModBlocks.STEEL_DOOR);
            entries.addAfter(ModBlocks.STEEL_DOOR, ModBlocks.STEEL_TRAPDOOR);

            entries.addAfter(Blocks.LAPIS_BLOCK, ModBlocks.LAPIS_STAIRS);
            entries.addAfter(ModBlocks.LAPIS_STAIRS, ModBlocks.LAPIS_SLAB);
            entries.addAfter(ModBlocks.LAPIS_SLAB, ModBlocks.LAPIS_WALL);
            entries.addAfter(ModBlocks.LAPIS_WALL, ModBlocks.CHISELED_LAPIS);
            entries.addAfter(ModBlocks.CHISELED_LAPIS, ModBlocks.LAPIS_BRICKS);
            entries.addAfter(ModBlocks.LAPIS_BRICKS, ModBlocks.LAPIS_BRICK_STAIRS);
            entries.addAfter(ModBlocks.LAPIS_BRICK_STAIRS, ModBlocks.LAPIS_BRICK_SLAB);
            entries.addAfter(ModBlocks.LAPIS_BRICK_SLAB, ModBlocks.LAPIS_BRICK_WALL);
            entries.addAfter(ModBlocks.LAPIS_BRICK_WALL, ModBlocks.LAPIS_PILLAR);
            entries.addAfter(ModBlocks.LAPIS_PILLAR, ModBlocks.SMOOTH_LAPIS);
            entries.addAfter(ModBlocks.SMOOTH_LAPIS, ModBlocks.SMOOTH_LAPIS_STAIRS);
            entries.addAfter(ModBlocks.SMOOTH_LAPIS_STAIRS, ModBlocks.SMOOTH_LAPIS_SLAB);
            entries.addAfter(ModBlocks.SMOOTH_LAPIS_SLAB, ModBlocks.SMOOTH_LAPIS_WALL);

            entries.addAfter(Blocks.IRON_BLOCK, ModBlocks.IRON_BRICKS);
            entries.addAfter(ModBlocks.IRON_BRICKS, ModBlocks.IRON_BRICK_STAIRS);
            entries.addAfter(ModBlocks.IRON_BRICK_STAIRS, ModBlocks.IRON_BRICK_SLAB);
            entries.addAfter(ModBlocks.IRON_BRICK_SLAB, ModBlocks.IRON_BRICK_WALL);
            entries.addAfter(ModBlocks.IRON_BRICK_WALL, ModBlocks.CHISELED_IRON_BRICKS);

            entries.addAfter(Blocks.GOLD_BLOCK, ModBlocks.GOLD_BRICKS);
            entries.addAfter(ModBlocks.GOLD_BRICKS, ModBlocks.GOLD_BRICK_STAIRS);
            entries.addAfter(ModBlocks.GOLD_BRICK_STAIRS, ModBlocks.GOLD_BRICK_SLAB);
            entries.addAfter(ModBlocks.GOLD_BRICK_SLAB, ModBlocks.GOLD_BRICK_WALL);
            entries.addAfter(ModBlocks.GOLD_BRICK_WALL, ModBlocks.CHISELED_GOLD_BRICKS);

            entries.addAfter(Blocks.EMERALD_BLOCK, ModBlocks.EMERALD_BRICKS);
            entries.addAfter(ModBlocks.EMERALD_BRICKS, ModBlocks.EMERALD_BRICK_STAIRS);
            entries.addAfter(ModBlocks.EMERALD_BRICK_STAIRS, ModBlocks.EMERALD_BRICK_SLAB);
            entries.addAfter(ModBlocks.EMERALD_BRICK_SLAB, ModBlocks.EMERALD_BRICK_WALL);
            entries.addAfter(ModBlocks.EMERALD_BRICK_WALL, ModBlocks.CHISELED_EMERALD_BRICKS);

            entries.addAfter(Blocks.DIAMOND_BLOCK, ModBlocks.DIAMOND_BRICKS);
            entries.addAfter(ModBlocks.DIAMOND_BRICKS, ModBlocks.DIAMOND_BRICK_STAIRS);
            entries.addAfter(ModBlocks.DIAMOND_BRICK_STAIRS, ModBlocks.DIAMOND_BRICK_SLAB);
            entries.addAfter(ModBlocks.DIAMOND_BRICK_SLAB, ModBlocks.DIAMOND_BRICK_WALL);
            entries.addAfter(ModBlocks.DIAMOND_BRICK_WALL, ModBlocks.CHISELED_DIAMOND_BRICKS);

            entries.addAfter(Blocks.NETHERITE_BLOCK, ModBlocks.NETHERITE_BRICKS);
            entries.addAfter(ModBlocks.NETHERITE_BRICKS, ModBlocks.NETHERITE_BRICK_STAIRS);
            entries.addAfter(ModBlocks.NETHERITE_BRICK_STAIRS, ModBlocks.NETHERITE_BRICK_SLAB);
            entries.addAfter(ModBlocks.NETHERITE_BRICK_SLAB, ModBlocks.NETHERITE_BRICK_WALL);
            entries.addAfter(ModBlocks.NETHERITE_BRICK_WALL, ModBlocks.CHISELED_NETHERITE_BRICKS);

            entries.addBefore(Blocks.STONE_BRICKS, ModBlocks.POLISHED_COBBLESTONE);
            entries.addAfter(ModBlocks.POLISHED_COBBLESTONE, ModBlocks.POLISHED_COBBLESTONE_STAIRS);
            entries.addAfter(ModBlocks.POLISHED_COBBLESTONE_STAIRS, ModBlocks.POLISHED_COBBLESTONE_SLAB);
            entries.addAfter(ModBlocks.POLISHED_COBBLESTONE_SLAB, ModBlocks.POLISHED_COBBLESTONE_WALL);

            entries.addAfter(Blocks.CUT_RED_SANDSTONE_SLAB, ModBlocks.PACKED_SNOW);
            entries.addAfter(ModBlocks.PACKED_SNOW, ModBlocks.PACKED_SNOW_STAIRS);
            entries.addAfter(ModBlocks.PACKED_SNOW_STAIRS, ModBlocks.PACKED_SNOW_SLAB);
            entries.addAfter(ModBlocks.PACKED_SNOW_SLAB, ModBlocks.PACKED_SNOW_WALL);

            entries.addAfter(Blocks.CUT_RED_SANDSTONE_SLAB, ModBlocks.CUT_PACKED_ICE);
            entries.addAfter(ModBlocks.CUT_PACKED_ICE, ModBlocks.CUT_PACKED_ICE_STAIRS);
            entries.addAfter(ModBlocks.CUT_PACKED_ICE_STAIRS, ModBlocks.CUT_PACKED_ICE_SLAB);
            entries.addAfter(ModBlocks.CUT_PACKED_ICE_SLAB, ModBlocks.CUT_PACKED_ICE_WALL);
            entries.addAfter(ModBlocks.CUT_PACKED_ICE_WALL, ModBlocks.CHISELED_PACKED_ICE);

            entries.addAfter(Blocks.CUT_RED_SANDSTONE_SLAB, ModBlocks.CUT_BLUE_ICE);
            entries.addAfter(ModBlocks.CUT_BLUE_ICE, ModBlocks.CUT_BLUE_ICE_STAIRS);
            entries.addAfter(ModBlocks.CUT_BLUE_ICE_STAIRS, ModBlocks.CUT_BLUE_ICE_SLAB);
            entries.addAfter(ModBlocks.CUT_BLUE_ICE_SLAB, ModBlocks.CUT_BLUE_ICE_WALL);
            entries.addAfter(ModBlocks.CUT_BLUE_ICE_WALL, ModBlocks.CHISELED_BLUE_ICE);

            entries.addAfter(Blocks.QUARTZ_BRICKS, ModBlocks.QUARTZ_BRICK_STAIRS);
            entries.addAfter(ModBlocks.QUARTZ_BRICK_STAIRS, ModBlocks.QUARTZ_BRICK_SLAB);
            entries.addAfter(ModBlocks.QUARTZ_BRICK_SLAB, ModBlocks.QUARTZ_BRICK_WALL);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {
            entries.addAfter(Blocks.PEARLESCENT_FROGLIGHT, ModBlocks.BLAZE_PILLAR);
            entries.addAfter(ModBlocks.BLAZE_PILLAR, ModBlocks.BREEZE_PILLAR);
            entries.addAfter(Blocks.SUSPICIOUS_GRAVEL, ModBlocks.GUNPOWDER_BLOCK);
            entries.addAfter(ModBlocks.GUNPOWDER_BLOCK, ModBlocks.SUGAR_BLOCK);
            entries.addAfter(Blocks.REDSTONE_LAMP, ModBlocks.OCHRE_REDSTONE_LAMP);
            entries.addAfter(ModBlocks.OCHRE_REDSTONE_LAMP, ModBlocks.PEARLESCENT_REDSTONE_LAMP);
            entries.addAfter(ModBlocks.PEARLESCENT_REDSTONE_LAMP, ModBlocks.SEA_REDSTONE_LAMP);
            entries.addAfter(ModBlocks.SEA_REDSTONE_LAMP, ModBlocks.VERDANT_REDSTONE_LAMP);

            entries.addAfter(Blocks.COMPOSTER, ModBlocks.WHEAT_SEED_SACK);
            entries.addAfter(ModBlocks.WHEAT_SEED_SACK, ModBlocks.PUMPKIN_SEED_SACK);
            entries.addAfter(ModBlocks.PUMPKIN_SEED_SACK, ModBlocks.MELON_SEED_SACK);
            entries.addAfter(ModBlocks.MELON_SEED_SACK, ModBlocks.POTATO_SACK);
            entries.addAfter(ModBlocks.POTATO_SACK, ModBlocks.CARROT_SACK);
            entries.addAfter(ModBlocks.CARROT_SACK, ModBlocks.APPLE_SACK);

            entries.addAfter(Blocks.TINTED_GLASS, ModBlocks.FRAMED_GLASS);
            entries.addAfter(ModBlocks.FRAMED_GLASS, ModBlocks.FRAMED_GLASS_PANE);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
            entries.addAfter(Blocks.RAW_IRON_BLOCK, ModBlocks.RAW_CARBON_IRON_BLOCK);

            entries.addAfter(Blocks.HAY_BLOCK, ModBlocks.BUNDLED_THATCH);
            entries.addAfter(ModBlocks.BUNDLED_THATCH, ModBlocks.THATCH);
            entries.addAfter(ModBlocks.THATCH, ModBlocks.THATCH_STAIRS);
            entries.addAfter(ModBlocks.THATCH_STAIRS, ModBlocks.THATCH_SLAB);
            entries.addAfter(ModBlocks.THATCH_SLAB, ModBlocks.THATCH_WALL);
            entries.addAfter(ModBlocks.THATCH_WALL, ModBlocks.FEATHER_BLOCK);
            entries.addAfter(Blocks.MELON, ModBlocks.GLISTERING_MELON);
        });
    }
}
