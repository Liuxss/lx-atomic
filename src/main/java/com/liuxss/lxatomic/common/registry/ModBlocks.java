package com.liuxss.lxatomic.common.registry;

import com.liuxss.lxatomic.LXsAtomic;
import com.liuxss.lxatomic.common.block.DeepslateUraniniteOre;
import com.liuxss.lxatomic.common.block.OreCrusher;
import com.liuxss.lxatomic.common.block.UraniniteOre;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(LXsAtomic.MODID);

    public static final DeferredBlock<DeepslateUraniniteOre> DEEPSLATE_URANINITE_ORE = BLOCKS.registerBlock(
            "deepslate_uraninite_ore", props -> new DeepslateUraniniteOre(UniformInt.of(3, 7), props
                    .mapColor(MapColor.DEEPSLATE).strength(4.5F, 3.0F).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops())
    );

    public static final DeferredBlock<UraniniteOre> URANINITE_ORE = BLOCKS.registerBlock(
            "uraninite_ore",props -> new UraniniteOre(UniformInt.of(3, 7), props
                    .mapColor(MapColor.STONE).strength(3.0F, 3.0F).requiresCorrectToolForDrops())
    );

    public static final DeferredBlock<OreCrusher> ORE_CRUSHER = BLOCKS.registerBlock(
            "ore_crusher", props -> new OreCrusher(props
                    .mapColor(MapColor.STONE).requiresCorrectToolForDrops().noOcclusion())
    );
}
