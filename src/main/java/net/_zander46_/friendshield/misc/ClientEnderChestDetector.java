package net._zander46_.friendshield.misc;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.inventory.Inventory;
import net.minecraft.text.TranslatableTextContent;

@Environment(EnvType.CLIENT)
public class ClientEnderChestDetector {

    public static boolean isClientEnderChest(Inventory inventory) {
        // У Эндер-сундука ровно 27 слотов. Инвентарь игрока (36) отсекается сразу.
        if (inventory == null || inventory.size() != 27) return false;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null && client.currentScreen != null && client.currentScreen.getTitle() != null) {
            // Проверяем, что окно называется "container.enderchest"
            if (client.currentScreen.getTitle().getContent() instanceof TranslatableTextContent translatable) {
                return translatable.getKey().equals("container.enderchest");
            }
        }
        return false;
    }
}
