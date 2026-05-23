package net._zander46_.friendshield.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.inventory.EnderChestInventory;
import net.minecraft.inventory.Inventory;

public class EnderChestDetector {

    public static boolean isEnderChest(Inventory inventory) {
        // 1. Серверная проверка (надежная как швейцарские часы)
        if (inventory instanceof EnderChestInventory) {
            return true;
        }

        // 2. Клиентская проверка (именно она убивает визуальный "прыжок")
        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
            return ClientEnderChestDetector.isClientEnderChest(inventory);
        }

        return false;
    }
}
