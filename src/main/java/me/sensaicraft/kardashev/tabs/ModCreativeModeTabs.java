package me.sensaicraft.kardashev.tabs;

import me.sensaicraft.kardashev.Kardashev;
import me.sensaicraft.kardashev.block.ModBlocks;
import me.sensaicraft.kardashev.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Kardashev.MOD_ID);

    public static final Supplier<CreativeModeTab> ORE_TAB = CREATIVE_MODE_TABS.register("ore_tab", () ->
            CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.RAW_TIN.get()))
                    .title(Component.translatable("creativetab.kardashev.ores"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.RAW_TIN);
                        output.accept(ModItems.TIN_INGOT);
                        output.accept(ModItems.TIN_NUGGET);
                        output.accept(ModBlocks.TIN_BLOCK);
                        output.accept(ModBlocks.RAW_TIN_BLOCK);
                        output.accept(ModBlocks.TIN_ORE);
                        output.accept(ModBlocks.DEEPSLATE_TIN_ORE);
                    })
                    .build()
    );
    public static final Supplier<CreativeModeTab> MACHINE_TAB = CREATIVE_MODE_TABS.register("machine_tab", () ->
            CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.TIN_INGOT.get()))
                    .title(Component.translatable("creativetab.kardashev.machines"))
                    .displayItems((itemDisplayParameters, output) -> {
                    })
                    .build()
    );

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
