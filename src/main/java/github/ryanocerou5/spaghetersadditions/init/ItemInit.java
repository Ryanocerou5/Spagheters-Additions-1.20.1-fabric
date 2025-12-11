package github.ryanocerou5.spaghetersadditions.init;

import github.ryanocerou5.spaghetersadditions.SpaghetersAdditionsMod;
import github.ryanocerou5.spaghetersadditions.item.OpalArmourItem;
import github.ryanocerou5.spaghetersadditions.material.ModArmorMaterials;
import github.ryanocerou5.spaghetersadditions.material.ModToolMaterials;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ItemInit {
    private static <T extends Item> T registerItem(String name, T item)
    {
        return Registry.register(Registries.ITEM, new Identifier(SpaghetersAdditionsMod.MOD_ID, name), item);
    }
    public static void registerModItems()
    {
        SpaghetersAdditionsMod.LOGGER.info("Registering Mod Items for " + SpaghetersAdditionsMod.MOD_ID);
    }

    public static final Item COIN = registerItem("coin", new Item(new FabricItemSettings()));
    public static final Item OPAL_DUST = registerItem("opal_dust", new Item(new FabricItemSettings()));
    public static final Item FLEETING_AWARENESS = registerItem("fleeting_awareness", new Item(new FabricItemSettings()));
    public static final Item OPAL_INGOT = registerItem("opal_ingot", new Item(new FabricItemSettings()));
    public static final PickaxeItem OPAL_PICKAXE = registerItem("opal_pickaxe", new PickaxeItem(ModToolMaterials.OPAL, 4, 1F, new FabricItemSettings()));
    public static final AxeItem OPAL_AXE = registerItem("opal_axe", new AxeItem(ModToolMaterials.OPAL, 11, 1F, new FabricItemSettings()));
    public static final ShovelItem OPAL_SHOVEL = registerItem("opal_shovel", new ShovelItem(ModToolMaterials.OPAL, 4, 1F, new FabricItemSettings()));
    public static final HoeItem OPAL_HOE = registerItem("opal_hoe", new HoeItem(ModToolMaterials.OPAL, 4, 1F, new FabricItemSettings()));
    public static final SwordItem OPAL_SWORD = registerItem("opal_sword", new SwordItem(ModToolMaterials.OPAL, 10, 1.8F, new FabricItemSettings()));
    public static final Item EMPTY_DISC = registerItem("empty_disc", new Item(new FabricItemSettings()));
    public static final Item OPAL_ARMOUR_HELMET = registerItem("opal_armour_helmet", new OpalArmourItem(ModArmorMaterials.OPAL, ArmorItem.Type.HELMET, new FabricItemSettings()));
    public static final Item OPAL_ARMOUR_CHESTPLATE = registerItem("opal_armour_chestplate", new OpalArmourItem(ModArmorMaterials.OPAL, ArmorItem.Type.CHESTPLATE, new FabricItemSettings()));
    public static final Item OPAL_ARMOUR_LEGGINGS = registerItem("opal_armour_leggings", new OpalArmourItem(ModArmorMaterials.OPAL, ArmorItem.Type.LEGGINGS, new FabricItemSettings()));
    public static final Item OPAL_ARMOUR_BOOTS = registerItem("opal_armour_boots", new OpalArmourItem(ModArmorMaterials.OPAL, ArmorItem.Type.BOOTS, new FabricItemSettings()));
    public static final Item SPRING_ROLL = registerItem("spring_roll", new Item(new FabricItemSettings()));
    public static final Item DROOPY_RICOCHET = registerItem("droopy_ricochet", new Item(new FabricItemSettings()));
    public static final Item VR_CAVERN = registerItem("vr_cavern", new Item(new FabricItemSettings()));
    public static final Item SHULK_CLUSTER = registerItem("shulk_cluster", new Item(new FabricItemSettings()));
    public static final Item SHULK_SHEET = registerItem("shulk_sheet", new Item(new FabricItemSettings()));
    public static final Item CHOCOLATE_MILK = registerItem("chocolate_milk", new Item(new FabricItemSettings()));
    public static final Item SUS_STEW = registerItem("sus_stew", new Item(new FabricItemSettings()));
    public static final Item MYSTERY_GUNK = registerItem("mystery_gunk", new Item(new FabricItemSettings()));
    public static final Item CHORUS_BEAN = registerItem("chorus_bean", new Item(new FabricItemSettings().food(FoodComponentInit.CHORUS_BEAN)));
}
