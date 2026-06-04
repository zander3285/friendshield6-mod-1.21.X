package net._zander46_.friendshield.entity;

import net._zander46_.friendshield.FriendShield;
import net._zander46_.friendshield.entity.custom.RknChanEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModEntities  {
    private static final RegistryKey<EntityType<?>> RKN_CHAN_KEY =
            RegistryKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(FriendShield.MOD_ID, "rkn_chan"));


    public static final EntityType<RknChanEntity> RKN_CHAN = Registry.register(Registries.ENTITY_TYPE,
            Identifier.of(FriendShield.MOD_ID, "rkn_chan"),
            EntityType.Builder.create(RknChanEntity::new, SpawnGroup.MISC).dimensions(1f, 2f).build(RKN_CHAN_KEY));

    public static void registerModEntities() {
        FriendShield.LOGGER.info("Registering Mod Entities for " + FriendShield.MOD_ID);
    }
}
