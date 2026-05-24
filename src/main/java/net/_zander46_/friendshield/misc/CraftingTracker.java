package net._zander46_.friendshield.misc;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class CraftingTracker {
    // ThreadLocal гарантирует, что каждый процесс игры получит свои независимые данные
    private static final ThreadLocal<World> CURRENT_WORLD = new ThreadLocal<>();
    private static final ThreadLocal<BlockPos> CURRENT_POS = new ThreadLocal<>();

    public static void setContext(World world, BlockPos pos) {
        CURRENT_WORLD.set(world);
        CURRENT_POS.set(pos);
    }

    public static void clearContext() {
        CURRENT_WORLD.remove();
        CURRENT_POS.remove();
    }

    /**
     * Возвращает true, если VPN-блок находится рядом с местом крафта.
     */
    public static boolean isVpnActive() {
        World world = CURRENT_WORLD.get();
        BlockPos pos = CURRENT_POS.get();

        // Если контекст неизвестен (например, рецепты сканирует мод REI/JEI)
        if (world == null || pos == null) {
            // Возвращаем false. В меню рецептов игрок по умолчанию будет видеть ваше Painted Apple.
            return false;
        }

        return VpnHelper.isVpnNearby(world, pos);
    }
}
