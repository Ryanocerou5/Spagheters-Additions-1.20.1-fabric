package github.ryanocerou5.spaghetersadditions;

import github.ryanocerou5.spaghetersadditions.init.BlockInit;
import github.ryanocerou5.spaghetersadditions.init.CreativeTabInit;
import github.ryanocerou5.spaghetersadditions.init.ItemInit;
import github.ryanocerou5.spaghetersadditions.world.gen.ModWorldGeneration;
import net.fabricmc.api.ModInitializer;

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

		ModWorldGeneration.generateModWorldGen();
	}
}