package github.ryanocerou5.spaghetersadditions.init;

import github.ryanocerou5.spaghetersadditions.SpaghetersAdditionsMod;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class ModelLayerInit {
    public static final EntityModelLayer MINION =
            new EntityModelLayer(new Identifier(SpaghetersAdditionsMod.MOD_ID, "minion"), "main");
}
