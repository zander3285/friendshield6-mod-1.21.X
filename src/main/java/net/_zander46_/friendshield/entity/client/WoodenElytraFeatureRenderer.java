package net._zander46_.friendshield.entity.client;

import net._zander46_.friendshield.FriendShield;
import net._zander46_.friendshield.item.ModItems;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.ElytraEntityModel;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.EntityModelLoader;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;

public class WoodenElytraFeatureRenderer<T extends LivingEntity, M extends EntityModel<T>> extends FeatureRenderer<T, M> {
    private static final Identifier TEXTURE = Identifier.of(FriendShield.MOD_ID,
            "textures/entity/equipment/wings/wooden_elytra.png");
    private final ElytraEntityModel<T> wings;

    public WoodenElytraFeatureRenderer(FeatureRendererContext<T, M> context, EntityModelLoader models) {
        super(context);
        this.wings = new ElytraEntityModel<>(models.getModelPart(EntityModelLayers.ELYTRA));
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertices, int light, T entity,
                       float limbAngle, float limbDistance, float tickDelta, float age, float headYaw, float headPitch) {
        ItemStack chest = entity.getEquippedStack(EquipmentSlot.CHEST);
        if (!chest.isOf(ModItems.WOODEN_ELYTRA)) return;

        matrices.push();
        matrices.translate(0.0F, 0.0F, 0.125F);
        getContextModel().copyStateTo(wings);
        wings.setAngles(entity, limbAngle, limbDistance, age, headYaw, headPitch);
        wings.render(matrices, ItemRenderer.getArmorGlintConsumer(vertices, RenderLayer.getArmorCutoutNoCull(TEXTURE),
                chest.hasGlint()), light, OverlayTexture.DEFAULT_UV);
        matrices.pop();
    }
}
