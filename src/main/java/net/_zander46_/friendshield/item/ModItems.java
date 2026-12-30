package net._zander46_.friendshield.item;

import net._zander46_.friendshield.FriendShield;
import net._zander46_.friendshield.sound.ModSounds;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.function.Function;

public class ModItems {

    public static final Item WOODEN_ELYTRA = registerItem("wooden_elytra",
            setting -> new WoodenElytraItem(setting.maxDamage(300)));

    public static final Item ARIA_BASS_MUSIC_DISC = registerItem("aria_bass_music_disc",
            setting -> new Item(setting.jukeboxPlayable(ModSounds.ARIA_BASS_KEY)
                    .maxCount(1)
                    .rarity(Rarity.UNCOMMON)));

    public static final Item PAINTED_APPLE = registerItem("painted_apple",
            setting -> new Item(setting.food(ModFoodComponents.PAINTED_APPLE)));


    private static Item registerItem(String name, Function<Item.Settings, Item> function) {
        return Registry.register(Registries.ITEM, Identifier.of(FriendShield.MOD_ID, name),
                function.apply(new Item.Settings()));
    }

    public static void registerModItems(){
        FriendShield.LOGGER.info("Registering Mod Items for " + FriendShield.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(WOODEN_ELYTRA);
        });
    }
}
