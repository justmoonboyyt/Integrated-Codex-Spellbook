package net.just_moonboy.integrated_codex.item;

import net.just_moonboy.integrated_codex.IntegratedCodex;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import  java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, IntegratedCodex.MOD_ID);

    public static final Supplier<CreativeModeTab> DARKER_MAGIC = CREATIVE_MODE_TAB.register("codex_spellbook_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.INTEGRATED_CODEX.get()))
                    .title(Component.translatable("creativetab.integrated_codex.codex_spellbook"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept((ItemLike) ModItems.INTEGRATED_CODEX);
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
