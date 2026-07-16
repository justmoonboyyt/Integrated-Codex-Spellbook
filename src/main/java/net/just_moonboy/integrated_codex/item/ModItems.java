package net.just_moonboy.integrated_codex.item;

import net.just_moonboy.integrated_codex.IntegratedCodex;
import net.just_moonboy.integrated_codex.item.curios.IntegratedCodexSpellbook;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(IntegratedCodex.MOD_ID);

    public static final DeferredHolder<Item, Item> INTEGRATED_CODEX = ITEMS.register("integrated_codex_spellbook", IntegratedCodexSpellbook::new);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
