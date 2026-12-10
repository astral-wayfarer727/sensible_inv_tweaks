package astro.sensible_inv_tweaks.datagen;

import astro.sensible_inv_tweaks.blocks.ModBlocks;
import astro.sensible_inv_tweaks.items.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.block.Blocks;
import net.minecraft.client.data.*;

public class SensibleInventoryModelProvider extends FabricModelProvider {
    public SensibleInventoryModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        //Steel Related
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RAW_CARBON_IRON_BLOCK);
        blockStateModelGenerator.registerBars(ModBlocks.STEEL_BARS);
        blockStateModelGenerator.registerDoor(ModBlocks.STEEL_DOOR);
        blockStateModelGenerator.registerOrientableTrapdoor(ModBlocks.STEEL_TRAPDOOR);

        BlockStateModelGenerator.BlockTexturePool steelTilePool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.STEEL_TILES);
        steelTilePool.stairs(ModBlocks.STEEL_TILE_STAIRS);
        steelTilePool.slab(ModBlocks.STEEL_TILE_SLAB);
        steelTilePool.wall(ModBlocks.STEEL_TILE_WALL);

        //Lapis Blockset
        BlockStateModelGenerator.BlockTexturePool lapisBlockExtrasPool = blockStateModelGenerator.registerCubeAllModelTexturePool(Blocks.LAPIS_BLOCK);
        lapisBlockExtrasPool.stairs(ModBlocks.LAPIS_STAIRS);
        lapisBlockExtrasPool.slab(ModBlocks.LAPIS_SLAB);
        lapisBlockExtrasPool.wall(ModBlocks.LAPIS_WALL);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHISELED_LAPIS);

        //Lapis Bricks
        BlockStateModelGenerator.BlockTexturePool lapisBrickPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.LAPIS_BRICKS);
        lapisBrickPool.stairs(ModBlocks.LAPIS_BRICK_STAIRS);
        lapisBrickPool.slab(ModBlocks.LAPIS_BRICK_SLAB);
        lapisBrickPool.wall(ModBlocks.LAPIS_BRICK_WALL);

        //Smooth Lapis
        BlockStateModelGenerator.BlockTexturePool smoothLapisPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.SMOOTH_LAPIS);
        smoothLapisPool.stairs(ModBlocks.SMOOTH_LAPIS_STAIRS);
        smoothLapisPool.slab(ModBlocks.SMOOTH_LAPIS_SLAB);
        smoothLapisPool.wall(ModBlocks.SMOOTH_LAPIS_WALL);

        //Polished Cobblestone
        BlockStateModelGenerator.BlockTexturePool polishedCobblePool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.POLISHED_COBBLESTONE);
        polishedCobblePool.stairs(ModBlocks.POLISHED_COBBLESTONE_STAIRS);
        polishedCobblePool.slab(ModBlocks.POLISHED_COBBLESTONE_SLAB);
        polishedCobblePool.wall(ModBlocks.POLISHED_COBBLESTONE_WALL);

        //Compression Blocks
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GUNPOWDER_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SUGAR_BLOCK);

        BlockStateModelGenerator.BlockTexturePool thatchPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.THATCH);
        thatchPool.stairs(ModBlocks.THATCH_STAIRS);
        thatchPool.slab(ModBlocks.THATCH_SLAB);
        thatchPool.wall(ModBlocks.THATCH_WALL);

        //Metal Decoration Blocks
        BlockStateModelGenerator.BlockTexturePool ironBrickPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.IRON_BRICKS);
        ironBrickPool.stairs(ModBlocks.IRON_BRICK_STAIRS);
        ironBrickPool.slab(ModBlocks.IRON_BRICK_SLAB);
        ironBrickPool.wall(ModBlocks.IRON_BRICK_WALL);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHISELED_IRON_BRICKS);

        BlockStateModelGenerator.BlockTexturePool goldBrickPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.GOLD_BRICKS);
        goldBrickPool.stairs(ModBlocks.GOLD_BRICK_STAIRS);
        goldBrickPool.slab(ModBlocks.GOLD_BRICK_SLAB);
        goldBrickPool.wall(ModBlocks.GOLD_BRICK_WALL);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHISELED_GOLD_BRICKS);

        BlockStateModelGenerator.BlockTexturePool emeraldBrickPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.EMERALD_BRICKS);
        emeraldBrickPool.stairs(ModBlocks.EMERALD_BRICK_STAIRS);
        emeraldBrickPool.slab(ModBlocks.EMERALD_BRICK_SLAB);
        emeraldBrickPool.wall(ModBlocks.EMERALD_BRICK_WALL);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHISELED_EMERALD_BRICKS);

        BlockStateModelGenerator.BlockTexturePool diamondBrickPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.DIAMOND_BRICKS);
        diamondBrickPool.stairs(ModBlocks.DIAMOND_BRICK_STAIRS);
        diamondBrickPool.slab(ModBlocks.DIAMOND_BRICK_SLAB);
        diamondBrickPool.wall(ModBlocks.DIAMOND_BRICK_WALL);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHISELED_DIAMOND_BRICKS);

        BlockStateModelGenerator.BlockTexturePool netheriteBrickPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.NETHERITE_BRICKS);
        netheriteBrickPool.stairs(ModBlocks.NETHERITE_BRICK_STAIRS);
        netheriteBrickPool.slab(ModBlocks.NETHERITE_BRICK_SLAB);
        netheriteBrickPool.wall(ModBlocks.NETHERITE_BRICK_WALL);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHISELED_NETHERITE_BRICKS);

        //Quartz Bricks
        BlockStateModelGenerator.BlockTexturePool quartzBrickPool = blockStateModelGenerator.registerCubeAllModelTexturePool(Blocks.QUARTZ_BRICKS);
        quartzBrickPool.stairs(ModBlocks.QUARTZ_BRICK_STAIRS);
        quartzBrickPool.slab(ModBlocks.QUARTZ_BRICK_SLAB);
        quartzBrickPool.wall(ModBlocks.QUARTZ_BRICK_WALL);

        //Snow and Ice related blocks
        BlockStateModelGenerator.BlockTexturePool packedSnowPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.PACKED_SNOW);
        packedSnowPool.stairs(ModBlocks.PACKED_SNOW_STAIRS);
        packedSnowPool.slab(ModBlocks.PACKED_SNOW_SLAB);
        packedSnowPool.wall(ModBlocks.PACKED_SNOW_WALL);

        BlockStateModelGenerator.BlockTexturePool packedIcePool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.CUT_PACKED_ICE);
        packedIcePool.stairs(ModBlocks.CUT_PACKED_ICE_STAIRS);
        packedIcePool.slab(ModBlocks.CUT_PACKED_ICE_SLAB);
        packedIcePool.wall(ModBlocks.CUT_PACKED_ICE_WALL);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHISELED_PACKED_ICE);

        BlockStateModelGenerator.BlockTexturePool blueIcePool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.CUT_BLUE_ICE);
        blueIcePool.stairs(ModBlocks.CUT_BLUE_ICE_STAIRS);
        blueIcePool.slab(ModBlocks.CUT_BLUE_ICE_SLAB);
        blueIcePool.wall(ModBlocks.CUT_BLUE_ICE_WALL);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHISELED_BLUE_ICE);

        //Misc
        blockStateModelGenerator.registerGlassAndPane(ModBlocks.FRAMED_GLASS, ModBlocks.FRAMED_GLASS_PANE);
        blockStateModelGenerator.registerTorch(ModBlocks.GLOWSTICK, ModBlocks.WALL_GLOWSTICK);
        blockStateModelGenerator.registerAxisRotated(ModBlocks.STICK_BUNDLE, TexturedModel.END_FOR_TOP_CUBE_COLUMN, TexturedModel.END_FOR_TOP_CUBE_COLUMN_HORIZONTAL);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.BUTCHER_KNIFE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.RAW_CARBON_IRON, Models.GENERATED);
        itemModelGenerator.register(ModItems.STEEL_INGOT, Models.GENERATED);

        itemModelGenerator.register(ModItems.RAW_FLANK, Models.GENERATED);
        itemModelGenerator.register(ModItems.COOKED_FLANK, Models.GENERATED);
        itemModelGenerator.register(ModItems.RAW_HAUNCH, Models.GENERATED);
        itemModelGenerator.register(ModItems.COOKED_HAUNCH, Models.GENERATED);
        itemModelGenerator.register(ModItems.RAW_FISH, Models.GENERATED);
        itemModelGenerator.register(ModItems.COOKED_FISH, Models.GENERATED);

        itemModelGenerator.register(ModItems.RAW_CRAB_MARROW, Models.GENERATED);
        itemModelGenerator.register(ModItems.COOKED_CRAB_MARROW, Models.GENERATED);
        itemModelGenerator.register(ModItems.CRAB_SPAWN_EGG, Models.GENERATED);

        itemModelGenerator.register(ModItems.GOLDEN_POTATO, Models.GENERATED);
        itemModelGenerator.register(ModItems.ECTOPLASM, Models.GENERATED);
    }
}
