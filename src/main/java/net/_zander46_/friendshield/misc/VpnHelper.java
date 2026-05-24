package net._zander46_.friendshield.misc;

import net._zander46_.friendshield.block.ModBlocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class VpnHelper {
    public static boolean isVpnNearby(World world, BlockPos pos) {
        int radius = 20;
        BlockPos start = pos.add(-radius, -radius, -radius);
        BlockPos end = pos.add(radius, radius, radius);

        for (BlockPos currentPos : BlockPos.iterate(start, end)) {
            if (world.getBlockState(currentPos).isOf(ModBlocks.VPN_BLOCK)) {
                return true;
            }
        }
        return false;
    }
}
