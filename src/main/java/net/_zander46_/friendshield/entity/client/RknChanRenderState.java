package net._zander46_.friendshield.entity.client;

import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.AnimationState;

public class RknChanRenderState extends LivingEntityRenderState {
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState walkingAnimationState = new AnimationState();
    public final AnimationState attackingAnimationState = new AnimationState();
    public final AnimationState slamingAnimationState = new AnimationState();
    public final AnimationState spiningAnimationState = new AnimationState();
    public final AnimationState summoningAnimationState = new AnimationState();
}
