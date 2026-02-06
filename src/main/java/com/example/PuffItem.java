package com.example;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleType;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.UseAction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.Arrays;

public class PuffItem extends Item {
    public PuffItem(Settings settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {

        FoodComponent foodComponent = stack.get(DataComponentTypes.FOOD);

        if (foodComponent != null) {
            System.out.println(foodComponent.effects());
            for (FoodComponent.StatusEffectEntry entry : foodComponent.effects()) {
                if (world.random.nextFloat() < entry.probability()) {
                    // si ya déjà nausée on met blindness
                    if(entry.effect().getEffectType().equals(StatusEffects.NAUSEA)) {
                        if(user.hasStatusEffect(StatusEffects.NAUSEA)) {
                            user.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 500, 2));
                        }
                    }

                    // on met tout le reste sinon blindness proc en boucle
                    user.addStatusEffect(entry.effect());
                }
            }
        }

        if(world.isClient) {
            Vec3d eyePos = user.getEyePos();

            Vec3d lookDirection = user.getRotationVec(1.0F);

            for (int i = 0; i < 20; i++) {
                world.addParticle(
                        ParticleTypes.CAMPFIRE_COSY_SMOKE,
                        eyePos.x + lookDirection.x,
                        eyePos.y + lookDirection.y,
                        eyePos.z + lookDirection.z,
                        lookDirection.x * 0.11 + (Math.random() - 0.5) * 0.05,
                        lookDirection.y * 0.11 + (Math.random() - 0.5) * 0.05,
                        lookDirection.z * 0.11 + (Math.random() - 0.5) * 0.05
                );
            }
        }

        if(!world.isClient) {
            if (user instanceof PlayerEntity player) {
                stack.damage(1, user, LivingEntity.getSlotForHand(user.getActiveHand()));
            }
        }

        return stack;
    }


    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.DRINK;
    }


    // chaque frame où l'objet est utilisé
    //@Override
    // public ItemStack usageTick(ItemStack stack) {

    // }


    // effet d'enchantement brillant
    // @Override
    // public boolean hasGlint(ItemStack stack) {
    //    return true;
    // }
}
