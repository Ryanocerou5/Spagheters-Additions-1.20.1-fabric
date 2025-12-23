package github.ryanocerou5.spaghetersadditions.entity;

import github.ryanocerou5.spaghetersadditions.init.SoundEventInit;
import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.sound.SoundEvent;
import net.minecraft.village.VillagerProfession;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class MinionEntity extends VillagerEntity {
    public MinionEntity(EntityType<? extends VillagerEntity> entityType, World world) {
        super(entityType, world);
    }

    @Override
    public @Nullable EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData, @Nullable NbtCompound entityNbt) {
        EntityData data = super.initialize(world, difficulty, spawnReason, entityData, entityNbt);

        // Ensure minions start unemployed
        this.setVillagerData(
                this.getVillagerData()
                        .withProfession(VillagerProfession.NONE)
        );

        return data;
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return SoundEventInit.MINION_LIVING;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEventInit.MINION_LIVING;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEventInit.MINION_DEATH;
    }

    @Override
    public SoundEvent getYesSound() {
        return SoundEventInit.MINION_LIVING;
    }

    @Override
    protected void dropLoot(DamageSource damageSource, boolean causedByPlayer) {
        this.dropItem(Items.SPONGE);
        super.dropLoot(damageSource, causedByPlayer);
    }
}
