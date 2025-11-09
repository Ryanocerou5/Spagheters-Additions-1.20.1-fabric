package github.ryanocerou5.spaghetersadditions.init;

import github.ryanocerou5.spaghetersadditions.SpaghetersAdditionsMod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class CreativeTabInit {
    public static final ItemGroup SPAGHETERS_ADDITIONS_TAB = Registry.register(Registries.ITEM_GROUP,
            new Identifier(SpaghetersAdditionsMod.MOD_ID, "coin"),
            FabricItemGroup.builder().displayName(Text.translatable("itemGroup.coin"))
                    .icon(() -> new ItemStack(ItemInit.COIN)).entries((displayContext, entries) -> {
                        entries.add(ItemInit.COIN);
                        entries.add(ItemInit.OPAL_DUST);
                        entries.add(BlockInit.OPAL_ORE);
                        entries.add(ItemInit.FLEETING_AWARENESS);
                        entries.add(ItemInit.OPAL_INGOT);
                        entries.add(ItemInit.OPAL_PICKAXE);
                        entries.add(ItemInit.OPAL_AXE);
                        entries.add(ItemInit.OPAL_SHOVEL);
                        entries.add(ItemInit.OPAL_HOE);
                        entries.add(ItemInit.OPAL_SWORD);
                        entries.add(ItemInit.EMPTY_DISC);
                        entries.add(ItemInit.OPAL_ARMOUR_HELMET);
                        entries.add(ItemInit.OPAL_ARMOUR_CHESTPLATE);
                        entries.add(ItemInit.OPAL_ARMOUR_LEGGINGS);
                        entries.add(ItemInit.OPAL_ARMOUR_BOOTS);
                        entries.add(BlockInit.BLOCK_OF_OPAL);
                        entries.add(ItemInit.SPRING_ROLL);
                        entries.add(BlockInit.EXCHANGE_TABLE);
                        entries.add(ItemInit.DROOPY_RICOCHET);
                        entries.add(ItemInit.VR_CAVERN);
                        entries.add(ItemInit.SHULK_CLUSTER);
                        entries.add(BlockInit.SHULK_ORE);
                        entries.add(ItemInit.SHULK_SHEET);
                        entries.add(ItemInit.CHOCOLATE_MILK);
                        entries.add(ItemInit.SUS_STEW);
                        entries.add(ItemInit.MYSTERY_GUNK);
                        entries.add(BlockInit.SHULKERTOP);
                        entries.add(ItemInit.CHORUS_BEAN);
                        entries.add(BlockInit.COIN_PILE);
                    }).build());

    public static void registerItemGroups()
    {
        SpaghetersAdditionsMod.LOGGER.info("Registering Item Groups for " + SpaghetersAdditionsMod.MOD_ID);
    }
}
