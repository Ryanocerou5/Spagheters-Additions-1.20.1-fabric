package github.ryanocerou5.spaghetersadditions;

import github.ryanocerou5.spaghetersadditions.entity.MinionEntity;
import github.ryanocerou5.spaghetersadditions.init.*;
import github.ryanocerou5.spaghetersadditions.world.gen.ModWorldGeneration;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.passive.VillagerEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SpaghetersAdditionsMod implements ModInitializer {
	public static final String MOD_ID = "spagheters_additions";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		CreativeTabInit.registerItemGroups();
		ItemInit.registerModItems();
		BlockInit.registerBlocks();
		ScreenHandlerInit.registerScreenHandlers();
		VillagerInit.registerVillagers();
		CustomTradeInit.registerCustomTrades();
		SoundEventInit.registerSoundEvents();

		ModWorldGeneration.generateModWorldGen();

		FabricDefaultAttributeRegistry.register(EntityInit.MINION, VillagerEntity.createVillagerAttributes());
	}
}