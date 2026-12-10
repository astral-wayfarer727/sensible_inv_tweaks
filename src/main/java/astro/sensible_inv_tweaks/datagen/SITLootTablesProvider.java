package astro.sensible_inv_tweaks.datagen;

import astro.sensible_inv_tweaks.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Blocks;
import net.minecraft.item.Items;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.entry.LootPoolEntry;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class SITLootTablesProvider extends FabricBlockLootTableProvider {
    public SITLootTablesProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        addDrop(ModBlocks.BUNDLED_THATCH);
        addDrop(ModBlocks.THATCH);
        addDrop(ModBlocks.THATCH_STAIRS);
        addDrop(ModBlocks.THATCH_WALL);
        addDrop(ModBlocks.THATCH_SLAB, slabDrops(ModBlocks.THATCH_SLAB));

        addDrop(ModBlocks.STEEL_BLOCK);
        addDrop(ModBlocks.RAW_CARBON_IRON_BLOCK);
        addDrop(ModBlocks.STEEL_BARS);
        addDrop(ModBlocks.STEEL_DOOR, doorDrops(ModBlocks.STEEL_DOOR));
        addDrop(ModBlocks.STEEL_TRAPDOOR);
        addDrop(ModBlocks.STEEL_TILES);
        addDrop(ModBlocks.STEEL_TILE_STAIRS);
        addDrop(ModBlocks.STEEL_TILE_WALL);
        addDrop(ModBlocks.STEEL_TILE_SLAB, slabDrops(ModBlocks.STEEL_TILE_SLAB));

        addDrop(ModBlocks.LAPIS_BRICKS);
        addDrop(ModBlocks.CHISELED_LAPIS);
        addDrop(ModBlocks.LAPIS_BRICK_STAIRS);
        addDrop(ModBlocks.LAPIS_BRICK_WALL);
        addDrop(ModBlocks.LAPIS_BRICK_SLAB, slabDrops(ModBlocks.LAPIS_BRICK_SLAB));

        addDrop(ModBlocks.IRON_BRICKS);
        addDrop(ModBlocks.CHISELED_IRON_BRICKS);
        addDrop(ModBlocks.IRON_BRICK_STAIRS);
        addDrop(ModBlocks.IRON_BRICK_WALL);
        addDrop(ModBlocks.IRON_BRICK_SLAB, slabDrops(ModBlocks.IRON_BRICK_SLAB));

        addDrop(ModBlocks.GOLD_BRICKS);
        addDrop(ModBlocks.CHISELED_GOLD_BRICKS);
        addDrop(ModBlocks.GOLD_BRICK_STAIRS);
        addDrop(ModBlocks.GOLD_BRICK_WALL);
        addDrop(ModBlocks.GOLD_BRICK_SLAB, slabDrops(ModBlocks.GOLD_BRICK_SLAB));

        addDrop(ModBlocks.EMERALD_BRICKS);
        addDrop(ModBlocks.CHISELED_EMERALD_BRICKS);
        addDrop(ModBlocks.EMERALD_BRICK_STAIRS);
        addDrop(ModBlocks.EMERALD_BRICK_WALL);
        addDrop(ModBlocks.EMERALD_BRICK_SLAB, slabDrops(ModBlocks.EMERALD_BRICK_SLAB));

        addDrop(ModBlocks.DIAMOND_BRICKS);
        addDrop(ModBlocks.CHISELED_DIAMOND_BRICKS);
        addDrop(ModBlocks.DIAMOND_BRICK_STAIRS);
        addDrop(ModBlocks.DIAMOND_BRICK_WALL);
        addDrop(ModBlocks.DIAMOND_BRICK_SLAB, slabDrops(ModBlocks.DIAMOND_BRICK_SLAB));

        addDrop(ModBlocks.NETHERITE_BRICKS);
        addDrop(ModBlocks.CHISELED_NETHERITE_BRICKS);
        addDrop(ModBlocks.NETHERITE_BRICK_STAIRS);
        addDrop(ModBlocks.NETHERITE_BRICK_WALL);
        addDrop(ModBlocks.NETHERITE_BRICK_SLAB, slabDrops(ModBlocks.NETHERITE_BRICK_SLAB));

        addDrop(ModBlocks.QUARTZ_BRICK_STAIRS);
        addDrop(ModBlocks.QUARTZ_BRICK_WALL);
        addDrop(ModBlocks.QUARTZ_BRICK_SLAB, slabDrops(ModBlocks.QUARTZ_BRICK_SLAB));

        addDrop(ModBlocks.POLISHED_COBBLESTONE);
        addDrop(ModBlocks.POLISHED_COBBLESTONE_STAIRS);
        addDrop(ModBlocks.POLISHED_COBBLESTONE_WALL);
        addDrop(ModBlocks.POLISHED_COBBLESTONE_SLAB, slabDrops(ModBlocks.POLISHED_COBBLESTONE_SLAB));

        addDrop(ModBlocks.STICK_BUNDLE);
        addDrop(ModBlocks.FRAMED_GLASS);
        addDrop(ModBlocks.FRAMED_GLASS_PANE);
        addDrop(ModBlocks.GLOWSTICK);
        addDrop(ModBlocks.WALL_GLOWSTICK, drops(ModBlocks.GLOWSTICK));

        addDrop(ModBlocks.WHEAT_SEED_SACK);
        addDrop(ModBlocks.APPLE_SACK);
        addDrop(ModBlocks.CARROT_SACK);
        addDrop(ModBlocks.MELON_SEED_SACK);
        addDrop(ModBlocks.POTATO_SACK);
        addDrop(ModBlocks.PUMPKIN_SEED_SACK);

        addDrop(ModBlocks.PACKED_SNOW);
        addDrop(ModBlocks.PACKED_SNOW_STAIRS);
        addDrop(ModBlocks.PACKED_SNOW_SLAB, slabDrops(ModBlocks.PACKED_SNOW_SLAB));
        addDrop(ModBlocks.PACKED_SNOW_WALL);
        addDrop(ModBlocks.CUT_PACKED_ICE);
        addDrop(ModBlocks.CUT_PACKED_ICE_STAIRS);
        addDrop(ModBlocks.CUT_PACKED_ICE_SLAB, slabDrops(ModBlocks.CUT_PACKED_ICE_SLAB));
        addDrop(ModBlocks.CUT_PACKED_ICE_WALL);
        addDrop(ModBlocks.CHISELED_PACKED_ICE);
        addDrop(ModBlocks.CUT_BLUE_ICE);
        addDrop(ModBlocks.CUT_BLUE_ICE_STAIRS);
        addDrop(ModBlocks.CUT_BLUE_ICE_SLAB, slabDrops(ModBlocks.CUT_BLUE_ICE_SLAB));
        addDrop(ModBlocks.CUT_BLUE_ICE_WALL);
        addDrop(ModBlocks.CHISELED_BLUE_ICE);
    }
}
