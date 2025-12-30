package net.bulkadishs.bearmod.datagen;

import net.bulkadishs.bearmod.BearMod;
import net.bulkadishs.bearmod.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, BearMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
         withExistingParent(ModItems.DUDU_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
         withExistingParent(ModItems.BUBU_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
         simpleItem(ModItems.IMBA_MUSIC_DISC);
    }

    // WILL BE USED, FOR CUSTOM ITEMS, THAT NOT RELATED WITH MINECRAFT VANILLA TYPA
    private ItemModelBuilder simpleItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(BearMod.MOD_ID, "item/" + item.getId().getPath()));
    }
}
