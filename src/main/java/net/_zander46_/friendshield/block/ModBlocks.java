package net._zander46_.friendshield.block;

import net._zander46_.friendshield.FriendShield;
import net._zander46_.friendshield.block.custom.VpnBlock;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModBlocks {
    public static final Block VPN_BLOCK = registerBlock("vpn_block",
            properties -> new VpnBlock(properties.nonOpaque()));

    private static Block registerBlock(String name, Function<AbstractBlock.Settings, Block> function) {
        Block toRegister = function.apply(AbstractBlock.Settings.create());
        registerBlockItem(name, toRegister);
        return Registry.register(Registries.BLOCK, Identifier.of(FriendShield.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(FriendShield.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks() {
        FriendShield.LOGGER.info("Registering Mod Blocks for " + FriendShield.MOD_ID);
    }
}
