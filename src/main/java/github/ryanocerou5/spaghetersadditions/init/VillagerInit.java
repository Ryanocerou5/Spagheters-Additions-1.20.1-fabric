package github.ryanocerou5.spaghetersadditions.init;

import com.google.common.collect.ImmutableSet;
import github.ryanocerou5.spaghetersadditions.SpaghetersAdditionsMod;
import net.fabricmc.fabric.api.object.builder.v1.world.poi.PointOfInterestHelper;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.village.VillagerProfession;
import net.minecraft.world.poi.PointOfInterestType;

public class VillagerInit {

    public static final RegistryKey<PointOfInterestType> SHULK_POI_KEY = poiKey("shulk_poi");
    public static final PointOfInterestType SHULK_POI = registerPoi("shulk_poi", BlockInit.SHULKERTOP);

    public static final VillagerProfession SHULKOLOGIST = registerProfession("shulkologist", SHULK_POI_KEY);

    private static VillagerProfession registerProfession(String name, RegistryKey<PointOfInterestType> type) {
        return Registry.register(Registries.VILLAGER_PROFESSION, new Identifier(SpaghetersAdditionsMod.MOD_ID, name),
                new VillagerProfession(name, entry -> entry.matchesKey(type), entry -> entry.matchesKey(type),
                        ImmutableSet.of(), ImmutableSet.of(), SoundEvents.ENTITY_VILLAGER_WORK_CLERIC));
    }
    private static  PointOfInterestType registerPoi(String name, Block block) {
        return PointOfInterestHelper.register(new Identifier(SpaghetersAdditionsMod.MOD_ID, name), 1, 1, block);
    }

    public static RegistryKey<PointOfInterestType> poiKey(String name) {
        return RegistryKey.of(RegistryKeys.POINT_OF_INTEREST_TYPE, new Identifier(SpaghetersAdditionsMod.MOD_ID, name));
    }

    public static void registerVillagers()
    {
        SpaghetersAdditionsMod.LOGGER.info("Registering Villagers for " + SpaghetersAdditionsMod.MOD_ID);
    }
}
