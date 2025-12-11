package github.ryanocerou5.spaghetersadditions.block;

import github.ryanocerou5.spaghetersadditions.SpaghetersAdditionsMod;
import github.ryanocerou5.spaghetersadditions.screen.ExchangeTableScreenHandler;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ExchangeTableBlock extends Block {
    public ExchangeTableBlock(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if(world.isClient)
        {
            return ActionResult.SUCCESS;
        }

        NamedScreenHandlerFactory factory = new SimpleNamedScreenHandlerFactory(
                (syncId, playerInventory, playerEntity) -> new ExchangeTableScreenHandler(syncId, playerInventory),
                        Text.translatable("gui.spagheters_additions.exchange_table_gui.label_exchange_table")
        );

        player.openHandledScreen(factory);
        return ActionResult.CONSUME;
    }
}
