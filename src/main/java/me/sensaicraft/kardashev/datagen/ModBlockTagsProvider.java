package me.sensaicraft.kardashev.datagen;

import me.sensaicraft.kardashev.Kardashev;
import me.sensaicraft.kardashev.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {

    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Kardashev.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.TIN_BLOCK.key())
                .add(ModBlocks.RAW_TIN_BLOCK.key())
                .add(ModBlocks.TIN_ORE.key())
                .add(ModBlocks.DEEPSLATE_TIN_ORE.key());

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.TIN_ORE.key())
                .add(ModBlocks.DEEPSLATE_TIN_ORE.key())
                .add(ModBlocks.RAW_TIN_BLOCK.key());

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.TIN_BLOCK.key());
    }
}
