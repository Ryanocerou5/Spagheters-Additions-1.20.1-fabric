package github.ryanocerou5.spaghetersadditions.datagen;

import github.ryanocerou5.spaghetersadditions.init.ItemInit;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ItemTagProvider extends FabricTagProvider.ItemTagProvider {

    public ItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(ItemTags.TRIMMABLE_ARMOR)
                .add(ItemInit.OPAL_ARMOUR_HELMET, ItemInit.OPAL_ARMOUR_CHESTPLATE, ItemInit.OPAL_ARMOUR_LEGGINGS, ItemInit.OPAL_ARMOUR_BOOTS);
    }
}
