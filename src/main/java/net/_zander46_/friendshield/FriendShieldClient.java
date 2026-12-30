package net._zander46_.friendshield;

import net._zander46_.friendshield.entity.ModEntities;
import net._zander46_.friendshield.entity.client.RknChanModel;
import net._zander46_.friendshield.entity.client.RknChanRenderer;
import net._zander46_.friendshield.entity.client.WoodenElytraFeatureRenderer;
import net._zander46_.friendshield.item.ModItems;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLoader;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;

public class FriendShieldClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(FriendShield.ElytraRules.ID, (payload, context) ->
                ModCommandManager.setClientElytraRestricted(payload.restricted()));
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) ->
                ModCommandManager.setClientElytraRestricted(false));
        EntityModelLayerRegistry.registerModelLayer(RknChanModel.RKN_CHAN, RknChanModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.RKN_CHAN, RknChanRenderer::new);
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, context) ->
                registerElytra(renderer, helper, context.getModelLoader()));
        LivingEntityFeatureRenderEvents.ALLOW_CAPE_RENDER.register(player ->
                !player.getEquippedStack(EquipmentSlot.CHEST).isOf(ModItems.WOODEN_ELYTRA));
    }

    private static <T extends LivingEntity, M extends EntityModel<T>> void registerElytra(
            LivingEntityRenderer<T, M> renderer,
            LivingEntityFeatureRendererRegistrationCallback.RegistrationHelper helper,
            EntityModelLoader models) {
        helper.register(new WoodenElytraFeatureRenderer<>(renderer, models));
    }
}
