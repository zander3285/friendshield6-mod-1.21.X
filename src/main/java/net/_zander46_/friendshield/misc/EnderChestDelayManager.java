package net._zander46_.friendshield.misc;

import net.minecraft.block.Blocks;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.entity.mob.PiglinBrain;
import net.minecraft.inventory.EnderChestInventory;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.stat.Stats;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.HashMap;
import java.util.UUID;

import static net.minecraft.text.Text.translatable;

public class EnderChestDelayManager {
    private static final HashMap<UUID, EnderWaitData> pendingPlayers = new HashMap<>();

    record EnderWaitData(int ticks, BlockPos pos) {}

    public static void startDelay(ServerPlayerEntity player, BlockPos pos) {
        pendingPlayers.put(player.getUuid(), new EnderWaitData(60, pos));
        playNoteSound(player, 0.85f);
    }

    public static boolean isWaiting(ServerPlayerEntity player) {
        return pendingPlayers.containsKey(player.getUuid());
    }

    public static void playerTick(ServerPlayerEntity player) {
        EnderWaitData data = pendingPlayers.get(player.getUuid());
        if (data == null) return;

        int ticksLeft = data.ticks() - 1;
        BlockPos pos = data.pos();

        // В 1.21.11 строгие требования к текстам, собираем через билдер/литералы с форматированием
//        if (ticksLeft == 60) {
//            sendActionBar(player, "[РКН]: Соединение с защищенным шлюзом...", Formatting.RED, Formatting.WHITE);
//            playNoteSound(player, 0.85f);
//        } else
            if (ticksLeft == 40) {
            sendActionBar(player, "[РКН]: Поиск зарубежных модификаций в инвентаре...", Formatting.RED, Formatting.YELLOW);
            playNoteSound(player, 1.15f);
        } else if (ticksLeft == 20) {
            sendActionBar(player, "[РКН]: Проверка завершена успешно. Приятного пользования!", Formatting.RED, Formatting.GREEN);
            playNoteSound(player, 1.5f);
        } else if (ticksLeft <= 0) {
            // Открываем сундук
            openEnderChest(player, pos); // Передаем сохраненную позицию
            pendingPlayers.remove(player.getUuid());
            return;
        }

        pendingPlayers.put(player.getUuid(), new EnderWaitData(ticksLeft, pos));
    }

    private static void sendActionBar(ServerPlayerEntity player, String message, Formatting prefixColor, Formatting textColor) {
        // Разделяем префикс [РКН] и остальной текст для красивого окрашивания без знака §
        Text text = Text.literal("[РКН]: ").formatted(prefixColor)
                .append(Text.literal(message.replace("[РКН]: ", "")).formatted(textColor));

        player.sendMessage(text, true); // true отправляет в экшенбар
    }

    private static void openEnderChest(ServerPlayerEntity player, BlockPos pos) {
        // Получаем инвентарь эндер-сундука самого игрока
        EnderChestInventory enderChestInv = player.getEnderChestInventory();
        ServerWorld serverWorld = player.getEntityWorld();
        Text CONTAINER_NAME = Text.translatable("container.enderchest");

        // Вручную создаем фабрику экрана, передавая туда инвентарь (3 строки, т.е. GENERIC_9X3)
        if (serverWorld.getBlockEntity(pos) instanceof EnderChestBlockEntity enderChestBlockEntity) {
            enderChestInv.setActiveBlockEntity(enderChestBlockEntity);
        }
        //enderChestInv.setActiveBlockEntity(enderChestBlockEntity);
        player.openHandledScreen(
                new SimpleNamedScreenHandlerFactory(
                        (syncId, playerInventory, playerx) -> GenericContainerScreenHandler.createGeneric9x3(syncId, playerInventory, enderChestInv), CONTAINER_NAME
                )
        );
        player.incrementStat(Stats.OPEN_ENDERCHEST);
        PiglinBrain.onGuardedBlockInteracted(serverWorld, player, true);

        player.incrementStat(Stats.OPEN_ENDERCHEST);
    }

    private static void playNoteSound(ServerPlayerEntity player, float pitch) {
        // Проигрываем звук лично игроку в категории RECORDS или BLOCKS
        // SoundEvents.BLOCK_NOTE_BLOCK_HARP — классический инструмент нотного блока
        player.getEntityWorld().playSound(
                null,                           // null означает, что звук услышат все вокруг (или только этот игрок, если слать пакет)
                player.getX(), player.getY(), player.getZ(), // Координаты источника звука (у головы игрока)
                SoundEvents.BLOCK_NOTE_BLOCK_HARP.value(), // Получаем сам звук
                SoundCategory.BLOCKS,            // Категория настроек звука
                1.0f,                           // Громкость (от 0.0 до 1.0)
                pitch                           // Тональность (высота звука от 0.5 до 2.0)
        );
    }
}