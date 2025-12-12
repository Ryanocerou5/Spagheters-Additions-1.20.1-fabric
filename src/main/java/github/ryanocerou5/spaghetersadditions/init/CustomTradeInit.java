package github.ryanocerou5.spaghetersadditions.init;

import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.village.TradeOffer;

public class CustomTradeInit {
    public static void registerCustomTrades() {

        TradeOfferHelper.registerVillagerOffers(VillagerInit.SHULKOLOGIST, 1,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 1),
                            new ItemStack(ItemInit.CHORUS_BEAN, 1),
                            30, 12, 0.075f));
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 2),
                            new ItemStack(Items.CHORUS_FRUIT, 4),
                            30, 12, 0.075f));
                });
        TradeOfferHelper.registerVillagerOffers(VillagerInit.SHULKOLOGIST, 2,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 5),
                            new ItemStack(ItemInit.SHULK_CLUSTER, 1),
                            30, 12, 0.075f));
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(ItemInit.SHULK_SHEET, 1),
                            new ItemStack(Items.EMERALD, 6),
                            30, 12, 0.075f));
                });
        TradeOfferHelper.registerVillagerOffers(VillagerInit.SHULKOLOGIST, 3,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 50),
                            new ItemStack(Items.DIAMOND_BLOCK, 1),
                            new ItemStack(Items.SHULKER_BOX, 1),
                            30, 12, 0.075f));
                });
    }
}
