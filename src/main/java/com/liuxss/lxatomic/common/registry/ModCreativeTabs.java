package com.liuxss.lxatomic.common.registry;

import com.liuxss.lxatomic.LXsAtomic;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, LXsAtomic.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB_LXSATOMIC = CREATIVE_TABS.register("lxatomic_main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.lxatomic_tab"))
                    .icon(() -> new ItemStack(ModItems.URANIUM_INGOT.get()))
                    .displayItems(((params, output) -> {List.of(
                            ModItems.ORE_CRUSHER.get(),
                            ModItems.DEEPSLATE_URANINITE_ORE.get(),
                            ModItems.URANINITE_ORE.get(),
                            ModItems.URANINITE.get(),
                            ModItems.URANIUM_INGOT.get(),
                            ModItems.URANIUM_SALT.get(),
                            ModItems.URANIUM_NUGGET.get(),
                            ModItems.YELLOWCAKE.get()
                    ).forEach(output::accept);
                    })).build()
    );

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB_LXSATOMIC_FLASKS = CREATIVE_TABS.register("lxatomic_flasks",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.lxatomic_flasks_tab"))
                    .icon(() -> new ItemStack(ModItems.ROUND_BOTTOM_FLASK.get()))
                    .withTabsBefore(TAB_LXSATOMIC.getId())
                    .displayItems(((params, output) -> {List.of(
                            ModItems.BEAKER.get(),
                            ModItems.ERLENMEYER_FLASK.get(),
                            ModItems.GLASS_FUNNEL.get(),
                            ModItems.ROUND_BOTTOM_FLASK.get()
                    ).forEach(output::accept);
                    })).build()
    );
}
