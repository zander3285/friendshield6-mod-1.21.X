package net._zander46_.friendshield.entity.client;

import net._zander46_.friendshield.FriendShield;
import net._zander46_.friendshield.entity.custom.RknChanEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class RknChanRenderer extends MobEntityRenderer<RknChanEntity, RknChanRenderState, RknChanModel> {
    public RknChanRenderer(EntityRendererFactory.Context context) {
        super(context, new RknChanModel(context.getPart(RknChanModel.RKN_CHAN)), 0.5f);
    }

    @Override
    public Identifier getTexture(RknChanRenderState state) {
        return Identifier.of(FriendShield.MOD_ID, "textures/entity/rkn_chan/rkn_chan.png");
    }

    @Override
    public RknChanRenderState createRenderState() {
        return new RknChanRenderState();
    }

    // ВАЖНО: Метод для переноса стейтов анимации из логики (Server/Client tick) в рендер
    @Override
    public void updateRenderState(RknChanEntity entity, RknChanRenderState state, float tickDelta) {
        super.updateRenderState(entity, state, tickDelta);

        state.idleAnimationState.copyFrom(entity.idleAnimationState);
        state.walkingAnimationState.copyFrom(entity.walkingAnimationState);
        state.attackingAnimationState.copyFrom(entity.attackingAnimationState);
        state.slamingAnimationState.copyFrom(entity.slamingAnimationState);
        state.spiningAnimationState.copyFrom(entity.spiningAnimationState);
        state.summoningAnimationState.copyFrom(entity.summoningAnimationState);
    }
}
