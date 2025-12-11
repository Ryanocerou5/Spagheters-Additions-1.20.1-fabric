package github.ryanocerou5.spaghetersadditions;

import github.ryanocerou5.spaghetersadditions.init.ScreenHandlerInit;
import github.ryanocerou5.spaghetersadditions.screen.ExchangeTableScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screenhandler.v1.ScreenRegistry;

public class SpaghetersAdditionsModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ScreenRegistry.register(ScreenHandlerInit.EXCHANGE_TABLE_SCREEN_HANDLER, ExchangeTableScreen::new);
    }
}
