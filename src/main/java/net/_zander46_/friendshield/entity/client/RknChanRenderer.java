package net._zander46_.friendshield.entity.client;

import net._zander46_.friendshield.FriendShield;
import net._zander46_.friendshield.entity.custom.RknChanEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;

public class RknChanRenderer extends MobEntityRenderer<RknChanEntity, RknChanModel> {
    public RknChanRenderer(EntityRendererFactory.Context context) {
        super(context, new RknChanModel(context.getPart(RknChanModel.RKN_CHAN)), 0.5f);
    }

    @Override
    public Identifier getTexture(RknChanEntity entity) {
        return Identifier.of(FriendShield.MOD_ID, "textures/entity/rkn_chan/rkn_chan.png");
    }
}
