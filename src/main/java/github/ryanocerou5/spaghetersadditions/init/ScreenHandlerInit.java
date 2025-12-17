package github.ryanocerou5.spaghetersadditions.init;

import github.ryanocerou5.spaghetersadditions.SpaghetersAdditionsMod;
import github.ryanocerou5.spaghetersadditions.screen.ExchangeTableScreenHandler;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

public class ScreenHandlerInit {
    public static final ScreenHandlerType<ExchangeTableScreenHandler> EXCHANGE_TABLE_SCREEN_HANDLER =
            Registry.register(
                    Registries.SCREEN_HANDLER,
                    new Identifier(SpaghetersAdditionsMod.MOD_ID, "exchange_table"),
                    new ScreenHandlerType<>(ExchangeTableScreenHandler::new, FeatureSet.empty())
            );

    public static void registerScreenHandlers()
    {
        SpaghetersAdditionsMod.LOGGER.info("Registering Screen Handlers for " + SpaghetersAdditionsMod.MOD_ID);
    }
}
