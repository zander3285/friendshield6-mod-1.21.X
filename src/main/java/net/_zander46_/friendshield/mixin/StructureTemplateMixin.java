package net._zander46_.friendshield.mixin;

import net._zander46_.friendshield.FriendShield;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(StructureTemplate.class)
public abstract class StructureTemplateMixin {
    @ModifyArg(method = "spawnEntities", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/structure/StructureTemplate;getEntity(Lnet/minecraft/world/ServerWorldAccess;Lnet/minecraft/nbt/NbtCompound;)Ljava/util/Optional;"),
            index = 1)
    private NbtCompound friendshield$moveTowerFrameAnchor(NbtCompound nbt) {
        if ("minecraft:item_frame".equals(nbt.getString("id"))
                && (FriendShield.MOD_ID + ":aria_bass_music_disc").equals(nbt.getCompound("Item").getString("id"))) {
            // 1.21.1 offsets Pos but leaves the saved attachment coordinates unchanged.
            NbtList pos = nbt.getList("Pos", NbtElement.DOUBLE_TYPE);
            nbt.putInt("TileX", MathHelper.floor(pos.getDouble(0)));
            nbt.putInt("TileY", MathHelper.floor(pos.getDouble(1)));
            nbt.putInt("TileZ", MathHelper.floor(pos.getDouble(2)));
        }
        return nbt;
    }
}
