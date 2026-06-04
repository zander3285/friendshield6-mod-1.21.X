package net._zander46_.friendshield;

import net._zander46_.friendshield.entity.ModEntities;
import net._zander46_.friendshield.entity.client.RknChanModel;
import net._zander46_.friendshield.entity.client.RknChanRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class FriendShieldClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(RknChanModel.RKN_CHAN, RknChanModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.RKN_CHAN, RknChanRenderer::new);
    }
}
