package com.liuxss.lxatomic.common.block;

import com.liuxss.lxatomic.common.utility.GeneralClass;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.state.BlockState;

public class UraniniteOre extends DropExperienceBlock {
    public UraniniteOre(IntProvider xpRange, Properties properties) {
        super(xpRange, properties);
    }

    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        super.animateTick(state, level, pos, random);

        if (level.isClientSide() && random.nextInt(2) == 0) {
            GeneralClass.spawnParticles(level, pos, 0xD2B724);
        }
    }
}