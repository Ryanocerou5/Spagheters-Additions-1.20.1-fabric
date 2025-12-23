package github.ryanocerou5.spaghetersadditions.init;

import github.ryanocerou5.spaghetersadditions.SpaghetersAdditionsMod;
import github.ryanocerou5.spaghetersadditions.entity.MinionEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class EntityInit {

    public static final EntityType<MinionEntity> MINION = Registry.register(Registries.ENTITY_TYPE,
            new Identifier(SpaghetersAdditionsMod.MOD_ID,  "minion"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, MinionEntity::new).dimensions(EntityDimensions.fixed(0.5f, 1))
                    .build());
}
