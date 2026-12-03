package com.liuxss.lxatomic.common.registry;

import com.liuxss.lxatomic.LXsAtomic;
import com.liuxss.lxatomic.common.item.*;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(LXsAtomic.MODID);

    public static final DeferredItem<BlockItem> ORE_CRUSHER = ITEMS.registerSimpleBlockItem("ore_crusher", ModBlocks.ORE_CRUSHER);
    public static final DeferredItem<BlockItem> URANINITE_ORE = ITEMS.registerSimpleBlockItem("uraninite_ore", ModBlocks.URANINITE_ORE);

    public static final DeferredItem<Item> URANIUM_INGOT = ITEMS.registerItem("uranium_ingot", UraniumIngot::new);
    public static final DeferredItem<Item> URANIUM_SALT = ITEMS.registerItem("uranium_salt", UraniumSalt::new);
    public static final DeferredItem<Item> URANIUM_NUGGET = ITEMS.registerItem("uranium_nugget", UraniumNugget::new);
    public static final DeferredItem<Item> URANINITE = ITEMS.registerItem("uraninite", Uraninite::new);
    public static final DeferredItem<Item> YELLOWCAKE = ITEMS.registerItem("yellowcake", Yellowcake::new);
}
