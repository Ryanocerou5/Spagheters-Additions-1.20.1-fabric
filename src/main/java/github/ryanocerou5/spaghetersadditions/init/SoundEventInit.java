package github.ryanocerou5.spaghetersadditions.init;

import github.ryanocerou5.spaghetersadditions.SpaghetersAdditionsMod;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class SoundEventInit {

    public static final SoundEvent MINION_LIVING = registerSoundEvent("minion.living");
    public static final SoundEvent MINION_DEATH = registerSoundEvent("minion.death");
    private static SoundEvent registerSoundEvent(String name)
    {
        Identifier id = new Identifier(SpaghetersAdditionsMod.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    public static void registerSoundEvents()
    {
        SpaghetersAdditionsMod.LOGGER.info("Registering Sound Events for " + SpaghetersAdditionsMod.MOD_ID);
    }
}
