package com.dreadit;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import java.util.ArrayList;
import java.util.List;

public class MorphManager {
    public static class MorphDef {
        public final Item baseItem;
        public final Item variant;
        public final int baseCost;
        public final int variantYield;

        public MorphDef(Item baseItem, Item variant, int baseCost, int variantYield) {
            this.baseItem = baseItem;
            this.variant = variant;
            this.baseCost = baseCost;
            this.variantYield = variantYield;
        }
    }

    public static int calculateCost(Item heldItem, Item targetItem) {
        if (heldItem == targetItem) return 1;

        Item boss = getBaseBlock(heldItem);
        MorphDef heldDef = getDef(boss, heldItem);
        MorphDef targetDef = getDef(boss, targetItem);

        if (heldItem == boss && targetDef != null) {
            return (int) Math.ceil((double) targetDef.baseCost / targetDef.variantYield);
        }

        if (targetItem == boss && heldDef != null) {
            return (int) Math.ceil((double) heldDef.variantYield / heldDef.baseCost);
        }

        if (heldDef != null && targetDef != null) {
            double heldValueInBosses = (double) heldDef.baseCost / heldDef.variantYield;
            double targetCostInBosses = (double) targetDef.baseCost / targetDef.variantYield;
            return (int) Math.ceil(targetCostInBosses / heldValueInBosses);
        }

        return 999; // Fallback to prevent free items if definitions are missing
    }

    public static final List<MorphDef> RECIPES = new ArrayList<>();

    static {
        // === WOOD FAMILIES ===
        registerWoodFamily(Items.OAK_PLANKS, Items.OAK_STAIRS, Items.OAK_SLAB, Items.OAK_FENCE, Items.OAK_FENCE_GATE, Items.OAK_DOOR, Items.OAK_TRAPDOOR, Items.OAK_SIGN, Items.OAK_HANGING_SIGN, Items.OAK_BUTTON, Items.OAK_PRESSURE_PLATE);
        registerWoodFamily(Items.SPRUCE_PLANKS, Items.SPRUCE_STAIRS, Items.SPRUCE_SLAB, Items.SPRUCE_FENCE, Items.SPRUCE_FENCE_GATE, Items.SPRUCE_DOOR, Items.SPRUCE_TRAPDOOR, Items.SPRUCE_SIGN, Items.SPRUCE_HANGING_SIGN, Items.SPRUCE_BUTTON, Items.SPRUCE_PRESSURE_PLATE);
        registerWoodFamily(Items.BIRCH_PLANKS, Items.BIRCH_STAIRS, Items.BIRCH_SLAB, Items.BIRCH_FENCE, Items.BIRCH_FENCE_GATE, Items.BIRCH_DOOR, Items.BIRCH_TRAPDOOR, Items.BIRCH_SIGN, Items.BIRCH_HANGING_SIGN, Items.BIRCH_BUTTON, Items.BIRCH_PRESSURE_PLATE);
        registerWoodFamily(Items.JUNGLE_PLANKS, Items.JUNGLE_STAIRS, Items.JUNGLE_SLAB, Items.JUNGLE_FENCE, Items.JUNGLE_FENCE_GATE, Items.JUNGLE_DOOR, Items.JUNGLE_TRAPDOOR, Items.JUNGLE_SIGN, Items.JUNGLE_HANGING_SIGN, Items.JUNGLE_BUTTON, Items.JUNGLE_PRESSURE_PLATE);
        registerWoodFamily(Items.ACACIA_PLANKS, Items.ACACIA_STAIRS, Items.ACACIA_SLAB, Items.ACACIA_FENCE, Items.ACACIA_FENCE_GATE, Items.ACACIA_DOOR, Items.ACACIA_TRAPDOOR, Items.ACACIA_SIGN, Items.ACACIA_HANGING_SIGN, Items.ACACIA_BUTTON, Items.ACACIA_PRESSURE_PLATE);
        registerWoodFamily(Items.DARK_OAK_PLANKS, Items.DARK_OAK_STAIRS, Items.DARK_OAK_SLAB, Items.DARK_OAK_FENCE, Items.DARK_OAK_FENCE_GATE, Items.DARK_OAK_DOOR, Items.DARK_OAK_TRAPDOOR, Items.DARK_OAK_SIGN, Items.DARK_OAK_HANGING_SIGN, Items.DARK_OAK_BUTTON, Items.DARK_OAK_PRESSURE_PLATE);
        registerWoodFamily(Items.MANGROVE_PLANKS, Items.MANGROVE_STAIRS, Items.MANGROVE_SLAB, Items.MANGROVE_FENCE, Items.MANGROVE_FENCE_GATE, Items.MANGROVE_DOOR, Items.MANGROVE_TRAPDOOR, Items.MANGROVE_SIGN, Items.MANGROVE_HANGING_SIGN, Items.MANGROVE_BUTTON, Items.MANGROVE_PRESSURE_PLATE);
        registerWoodFamily(Items.CHERRY_PLANKS, Items.CHERRY_STAIRS, Items.CHERRY_SLAB, Items.CHERRY_FENCE, Items.CHERRY_FENCE_GATE, Items.CHERRY_DOOR, Items.CHERRY_TRAPDOOR, Items.CHERRY_SIGN, Items.CHERRY_HANGING_SIGN, Items.CHERRY_BUTTON, Items.CHERRY_PRESSURE_PLATE);
        registerWoodFamily(Items.CRIMSON_PLANKS, Items.CRIMSON_STAIRS, Items.CRIMSON_SLAB, Items.CRIMSON_FENCE, Items.CRIMSON_FENCE_GATE, Items.CRIMSON_DOOR, Items.CRIMSON_TRAPDOOR, Items.CRIMSON_SIGN, Items.CRIMSON_HANGING_SIGN, Items.CRIMSON_BUTTON, Items.CRIMSON_PRESSURE_PLATE);
        registerWoodFamily(Items.WARPED_PLANKS, Items.WARPED_STAIRS, Items.WARPED_SLAB, Items.WARPED_FENCE, Items.WARPED_FENCE_GATE, Items.WARPED_DOOR, Items.WARPED_TRAPDOOR, Items.WARPED_SIGN, Items.WARPED_HANGING_SIGN, Items.WARPED_BUTTON, Items.WARPED_PRESSURE_PLATE);
        registerWoodFamily(Items.BAMBOO_PLANKS, Items.BAMBOO_STAIRS, Items.BAMBOO_SLAB, Items.BAMBOO_FENCE, Items.BAMBOO_FENCE_GATE, Items.BAMBOO_DOOR, Items.BAMBOO_TRAPDOOR, Items.BAMBOO_SIGN, Items.BAMBOO_HANGING_SIGN, Items.BAMBOO_BUTTON, Items.BAMBOO_PRESSURE_PLATE);
        registerWoodFamily(Items.PALE_OAK_PLANKS, Items.PALE_OAK_STAIRS, Items.PALE_OAK_SLAB, Items.PALE_OAK_FENCE, Items.PALE_OAK_FENCE_GATE, Items.PALE_OAK_DOOR, Items.PALE_OAK_TRAPDOOR, Items.PALE_OAK_SIGN, Items.PALE_OAK_HANGING_SIGN, Items.PALE_OAK_BUTTON, Items.PALE_OAK_PRESSURE_PLATE);
        registerWoodFamily(Items.POPLAR_PLANKS, Items.POPLAR_STAIRS, Items.POPLAR_SLAB, Items.POPLAR_FENCE, Items.POPLAR_FENCE_GATE, Items.POPLAR_DOOR, Items.POPLAR_TRAPDOOR, Items.POPLAR_SIGN, Items.POPLAR_HANGING_SIGN, Items.POPLAR_BUTTON, Items.POPLAR_PRESSURE_PLATE);

        //LOG FAMILIES
        registerLogFamily(Items.OAK_PLANKS, Items.OAK_LOG, Items.OAK_WOOD, Items.STRIPPED_OAK_LOG, Items.STRIPPED_OAK_WOOD, Items.OAK_SHELF);
        registerLogFamily(Items.SPRUCE_PLANKS, Items.SPRUCE_LOG, Items.SPRUCE_WOOD, Items.STRIPPED_SPRUCE_LOG, Items.STRIPPED_SPRUCE_WOOD, Items.SPRUCE_SHELF);
        registerLogFamily(Items.BIRCH_PLANKS, Items.BIRCH_LOG, Items.BIRCH_WOOD, Items.STRIPPED_BIRCH_LOG, Items.STRIPPED_BIRCH_WOOD, Items.BIRCH_SHELF);
        registerLogFamily(Items.JUNGLE_PLANKS, Items.JUNGLE_LOG, Items.JUNGLE_WOOD, Items.STRIPPED_JUNGLE_LOG, Items.STRIPPED_JUNGLE_WOOD, Items.JUNGLE_SHELF);
        registerLogFamily(Items.ACACIA_PLANKS, Items.ACACIA_LOG, Items.ACACIA_WOOD, Items.STRIPPED_ACACIA_LOG, Items.STRIPPED_ACACIA_WOOD, Items.ACACIA_SHELF);
        registerLogFamily(Items.DARK_OAK_PLANKS, Items.DARK_OAK_LOG, Items.DARK_OAK_WOOD, Items.STRIPPED_DARK_OAK_LOG, Items.STRIPPED_DARK_OAK_WOOD, Items.DARK_OAK_SHELF);
        registerLogFamily(Items.MANGROVE_PLANKS, Items.MANGROVE_LOG, Items.MANGROVE_WOOD, Items.STRIPPED_MANGROVE_LOG, Items.STRIPPED_MANGROVE_WOOD, Items.MANGROVE_SHELF);
        registerLogFamily(Items.CHERRY_PLANKS, Items.CHERRY_LOG, Items.CHERRY_WOOD, Items.STRIPPED_CHERRY_LOG, Items.STRIPPED_CHERRY_WOOD, Items.CHERRY_SHELF);
        registerLogFamily(Items.CRIMSON_PLANKS, Items.CRIMSON_STEM, Items.CRIMSON_HYPHAE, Items.STRIPPED_CRIMSON_STEM, Items.STRIPPED_CRIMSON_HYPHAE, Items.CRIMSON_SHELF);
        registerLogFamily(Items.WARPED_PLANKS, Items.WARPED_STEM, Items.WARPED_HYPHAE, Items.STRIPPED_WARPED_STEM, Items.STRIPPED_WARPED_HYPHAE, Items.WARPED_SHELF);
        registerLogFamily(Items.PALE_OAK_PLANKS, Items.PALE_OAK_LOG, Items.PALE_OAK_WOOD, Items.STRIPPED_PALE_OAK_LOG, Items.STRIPPED_PALE_OAK_WOOD, Items.PALE_OAK_SHELF);
        registerLogFamily(Items.POPLAR_PLANKS, Items.POPLAR_LOG, Items.POPLAR_WOOD, Items.STRIPPED_POPLAR_LOG, Items.STRIPPED_POPLAR_WOOD, Items.POPLAR_SHELF);

        addRecipe(Items.OAK_PLANKS, Items.CHISELED_BOOKSHELF, 7, 1);
        addRecipe(Items.OAK_PLANKS, Items.LADDER, 1,1);

        // Bamboo math
        addRecipe(Items.BAMBOO_PLANKS, Items.BAMBOO_BLOCK, 2, 1);
        addRecipe(Items.BAMBOO_PLANKS, Items.STRIPPED_BAMBOO_BLOCK, 2, 1);
        addRecipe(Items.BAMBOO_PLANKS, Items.BAMBOO_SHELF, 2, 1);

        // === MAJOR STONE FAMILIES ===
        registerStoneFamily(Items.STONE, Items.STONE_STAIRS, Items.STONE_SLAB, null);
        addRecipe(Items.STONE, Items.STONE_BUTTON, 1, 1);
        addRecipe(Items.STONE, Items.STONE_PRESSURE_PLATE, 2, 1);

        // Stone Brick Variants (Now mapped to STONE)
        addRecipe(Items.STONE, Items.STONE_BRICKS, 1, 1);
        registerStoneFamily(Items.STONE, Items.STONE_BRICK_STAIRS, Items.STONE_BRICK_SLAB, Items.STONE_BRICK_WALL);
        addRecipe(Items.STONE, Items.CHISELED_STONE_BRICKS, 1, 1);

        // === SMOOTH STONE FAMILY ===
        addRecipe(Items.SMOOTH_STONE, Items.SMOOTH_STONE_SLAB, 1, 2);


        registerStoneFamily(Items.COBBLESTONE, Items.COBBLESTONE_STAIRS, Items.COBBLESTONE_SLAB, Items.COBBLESTONE_WALL);
        registerStoneFamily(Items.MOSSY_COBBLESTONE, Items.MOSSY_COBBLESTONE_STAIRS, Items.MOSSY_COBBLESTONE_SLAB, Items.MOSSY_COBBLESTONE_WALL);
        registerStoneFamily(Items.MOSSY_STONE_BRICKS, Items.MOSSY_STONE_BRICK_STAIRS, Items.MOSSY_STONE_BRICK_SLAB, Items.MOSSY_STONE_BRICK_WALL);

        // === MEGA DEEPSLATE FAMILY ===
        registerStoneFamily(Items.COBBLED_DEEPSLATE, Items.COBBLED_DEEPSLATE_STAIRS, Items.COBBLED_DEEPSLATE_SLAB, Items.COBBLED_DEEPSLATE_WALL);
        addRecipe(Items.COBBLED_DEEPSLATE, Items.DEEPSLATE, 1, 1);
        addRecipe(Items.COBBLED_DEEPSLATE, Items.POLISHED_DEEPSLATE, 1, 1);
        registerStoneFamily(Items.COBBLED_DEEPSLATE, Items.POLISHED_DEEPSLATE_STAIRS, Items.POLISHED_DEEPSLATE_SLAB, Items.POLISHED_DEEPSLATE_WALL);
        addRecipe(Items.COBBLED_DEEPSLATE, Items.DEEPSLATE_BRICKS, 1, 1);
        registerStoneFamily(Items.COBBLED_DEEPSLATE, Items.DEEPSLATE_BRICK_STAIRS, Items.DEEPSLATE_BRICK_SLAB, Items.DEEPSLATE_BRICK_WALL);
        addRecipe(Items.COBBLED_DEEPSLATE, Items.DEEPSLATE_TILES, 1, 1);
        registerStoneFamily(Items.COBBLED_DEEPSLATE, Items.DEEPSLATE_TILE_STAIRS, Items.DEEPSLATE_TILE_SLAB, Items.DEEPSLATE_TILE_WALL);
        addRecipe(Items.COBBLED_DEEPSLATE, Items.CHISELED_DEEPSLATE, 1, 1);

        // === MEGA BLACKSTONE FAMILY ===
        registerStoneFamily(Items.BLACKSTONE, Items.BLACKSTONE_STAIRS, Items.BLACKSTONE_SLAB, Items.BLACKSTONE_WALL);
        addRecipe(Items.BLACKSTONE, Items.POLISHED_BLACKSTONE, 1, 1);
        registerStoneFamily(Items.BLACKSTONE, Items.POLISHED_BLACKSTONE_STAIRS, Items.POLISHED_BLACKSTONE_SLAB, Items.POLISHED_BLACKSTONE_WALL);
        addRecipe(Items.BLACKSTONE, Items.POLISHED_BLACKSTONE_BUTTON, 1, 1);
        addRecipe(Items.BLACKSTONE, Items.POLISHED_BLACKSTONE_PRESSURE_PLATE, 2, 1);
        addRecipe(Items.BLACKSTONE, Items.CHISELED_POLISHED_BLACKSTONE, 1, 1);
        addRecipe(Items.BLACKSTONE, Items.POLISHED_BLACKSTONE_BRICKS, 1, 1);
        registerStoneFamily(Items.BLACKSTONE, Items.POLISHED_BLACKSTONE_BRICK_STAIRS, Items.POLISHED_BLACKSTONE_BRICK_SLAB, Items.POLISHED_BLACKSTONE_BRICK_WALL);

        // === MEGA TUFF FAMILY ===
        registerStoneFamily(Items.TUFF, Items.TUFF_STAIRS, Items.TUFF_SLAB, Items.TUFF_WALL);
        addRecipe(Items.TUFF, Items.CHISELED_TUFF, 1, 1);
        addRecipe(Items.TUFF, Items.POLISHED_TUFF, 1, 1);
        registerStoneFamily(Items.TUFF, Items.POLISHED_TUFF_STAIRS, Items.POLISHED_TUFF_SLAB, Items.POLISHED_TUFF_WALL);
        addRecipe(Items.TUFF, Items.TUFF_BRICKS, 1, 1);
        registerStoneFamily(Items.TUFF, Items.TUFF_BRICK_STAIRS, Items.TUFF_BRICK_SLAB, Items.TUFF_BRICK_WALL);
        addRecipe(Items.TUFF, Items.CHISELED_TUFF_BRICKS, 1, 1);

        // === MEGA CALCITE FAMILY ===
        registerStoneFamily(Items.CALCITE, Items.CALCITE_STAIRS, Items.CALCITE_SLAB, Items.CALCITE_WALL);
        addRecipe(Items.CALCITE, Items.CALCITE_PILLAR, 1, 1);
        addRecipe(Items.CALCITE, Items.POLISHED_CALCITE, 1, 1);
        registerStoneFamily(Items.CALCITE, Items.POLISHED_CALCITE_STAIRS, Items.POLISHED_CALCITE_SLAB, Items.POLISHED_CALCITE_WALL);
        addRecipe(Items.CALCITE, Items.POLISHED_CALCITE_BRICKS, 1, 1);
        registerStoneFamily(Items.CALCITE, Items.POLISHED_CALCITE_BRICK_STAIRS, Items.POLISHED_CALCITE_BRICK_SLAB, Items.POLISHED_CALCITE_BRICK_WALL);

        // === SANDSTONE ===
        registerStoneFamily(Items.SANDSTONE, Items.SANDSTONE_STAIRS, Items.SANDSTONE_SLAB, Items.SANDSTONE_WALL);
        addRecipe(Items.SANDSTONE, Items.SAND, 1, 4);
        addRecipe(Items.SANDSTONE, Items.CUT_SANDSTONE, 1, 1);
        addRecipe(Items.SANDSTONE, Items.CHISELED_SANDSTONE, 1, 1);
        addRecipe(Items.SANDSTONE, Items.CUT_STANDSTONE_SLAB, 1, 2);

        // === SMOOTH SANDSTONE FAMILY ===
        registerStoneFamily(Items.SMOOTH_SANDSTONE, Items.SMOOTH_SANDSTONE_STAIRS, Items.SMOOTH_SANDSTONE_SLAB, null);

        // === RED SANDSTONE ===
        registerStoneFamily(Items.RED_SANDSTONE, Items.RED_SANDSTONE_STAIRS, Items.RED_SANDSTONE_SLAB, Items.RED_SANDSTONE_WALL);
        addRecipe(Items.RED_SANDSTONE, Items.RED_SAND, 1, 4);
        addRecipe(Items.RED_SANDSTONE, Items.CUT_RED_SANDSTONE, 1, 1);
        addRecipe(Items.RED_SANDSTONE, Items.CUT_RED_SANDSTONE_SLAB, 1, 2);
        addRecipe(Items.RED_SANDSTONE, Items.CHISELED_RED_SANDSTONE, 1, 1);

        // === SMOOTH RED SANDSTONE FAMILY ===
        registerStoneFamily(Items.SMOOTH_RED_SANDSTONE, Items.SMOOTH_RED_SANDSTONE_STAIRS, Items.SMOOTH_RED_SANDSTONE_SLAB, null);

        // === QUARTZ ===
        registerStoneFamily(Items.QUARTZ_BLOCK, Items.QUARTZ_STAIRS, Items.QUARTZ_SLAB, null);
        addRecipe(Items.QUARTZ_BLOCK, Items.QUARTZ, 1, 4);
        addRecipe(Items.QUARTZ_BLOCK, Items.CHISELED_QUARTZ_BLOCK, 1, 1);
        addRecipe(Items.QUARTZ_BLOCK, Items.QUARTZ_BRICKS, 1, 1);
        addRecipe(Items.QUARTZ_BLOCK, Items.QUARTZ_PILLAR, 1, 1);

        // === SMOOTH QUARTZ FAMILY ===
        registerStoneFamily(Items.SMOOTH_QUARTZ, Items.SMOOTH_QUARTZ_STAIRS, Items.SMOOTH_QUARTZ_SLAB, null);

        // === RESIN ===
        addRecipe(Items.RESIN_BLOCK, Items.RESIN_CLUMP, 1, 9); // 9 Clumps = 1 Block

        // === SMELTED RESIN BRICKS ===
        registerStoneFamily(Items.RESIN_BRICKS, Items.RESIN_BRICK_STAIRS, Items.RESIN_BRICK_SLAB, Items.RESIN_BRICK_WALL);
        addRecipe(Items.RESIN_BRICKS, Items.CHISELED_RESIN_BRICKS, 1, 1);
        addRecipe(Items.RESIN_BRICKS, Items.RESIN_BRICK, 1, 4);

        // === IGNEOUS MEGA FAMILIES ===
        registerStoneFamily(Items.GRANITE, Items.GRANITE_STAIRS, Items.GRANITE_SLAB, Items.GRANITE_WALL);
        addRecipe(Items.GRANITE, Items.POLISHED_GRANITE, 1, 1);
        registerStoneFamily(Items.GRANITE, Items.POLISHED_GRANITE_STAIRS, Items.POLISHED_GRANITE_SLAB, null);

        registerStoneFamily(Items.DIORITE, Items.DIORITE_STAIRS, Items.DIORITE_SLAB, Items.DIORITE_WALL);
        addRecipe(Items.DIORITE, Items.POLISHED_DIORITE, 1, 1);
        registerStoneFamily(Items.DIORITE, Items.POLISHED_DIORITE_STAIRS, Items.POLISHED_DIORITE_SLAB, null);

        registerStoneFamily(Items.ANDESITE, Items.ANDESITE_STAIRS, Items.ANDESITE_SLAB, Items.ANDESITE_WALL);
        addRecipe(Items.ANDESITE, Items.POLISHED_ANDESITE, 1, 1);
        registerStoneFamily(Items.ANDESITE, Items.POLISHED_ANDESITE_STAIRS, Items.POLISHED_ANDESITE_SLAB, null);

        // === CHAOS CUBED MEGA FAMILIES ===
        registerStoneFamily(Items.CINNABAR, Items.CINNABAR_STAIRS, Items.CINNABAR_SLAB, Items.CINNABAR_WALL);
        addRecipe(Items.CINNABAR, Items.POLISHED_CINNABAR, 1, 1);
        registerStoneFamily(Items.CINNABAR, Items.POLISHED_CINNABAR_STAIRS, Items.POLISHED_CINNABAR_SLAB, Items.POLISHED_CINNABAR_WALL);
        addRecipe(Items.CINNABAR, Items.CINNABAR_BRICKS, 1, 1);
        registerStoneFamily(Items.CINNABAR, Items.CINNABAR_BRICK_STAIRS, Items.CINNABAR_BRICK_SLAB, Items.CINNABAR_BRICK_WALL);
        addRecipe(Items.CINNABAR, Items.CHISELED_CINNABAR, 1, 1);

        registerStoneFamily(Items.SULFUR, Items.SULFUR_STAIRS, Items.SULFUR_SLAB, Items.SULFUR_WALL);
        addRecipe(Items.SULFUR, Items.POLISHED_SULFUR, 1, 1);
        registerStoneFamily(Items.SULFUR, Items.POLISHED_SULFUR_STAIRS, Items.POLISHED_SULFUR_SLAB, Items.POLISHED_SULFUR_WALL);
        addRecipe(Items.SULFUR, Items.SULFUR_BRICKS, 1, 1);
        registerStoneFamily(Items.SULFUR, Items.SULFUR_BRICK_STAIRS, Items.SULFUR_BRICK_SLAB, Items.SULFUR_BRICK_WALL);
        addRecipe(Items.SULFUR, Items.CHISELED_SULFUR, 1, 1);

        // === PRISMARINE & OCEAN ===
        addRecipe(Items.PRISMARINE_SHARD, Items.PRISMARINE, 4, 1);
        addRecipe(Items.PRISMARINE_SHARD, Items.PRISMARINE_STAIRS, 4, 1);
        addRecipe(Items.PRISMARINE_SHARD, Items.PRISMARINE_SLAB, 2, 1);
        addRecipe(Items.PRISMARINE_SHARD, Items.PRISMARINE_WALL, 4, 1);
        addRecipe(Items.PRISMARINE_SHARD, Items.PRISMARINE_BRICKS, 9, 1);
        addRecipe(Items.PRISMARINE_SHARD, Items.PRISMARINE_BRICK_STAIRS, 9, 1);
        addRecipe(Items.PRISMARINE_SHARD, Items.PRISMARINE_BRICK_SLAB, 9, 2);
        registerStoneFamily(Items.DARK_PRISMARINE, Items.DARK_PRISMARINE_STAIRS, Items.DARK_PRISMARINE_SLAB, null);

        // === NETHER & END ===
        registerStoneFamily(Items.NETHER_BRICKS, Items.NETHER_BRICK_STAIRS, Items.NETHER_BRICK_SLAB, Items.NETHER_BRICK_WALL);
        addRecipe(Items.NETHER_BRICKS, Items.NETHER_BRICK_FENCE, 1, 1);
        addRecipe(Items.NETHER_BRICKS, Items.CHISELED_NETHER_BRICKS, 1, 1);
        addRecipe(Items.BASALT, Items.POLISHED_BASALT, 1, 1);
        addRecipe(Items.BASALT, Items.SMOOTH_BASALT, 1, 1);

        registerStoneFamily(Items.RED_NETHER_BRICKS, Items.RED_NETHER_BRICK_STAIRS, Items.RED_NETHER_BRICK_SLAB, Items.RED_NETHER_BRICK_WALL);
        registerStoneFamily(Items.END_STONE, Items.END_STONE_BRICK_STAIRS, Items.END_STONE_BRICK_SLAB, Items.END_STONE_BRICK_WALL);
        addRecipe(Items.END_STONE, Items.END_STONE_BRICKS, 1, 1);
        registerStoneFamily(Items.PURPUR_BLOCK, Items.PURPUR_STAIRS, Items.PURPUR_SLAB, null);
        addRecipe(Items.PURPUR_BLOCK, Items.PURPUR_PILLAR, 1, 1);

        // === Mud, Bamboo===
        addRecipe(Items.BAMBOO_PLANKS, Items.BAMBOO_MOSAIC, 1, 1);
        addRecipe(Items.BAMBOO_PLANKS, Items.BAMBOO_MOSAIC_STAIRS, 1, 1);
        addRecipe(Items.BAMBOO_PLANKS, Items.BAMBOO_MOSAIC_SLAB, 1, 2);
        registerStoneFamily(Items.MUD_BRICKS, Items.MUD_BRICK_STAIRS, Items.MUD_BRICK_SLAB, Items.MUD_BRICK_WALL);
        addRecipe(Items.MUD, Items.DIRT, 1, 1);

        // === GOLD MEGA FAMILY ===
        addRecipe(Items.GOLD_INGOT, Items.GOLD_BLOCK, 9, 1); // 9 Ingots = 1 Block
        addRecipe(Items.GOLD_INGOT, Items.GOLD_NUGGET, 1, 9);
        addRecipe(Items.GOLD_INGOT, Items.LIGHT_WEIGHTED_PRESSURE_PLATE, 2, 1);

        // === 1. UNWAXED COPPER ITEMS (INGOT BOSS) ===
        Item copperIngot = Items.COPPER_INGOT;

        registerCopperItems(copperIngot, Items.COPPER_DOOR.weathering().unaffected(), Items.COPPER_TRAPDOOR.weathering().unaffected(), Items.COPPER_BARS.weathering().unaffected(), Items.COPPER_CHAIN.weathering().unaffected(), Items.LIGHTNING_ROD.weathering().unaffected());
        registerCopperItems(copperIngot, Items.COPPER_DOOR.weathering().exposed(), Items.COPPER_TRAPDOOR.weathering().exposed(), Items.COPPER_BARS.weathering().exposed(), Items.COPPER_CHAIN.weathering().exposed(), Items.LIGHTNING_ROD.weathering().exposed());
        registerCopperItems(copperIngot, Items.COPPER_DOOR.weathering().weathered(), Items.COPPER_TRAPDOOR.weathering().weathered(), Items.COPPER_BARS.weathering().weathered(), Items.COPPER_CHAIN.weathering().weathered(), Items.LIGHTNING_ROD.weathering().weathered());
        registerCopperItems(copperIngot, Items.COPPER_DOOR.weathering().oxidized(), Items.COPPER_TRAPDOOR.weathering().oxidized(), Items.COPPER_BARS.weathering().oxidized(), Items.COPPER_CHAIN.weathering().oxidized(), Items.LIGHTNING_ROD.weathering().oxidized());

        // === 2. UNWAXED COPPER BLOCKS (BLOCK BOSS) ===
        Item unwaxedBlockBoss = Items.COPPER_BLOCK.weathering().unaffected();

        registerCopperBlocks(unwaxedBlockBoss, Items.COPPER_BLOCK.weathering().unaffected(), Items.CUT_COPPER.weathering().unaffected(), Items.CHISELED_COPPER.weathering().unaffected(), Items.COPPER_GRATE.weathering().unaffected(), Items.CUT_COPPER_STAIRS.weathering().unaffected(), Items.CUT_COPPER_SLAB.weathering().unaffected());
        registerCopperBlocks(unwaxedBlockBoss, Items.COPPER_BLOCK.weathering().exposed(), Items.CUT_COPPER.weathering().exposed(), Items.CHISELED_COPPER.weathering().exposed(), Items.COPPER_GRATE.weathering().exposed(), Items.CUT_COPPER_STAIRS.weathering().exposed(), Items.CUT_COPPER_SLAB.weathering().exposed());
        registerCopperBlocks(unwaxedBlockBoss, Items.COPPER_BLOCK.weathering().weathered(), Items.CUT_COPPER.weathering().weathered(), Items.CHISELED_COPPER.weathering().weathered(), Items.COPPER_GRATE.weathering().weathered(), Items.CUT_COPPER_STAIRS.weathering().weathered(), Items.CUT_COPPER_SLAB.weathering().weathered());
        registerCopperBlocks(unwaxedBlockBoss, Items.COPPER_BLOCK.weathering().oxidized(), Items.CUT_COPPER.weathering().oxidized(), Items.CHISELED_COPPER.weathering().oxidized(), Items.COPPER_GRATE.weathering().oxidized(), Items.CUT_COPPER_STAIRS.weathering().oxidized(), Items.CUT_COPPER_SLAB.weathering().oxidized());

        // === 3. WAXED COPPER BLOCKS (BLOCK BOSS) ===
        Item waxedBlockBoss = Items.COPPER_BLOCK.waxed().unaffected();

        registerCopperBlocks(waxedBlockBoss, Items.COPPER_BLOCK.waxed().unaffected(), Items.CUT_COPPER.waxed().unaffected(), Items.CHISELED_COPPER.waxed().unaffected(), Items.COPPER_GRATE.waxed().unaffected(), Items.CUT_COPPER_STAIRS.waxed().unaffected(), Items.CUT_COPPER_SLAB.waxed().unaffected());
        registerCopperBlocks(waxedBlockBoss, Items.COPPER_BLOCK.waxed().exposed(), Items.CUT_COPPER.waxed().exposed(), Items.CHISELED_COPPER.waxed().exposed(), Items.COPPER_GRATE.waxed().exposed(), Items.CUT_COPPER_STAIRS.waxed().exposed(), Items.CUT_COPPER_SLAB.waxed().exposed());
        registerCopperBlocks(waxedBlockBoss, Items.COPPER_BLOCK.waxed().weathered(), Items.CUT_COPPER.waxed().weathered(), Items.CHISELED_COPPER.waxed().weathered(), Items.COPPER_GRATE.waxed().weathered(), Items.CUT_COPPER_STAIRS.waxed().weathered(), Items.CUT_COPPER_SLAB.waxed().weathered());
        registerCopperBlocks(waxedBlockBoss, Items.COPPER_BLOCK.waxed().oxidized(), Items.CUT_COPPER.waxed().oxidized(), Items.CHISELED_COPPER.waxed().oxidized(), Items.COPPER_GRATE.waxed().oxidized(), Items.CUT_COPPER_STAIRS.waxed().oxidized(), Items.CUT_COPPER_SLAB.waxed().oxidized());

        // === COPPER BULB FAMILIES (Protects Blaze Rods) ===
        Item unwaxedBulbBoss = Items.COPPER_BULB.weathering().unaffected();
        addRecipe(unwaxedBulbBoss, Items.COPPER_BULB.weathering().exposed(), 1, 1);
        addRecipe(unwaxedBulbBoss, Items.COPPER_BULB.weathering().weathered(), 1, 1);
        addRecipe(unwaxedBulbBoss, Items.COPPER_BULB.weathering().oxidized(), 1, 1);

        Item waxedBulbBoss = Items.COPPER_BULB.waxed().unaffected();
        addRecipe(waxedBulbBoss, Items.COPPER_BULB.waxed().exposed(), 1, 1);
        addRecipe(waxedBulbBoss, Items.COPPER_BULB.waxed().weathered(), 1, 1);
        addRecipe(waxedBulbBoss, Items.COPPER_BULB.waxed().oxidized(), 1, 1);

        // === IRON MEGA FAMILY ===
        addRecipe(Items.IRON_INGOT, Items.IRON_BLOCK, 9, 1); // 9 Ingots = 1 Block
        registerMetalFamily(Items.IRON_INGOT, Items.IRON_DOOR, Items.IRON_TRAPDOOR);
        addRecipe(Items.IRON_INGOT, Items.IRON_BARS, 3, 8);
        addRecipe(Items.IRON_INGOT, Items.IRON_CHAIN, 1, 1); // Clean 1:1 ratio
        addRecipe(Items.IRON_INGOT, Items.HEAVY_WEIGHTED_PRESSURE_PLATE, 2, 1);
        addRecipe(Items.IRON_INGOT, Items.IRON_NUGGET, 1, 9);

// === WAXED COPPER DOORS & TRAPDOORS (Protects Honeycomb) ===
        Item waxedDoorBoss = Items.COPPER_DOOR.waxed().unaffected();
        addRecipe(waxedDoorBoss, Items.COPPER_DOOR.waxed().exposed(), 1, 1);
        addRecipe(waxedDoorBoss, Items.COPPER_DOOR.waxed().weathered(), 1, 1);
        addRecipe(waxedDoorBoss, Items.COPPER_DOOR.waxed().oxidized(), 1, 1);

        Item waxedTrapdoorBoss = Items.COPPER_TRAPDOOR.waxed().unaffected();
        addRecipe(waxedTrapdoorBoss, Items.COPPER_TRAPDOOR.waxed().exposed(), 1, 1);
        addRecipe(waxedTrapdoorBoss, Items.COPPER_TRAPDOOR.waxed().weathered(), 1, 1);
        addRecipe(waxedTrapdoorBoss, Items.COPPER_TRAPDOOR.waxed().oxidized(), 1, 1);

        // === ALL COLORS ===
        registerColorFamily(Items.WOOL.white(), Items.CARPET.white(), Items.CUSHION.white(), Items.WOOL_STAIRS.white(), Items.WOOL_SLAB.white(), Items.STAINED_GLASS.white(), Items.STAINED_GLASS_PANE.white());
        registerColorFamily(Items.WOOL.orange(), Items.CARPET.orange(), Items.CUSHION.orange(), Items.WOOL_STAIRS.orange(), Items.WOOL_SLAB.orange(), Items.STAINED_GLASS.orange(), Items.STAINED_GLASS_PANE.orange());
        registerColorFamily(Items.WOOL.magenta(), Items.CARPET.magenta(), Items.CUSHION.magenta(), Items.WOOL_STAIRS.magenta(), Items.WOOL_SLAB.magenta(), Items.STAINED_GLASS.magenta(), Items.STAINED_GLASS_PANE.magenta());
        registerColorFamily(Items.WOOL.lightBlue(), Items.CARPET.lightBlue(), Items.CUSHION.lightBlue(), Items.WOOL_STAIRS.lightBlue(), Items.WOOL_SLAB.lightBlue(), Items.STAINED_GLASS.lightBlue(), Items.STAINED_GLASS_PANE.lightBlue());
        registerColorFamily(Items.WOOL.yellow(), Items.CARPET.yellow(), Items.CUSHION.yellow(), Items.WOOL_STAIRS.yellow(), Items.WOOL_SLAB.yellow(), Items.STAINED_GLASS.yellow(), Items.STAINED_GLASS_PANE.yellow());
        registerColorFamily(Items.WOOL.lime(), Items.CARPET.lime(), Items.CUSHION.lime(), Items.WOOL_STAIRS.lime(), Items.WOOL_SLAB.lime(), Items.STAINED_GLASS.lime(), Items.STAINED_GLASS_PANE.lime());
        registerColorFamily(Items.WOOL.pink(), Items.CARPET.pink(), Items.CUSHION.pink(), Items.WOOL_STAIRS.pink(), Items.WOOL_SLAB.pink(), Items.STAINED_GLASS.pink(), Items.STAINED_GLASS_PANE.pink());
        registerColorFamily(Items.WOOL.gray(), Items.CARPET.gray(), Items.CUSHION.gray(), Items.WOOL_STAIRS.gray(), Items.WOOL_SLAB.gray(), Items.STAINED_GLASS.gray(), Items.STAINED_GLASS_PANE.gray());
        registerColorFamily(Items.WOOL.lightGray(), Items.CARPET.lightGray(), Items.CUSHION.lightGray(), Items.WOOL_STAIRS.lightGray(), Items.WOOL_SLAB.lightGray(), Items.STAINED_GLASS.lightGray(), Items.STAINED_GLASS_PANE.lightGray());
        registerColorFamily(Items.WOOL.cyan(), Items.CARPET.cyan(), Items.CUSHION.cyan(), Items.WOOL_STAIRS.cyan(), Items.WOOL_SLAB.cyan(), Items.STAINED_GLASS.cyan(), Items.STAINED_GLASS_PANE.cyan());
        registerColorFamily(Items.WOOL.purple(), Items.CARPET.purple(), Items.CUSHION.purple(), Items.WOOL_STAIRS.purple(), Items.WOOL_SLAB.purple(), Items.STAINED_GLASS.purple(), Items.STAINED_GLASS_PANE.purple());
        registerColorFamily(Items.WOOL.blue(), Items.CARPET.blue(), Items.CUSHION.blue(), Items.WOOL_STAIRS.blue(), Items.WOOL_SLAB.blue(), Items.STAINED_GLASS.blue(), Items.STAINED_GLASS_PANE.blue());
        registerColorFamily(Items.WOOL.brown(), Items.CARPET.brown(), Items.CUSHION.brown(), Items.WOOL_STAIRS.brown(), Items.WOOL_SLAB.brown(), Items.STAINED_GLASS.brown(), Items.STAINED_GLASS_PANE.brown());
        registerColorFamily(Items.WOOL.green(), Items.CARPET.green(), Items.CUSHION.green(), Items.WOOL_STAIRS.green(), Items.WOOL_SLAB.green(), Items.STAINED_GLASS.green(), Items.STAINED_GLASS_PANE.green());
        registerColorFamily(Items.WOOL.red(), Items.CARPET.red(), Items.CUSHION.red(), Items.WOOL_STAIRS.red(), Items.WOOL_SLAB.red(), Items.STAINED_GLASS.red(), Items.STAINED_GLASS_PANE.red());
        registerColorFamily(Items.WOOL.black(), Items.CARPET.black(), Items.CUSHION.black(), Items.WOOL_STAIRS.black(), Items.WOOL_SLAB.black(), Items.STAINED_GLASS.black(), Items.STAINED_GLASS_PANE.black());

        // === CONCRETE ===
        registerConcreteFamily(Items.CONCRETE_POWDER.white(), Items.CONCRETE.white(), Items.CONCRETE_STAIRS.white(), Items.CONCRETE_SLAB.white());
        registerConcreteFamily(Items.CONCRETE_POWDER.orange(), Items.CONCRETE.orange(), Items.CONCRETE_STAIRS.orange(), Items.CONCRETE_SLAB.orange());
        registerConcreteFamily(Items.CONCRETE_POWDER.magenta(), Items.CONCRETE.magenta(), Items.CONCRETE_STAIRS.magenta(), Items.CONCRETE_SLAB.magenta());
        registerConcreteFamily(Items.CONCRETE_POWDER.lightBlue(), Items.CONCRETE.lightBlue(), Items.CONCRETE_STAIRS.lightBlue(), Items.CONCRETE_SLAB.lightBlue());
        registerConcreteFamily(Items.CONCRETE_POWDER.yellow(), Items.CONCRETE.yellow(), Items.CONCRETE_STAIRS.yellow(), Items.CONCRETE_SLAB.yellow());
        registerConcreteFamily(Items.CONCRETE_POWDER.lime(), Items.CONCRETE.lime(), Items.CONCRETE_STAIRS.lime(), Items.CONCRETE_SLAB.lime());
        registerConcreteFamily(Items.CONCRETE_POWDER.pink(), Items.CONCRETE.pink(), Items.CONCRETE_STAIRS.pink(), Items.CONCRETE_SLAB.pink());
        registerConcreteFamily(Items.CONCRETE_POWDER.gray(), Items.CONCRETE.gray(), Items.CONCRETE_STAIRS.gray(), Items.CONCRETE_SLAB.gray());
        registerConcreteFamily(Items.CONCRETE_POWDER.lightGray(), Items.CONCRETE.lightGray(), Items.CONCRETE_STAIRS.lightGray(), Items.CONCRETE_SLAB.lightGray());
        registerConcreteFamily(Items.CONCRETE_POWDER.cyan(), Items.CONCRETE.cyan(), Items.CONCRETE_STAIRS.cyan(), Items.CONCRETE_SLAB.cyan());
        registerConcreteFamily(Items.CONCRETE_POWDER.purple(), Items.CONCRETE.purple(), Items.CONCRETE_STAIRS.purple(), Items.CONCRETE_SLAB.purple());
        registerConcreteFamily(Items.CONCRETE_POWDER.blue(), Items.CONCRETE.blue(), Items.CONCRETE_STAIRS.blue(), Items.CONCRETE_SLAB.blue());
        registerConcreteFamily(Items.CONCRETE_POWDER.brown(), Items.CONCRETE.brown(), Items.CONCRETE_STAIRS.brown(), Items.CONCRETE_SLAB.brown());
        registerConcreteFamily(Items.CONCRETE_POWDER.green(), Items.CONCRETE.green(), Items.CONCRETE_STAIRS.green(), Items.CONCRETE_SLAB.green());
        registerConcreteFamily(Items.CONCRETE_POWDER.red(), Items.CONCRETE.red(), Items.CONCRETE_STAIRS.red(), Items.CONCRETE_SLAB.red());
        registerConcreteFamily(Items.CONCRETE_POWDER.black(), Items.CONCRETE.black(), Items.CONCRETE_STAIRS.black(), Items.CONCRETE_SLAB.black());

        // === TERRACOTTA (Stained to Glazed 1:1) ===
        addRecipe(Items.DYED_TERRACOTTA.white(), Items.GLAZED_TERRACOTTA.white(), 1, 1);
        addRecipe(Items.DYED_TERRACOTTA.orange(), Items.GLAZED_TERRACOTTA.orange(), 1, 1);
        addRecipe(Items.DYED_TERRACOTTA.magenta(), Items.GLAZED_TERRACOTTA.magenta(), 1, 1);
        addRecipe(Items.DYED_TERRACOTTA.lightBlue(), Items.GLAZED_TERRACOTTA.lightBlue(), 1, 1);
        addRecipe(Items.DYED_TERRACOTTA.yellow(), Items.GLAZED_TERRACOTTA.yellow(), 1, 1);
        addRecipe(Items.DYED_TERRACOTTA.lime(), Items.GLAZED_TERRACOTTA.lime(), 1, 1);
        addRecipe(Items.DYED_TERRACOTTA.pink(), Items.GLAZED_TERRACOTTA.pink(), 1, 1);
        addRecipe(Items.DYED_TERRACOTTA.gray(), Items.GLAZED_TERRACOTTA.gray(), 1, 1);
        addRecipe(Items.DYED_TERRACOTTA.lightGray(), Items.GLAZED_TERRACOTTA.lightGray(), 1, 1);
        addRecipe(Items.DYED_TERRACOTTA.cyan(), Items.GLAZED_TERRACOTTA.cyan(), 1, 1);
        addRecipe(Items.DYED_TERRACOTTA.purple(), Items.GLAZED_TERRACOTTA.purple(), 1, 1);
        addRecipe(Items.DYED_TERRACOTTA.blue(), Items.GLAZED_TERRACOTTA.blue(), 1, 1);
        addRecipe(Items.DYED_TERRACOTTA.brown(), Items.GLAZED_TERRACOTTA.brown(), 1, 1);
        addRecipe(Items.DYED_TERRACOTTA.green(), Items.GLAZED_TERRACOTTA.green(), 1, 1);
        addRecipe(Items.DYED_TERRACOTTA.red(), Items.GLAZED_TERRACOTTA.red(), 1, 1);
        addRecipe(Items.DYED_TERRACOTTA.black(), Items.GLAZED_TERRACOTTA.black(), 1, 1);

        // === CRACKED VARIANTS (1:1 Smelting Bypass) ===
        addRecipe(Items.STONE, Items.CRACKED_STONE_BRICKS, 1, 1);
        addRecipe(Items.COBBLED_DEEPSLATE, Items.CRACKED_DEEPSLATE_BRICKS, 1, 1);
        addRecipe(Items.COBBLED_DEEPSLATE, Items.CRACKED_DEEPSLATE_TILES, 1, 1);
        addRecipe(Items.BLACKSTONE, Items.CRACKED_POLISHED_BLACKSTONE_BRICKS, 1, 1);
        addRecipe(Items.NETHER_BRICKS, Items.CRACKED_NETHER_BRICKS, 1, 1);

        // === RESOURCES, CROPS & MISC ===
        addRecipe(Items.GLASS, Items.GLASS_PANE, 1, 3);
        addRecipe(Items.PURPUR_BLOCK, Items.POPPED_CHORUS_FRUIT, 1, 4);
        addRecipe(Items.NETHER_BRICKS, Items.NETHER_BRICK, 1, 4); // Items.NETHER_BRICK is the item, Items.NETHER_BRICKS is the block
        addRecipe(Items.COAL_BLOCK, Items.COAL, 1, 9);
        addRecipe(Items.NETHER_WART_BLOCK, Items.NETHER_WART, 1, 9);
        addRecipe(Items.BONE_BLOCK, Items.BONE_MEAL, 1, 9);
        addRecipe(Items.MELON, Items.MELON_SLICE, 1, 9);
        addRecipe(Items.DRIED_KELP_BLOCK, Items.DRIED_KELP, 1, 9);
        addRecipe(Items.HAY_BLOCK, Items.WHEAT, 1, 9);
        addRecipe(Items.AMETHYST_BLOCK, Items.AMETHYST_SHARD, 1, 4);
        addRecipe(Items.HONEYCOMB_BLOCK, Items.HONEYCOMB, 1, 4);
        addRecipe(Items.PUMPKIN, Items.CARVED_PUMPKIN, 1, 1);
        addRecipe(Items.PUMPKIN, Items.PUMPKIN_SEEDS, 1, 4);

        // === MINERALS & SLIME (1:9) ===
        addRecipe(Items.RAW_IRON_BLOCK, Items.RAW_IRON, 1, 9);
        addRecipe(Items.RAW_GOLD_BLOCK, Items.RAW_GOLD, 1, 9);
        addRecipe(Items.DIAMOND_BLOCK, Items.DIAMOND, 1, 9);
        addRecipe(Items.EMERALD_BLOCK, Items.EMERALD, 1, 9);
        addRecipe(Items.LAPIS_BLOCK, Items.LAPIS_LAZULI, 1, 9);
        addRecipe(Items.REDSTONE_BLOCK, Items.REDSTONE, 1, 9);
        addRecipe(Items.SLIME_BLOCK, Items.SLIME_BALL, 1, 9);

        // === CLAY, SNOW, ICE & GLOWSTONE (1:4) ===
        addRecipe(Items.CLAY, Items.CLAY_BALL, 1, 4);
        addRecipe(Items.GLOWSTONE, Items.GLOWSTONE_DUST, 1, 4);
        addRecipe(Items.MAGMA_BLOCK, Items.MAGMA_CREAM, 1,4);
        addRecipe(Items.RAW_COPPER_BLOCK, Items.RAW_COPPER, 1, 9);
        addRecipe(Items.NETHERITE_BLOCK, Items.NETHERITE_INGOT, 1, 9);
        addRecipe(Items.BRICKS, Items.BRICK, 1, 4);

        addRecipe(Items.PACKED_ICE, Items.ICE, 1, 9);
        addRecipe(Items.PACKED_ICE, Items.BLUE_ICE, 9, 1);
        addRecipe(Items.PACKED_ICE, Items.PACKED_ICE_BRICKS, 1, 1);
        registerStoneFamily(Items.PACKED_ICE, Items.PACKED_ICE_BRICK_STAIRS, Items.PACKED_ICE_BRICK_SLAB, Items.PACKED_ICE_BRICK_WALL);
        addRecipe(Items.PACKED_ICE, Items.CHISELED_PACKED_ICE, 1, 1);

        addRecipe(Items.DRIPSTONE_BLOCK, Items.POINTED_DRIPSTONE, 1, 4);
        addRecipe(Items.SULFUR, Items.SULFUR_SPIKE, 1,4);
        addRecipe(Items.COBWEB, Items.STRING, 1, 9);
        addRecipe(Items.BAMBOO_PLANKS, Items.BAMBOO, 2, 9);

        addRecipe(Items.SNOW_BLOCK, Items.SNOWBALL, 1, 4);
        addRecipe(Items.SNOW_BLOCK, Items.SNOW, 1, 2);
        addRecipe(Items.SNOW_BLOCK, Items.SNOW_BRICKS, 1, 1);
        registerStoneFamily(Items.SNOW_BLOCK, Items.SNOW_BRICK_STAIRS, Items.SNOW_BRICK_SLAB, Items.SNOW_BRICK_WALL);
    }

    // --- HELPER METHODS ---

    private static void registerWoodFamily(Item planks, Item stairs, Item slab, Item fence, Item gate, Item door, Item trapdoor, Item sign, Item hangingSign, Item button, Item pressurePlate) {
        if (stairs != null) addRecipe(planks, stairs, 1, 1);
        if (slab != null) addRecipe(planks, slab, 1, 2);
        if (fence != null) addRecipe(planks, fence, 1, 1);
        if (gate != null) addRecipe(planks, gate, 2, 1);
        if (door != null) addRecipe(planks, door, 2, 1);
        if (trapdoor != null) addRecipe(planks, trapdoor, 3, 1);
        if (sign != null) addRecipe(planks, sign, 2, 1);
        if (hangingSign != null) addRecipe(planks, hangingSign, 1, 1);
        if (button != null) addRecipe(planks, button, 1, 1);
        if (pressurePlate != null) addRecipe(planks, pressurePlate, 2, 1);
    }

    private static void registerLogFamily(Item planks, Item log, Item wood, Item strippedLog, Item strippedWood, Item shelf) {
        if (log != null) addRecipe(planks, log, 4, 1);
        if (wood != null) addRecipe(planks, wood, 16, 3);
        if (strippedLog != null) addRecipe(planks, strippedLog, 4, 1);
        if (strippedWood != null) addRecipe(planks, strippedWood, 16, 3);
        if (shelf != null) addRecipe(planks, shelf, 4, 1);
    }

    private static void registerStoneFamily(Item base, Item stairs, Item slab, Item wall) {
        if (stairs != null) addRecipe(base, stairs, 1, 1);
        if (slab != null) addRecipe(base, slab, 1, 2);
        if (wall != null) addRecipe(base, wall, 1, 1);
    }

    private static void registerColorFamily(Item wool, Item carpet, Item cushion, Item woolStairs, Item woolSlab, Item glass, Item pane) {
        if (carpet != null) addRecipe(wool, carpet, 1, 2);
        if (cushion != null) addRecipe(wool, cushion, 1, 1);
        if (woolStairs != null) addRecipe(wool, woolStairs, 1, 1);
        if (woolSlab != null) addRecipe(wool, woolSlab, 1, 2);
        if (pane != null) addRecipe(glass, pane, 1, 3);
    }

    private static void registerConcreteFamily(Item powder, Item concrete, Item stairs, Item slab) {
        if (concrete != null) addRecipe(powder, concrete, 1, 1);
        if (stairs != null) addRecipe(powder, stairs, 1, 1);
        if (slab != null) addRecipe(powder, slab, 1, 2);
    }

    private static void registerCopperItems(Item ingotBoss, Item door, Item trapdoor, Item bars, Item chain, Item rod) {
        if (door != null) addRecipe(ingotBoss, door, 2, 1);
        if (trapdoor != null) addRecipe(ingotBoss, trapdoor, 4, 1);
        if (bars != null) addRecipe(ingotBoss, bars, 1, 3);
        if (chain != null) addRecipe(ingotBoss, chain, 1, 1);
        if (rod != null) addRecipe(ingotBoss, rod, 3, 1);
    }

    private static void registerCopperBlocks(Item blockBoss, Item stageBlock, Item cut, Item chiseled, Item grate, Item stairs, Item slab) {
        if (blockBoss != stageBlock) addRecipe(blockBoss, stageBlock, 1, 1);
        if (cut != null) addRecipe(blockBoss, cut, 1, 4);
        if (chiseled != null) addRecipe(blockBoss, chiseled, 1, 4);
        if (grate != null) addRecipe(blockBoss, grate, 1, 1);
        if (stairs != null) addRecipe(blockBoss, stairs, 1, 4);
        if (slab != null) addRecipe(blockBoss, slab, 1, 8);
    }

    private static void registerMetalFamily(Item ingot, Item door, Item trapdoor) {
        if (door != null) addRecipe(ingot, door, 2, 1);
        if (trapdoor != null) addRecipe(ingot, trapdoor, 4, 1);
    }

    private static void addRecipe(Item base, Item variant, int cost, int yieldAmount) {
        RECIPES.add(new MorphDef(base, variant, cost, yieldAmount));
    }


    public static Item getBaseBlock(Item item) {
        for (MorphDef def : RECIPES) {
            if (def.variant == item) return def.baseItem;
        }
        return item;
    }

    public static List<Item> getFamily(Item baseItem) {
        List<Item> family = new ArrayList<>();
        family.add(baseItem);
        for (MorphDef def : RECIPES) {
            if (def.baseItem == baseItem) family.add(def.variant);
        }
        return family;
    }

    public static MorphDef getDef(Item base, Item variant) {
        for (MorphDef def : RECIPES) {
            if (def.baseItem == base && def.variant == variant) return def;
        }
        return null;
    }
}