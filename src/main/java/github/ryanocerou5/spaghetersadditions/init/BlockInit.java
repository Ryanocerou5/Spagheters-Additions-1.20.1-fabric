package github.ryanocerou5.spaghetersadditions.init;

import github.ryanocerou5.spaghetersadditions.SpaghetersAdditionsMod;
import github.ryanocerou5.spaghetersadditions.block.ExchangeTableBlock;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class BlockInit {

    private static Item registerBlockItem(String name, Block block)
    {
        return Registry.register(Registries.ITEM, new Identifier(SpaghetersAdditionsMod.MOD_ID, name),
                new BlockItem(block, new FabricItemSettings()));
    }

    private static <T extends Block> T registerBlock(String name, T block)
    {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, new Identifier(SpaghetersAdditionsMod.MOD_ID, name), block);
    }

        public static final Block COIN_PILE = registerBlock("coin_pile",
            new Block(FabricBlockSettings.copyOf(Blocks.IRON_BLOCK)));
    public static final Block OPAL_ORE = registerBlock("opal_ore",
            new Block(FabricBlockSettings.copyOf(Blocks.COAL_ORE)));
    public static final Block BLOCK_OF_OPAL = registerBlock("block_of_opal",
            new Block(FabricBlockSettings.copyOf(Blocks.DIAMOND_BLOCK)));
    public static final ExchangeTableBlock EXCHANGE_TABLE = registerBlock("exchange_table",
            new ExchangeTableBlock(FabricBlockSettings.copyOf(Blocks.FLETCHING_TABLE).nonOpaque()));
    public static final Block SHULK_ORE = registerBlock("shulk_ore",
            new Block(FabricBlockSettings.copyOf(Blocks.END_STONE)));
    public static final Block SHULKERTOP = registerBlock("shulkertop",
            new Block(FabricBlockSettings.copyOf(Blocks.END_STONE)));

    public static void registerBlocks()
    {
        SpaghetersAdditionsMod.LOGGER.info("Registering blocks for " + SpaghetersAdditionsMod.MOD_ID);
    }
}
