package net._zander46_.friendshield.item;

import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.consume.ApplyEffectsConsumeEffect;

import java.util.List;

import static net.minecraft.component.type.ConsumableComponents.food;

public class ModConsumableComponents {
    public static final ConsumableComponent PAINTED_APPLE = food()
            .consumeEffect(
                    new ApplyEffectsConsumeEffect(
                            List.of(new StatusEffectInstance(StatusEffects.REGENERATION, 100, 0),
                                    new StatusEffectInstance(StatusEffects.ABSORPTION, 1200, 0),
                                    new StatusEffectInstance(StatusEffects.NAUSEA, 300, 4))
                    )
            )
            .consumeEffect(
                    new ApplyEffectsConsumeEffect(
                            new StatusEffectInstance(StatusEffects.POISON, 400, 0), 0.15F))
            .build();
}

