package com.gaiaryde.magicofgaiar.item;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownSplashPotion;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class PoisonScepterItem extends Item {

    public PoisonScepterItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!world.isClientSide()) {
            Vec3 look = player.getLookAngle();
            Vec3 pos = player.getEyePosition();

            // Création de la splash potion de poison
            ItemStack potionStack = new ItemStack(Items.SPLASH_POTION);
            PotionContents contents = new PotionContents(
                    java.util.Optional.empty(),
                    java.util.Optional.empty(),
                    List.of(new MobEffectInstance(MobEffects.POISON, 100, 0)),
                    java.util.Optional.empty()
            );
            potionStack.set(net.minecraft.core.component.DataComponents.POTION_CONTENTS, contents);

            ThrownSplashPotion potion = new ThrownSplashPotion(world, player, potionStack);
            potion.setPos(
                    pos.x + look.x * 1.5,
                    pos.y + look.y * 1.5,
                    pos.z + look.z * 1.5
            );
            potion.shoot(look.x, look.y, look.z, 1.5F, 0F);

            world.addFreshEntity(potion);
            player.getCooldowns().addCooldown(stack, 40);
        }

        return InteractionResult.SUCCESS;
    }
}