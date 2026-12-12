package me.sensaicraft.kardashev.block;

import me.sensaicraft.kardashev.Kardashev;
import me.sensaicraft.kardashev.item.ModItems;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Kardashev.MOD_ID);

    public static final DeferredBlock<Block> TIN_BLOCK = registerBlock("tin_block", properties ->
            new Block(properties
                    .strength(4f)
                    .requiresCorrectToolForDrops()
                    .sound(BlockSoundSets.IRON)
    ));
    public static final DeferredBlock<Block> RAW_TIN_BLOCK = registerBlock("raw_tin_block", properties ->
            new Block(properties
                    .strength(4f)
                    .requiresCorrectToolForDrops()
                    .sound(BlockSoundSets.IRON)
    ));
    public static final DeferredBlock<Block> TIN_ORE = registerBlock("tin_ore", properties ->
            new DropExperienceBlock(UniformInt.of(2, 4), properties
                    .strength(4f)
                    .requiresCorrectToolForDrops()
                    .sound(BlockSoundSets.STONE)
            ));
    public static final DeferredBlock<Block> DEEPSLATE_TIN_ORE = registerBlock("deepslate_tin_ore", properties ->
            new DropExperienceBlock(UniformInt.of(2, 4), properties
                    .strength(4f)
                    .requiresCorrectToolForDrops()
                    .sound(BlockSoundSets.DEEPSLATE)
            ));

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);

        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.registerItem(name,properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
