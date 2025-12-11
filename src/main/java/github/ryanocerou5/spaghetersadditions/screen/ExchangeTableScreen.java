package github.ryanocerou5.spaghetersadditions.screen;

import github.ryanocerou5.spaghetersadditions.SpaghetersAdditionsMod;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ExchangeTableScreen extends AbstractScreen<ExchangeTableScreenHandler>{
    private static final Identifier TEXTURE = new Identifier(SpaghetersAdditionsMod.MOD_ID, "textures/screens/exchange_table_gui.png");
    public ExchangeTableScreen(ExchangeTableScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
        this.titleX = 47;
        this.titleY = 4;
    }

    @Override
    protected Identifier getTexture() {
        return TEXTURE;
    }

    @Override
    protected int getBackgroundWidth() {
        return 176;
    }

    @Override
    protected int getBackgroundHeight() {
        return 145;
    }

    @Override
    protected void init() {
        super.init();
        playerInventoryTitleY = 55;
    }
}
