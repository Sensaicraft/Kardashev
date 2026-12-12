package me.sensaicraft.kardashev.datagen;

import me.sensaicraft.kardashev.Kardashev;
import me.sensaicraft.kardashev.item.ModItems;
import me.sensaicraft.kardashev.tags.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {

    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Kardashev.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.Items.INGOTS_TIN).add(ModItems.TIN_INGOT.key());

        tag(ModTags.Items.NUGGETS_TIN).add(ModItems.TIN_NUGGET.key());

        tag(ModTags.Items.RAW_MATERIALS_TIN).add(ModItems.RAW_TIN.key());




        tag(Tags.Items.INGOTS)
                .addTag(ModTags.Items.INGOTS_TIN);
        tag(Tags.Items.NUGGETS)
                .addTag(ModTags.Items.NUGGETS_TIN);
        tag(Tags.Items.RAW_MATERIALS)
                .addTag(ModTags.Items.RAW_MATERIALS_TIN);
    }
}
