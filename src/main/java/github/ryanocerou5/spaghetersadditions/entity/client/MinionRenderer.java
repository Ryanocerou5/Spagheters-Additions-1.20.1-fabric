package github.ryanocerou5.spaghetersadditions.entity.client;

import github.ryanocerou5.spaghetersadditions.SpaghetersAdditionsMod;
import github.ryanocerou5.spaghetersadditions.entity.MinionEntity;
import github.ryanocerou5.spaghetersadditions.entity.MinionModel;
import github.ryanocerou5.spaghetersadditions.init.ModelLayerInit;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class MinionRenderer extends MobEntityRenderer<MinionEntity, MinionModel<MinionEntity>> {
    public static final Identifier TEXTURE = new Identifier(SpaghetersAdditionsMod.MOD_ID, "textures/entities/minion_texture.png");
    public MinionRenderer(EntityRendererFactory.Context context) {
        super(context, new MinionModel<>(context.getPart(ModelLayerInit.MINION)), 0.3f);
    }

    @Override
    public Identifier getTexture(MinionEntity entity) {
        return TEXTURE;
    }

    @Override
    public void render(MinionEntity mobEntity, float f, float g, MatrixStack matrixStack, VertexConsumerProvider vertexConsumerProvider, int i) {
        super.render(mobEntity, f, g, matrixStack, vertexConsumerProvider, i);
    }
}
