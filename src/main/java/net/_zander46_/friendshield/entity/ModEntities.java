package net._zander46_.friendshield.entity;

import net._zander46_.friendshield.FriendShield;
import net._zander46_.friendshield.entity.custom.RknChanEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEntities  {
    private static final Identifier RKN_CHAN_ID = Identifier.of(FriendShield.MOD_ID, "rkn_chan");


    public static final EntityType<RknChanEntity> RKN_CHAN = Registry.register(Registries.ENTITY_TYPE,
            RKN_CHAN_ID,
            EntityType.Builder.create(RknChanEntity::new, SpawnGroup.MISC).dimensions(1f, 2f).build(RKN_CHAN_ID.toString()));

    public static void registerModEntities() {
        FriendShield.LOGGER.info("Registering Mod Entities for " + FriendShield.MOD_ID);
    }
}
