package github.ryanocerou5.spaghetersadditions.init;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.FoodComponent;

public class FoodComponentInit {
    public static final FoodComponent CHORUS_BEAN = new FoodComponent.Builder()
            .hunger(3)
            .saturationModifier(0.25f)
            .statusEffect(new StatusEffectInstance(StatusEffects.LEVITATION, 100, 1, false, false, true), 1f)
            .build();
}
