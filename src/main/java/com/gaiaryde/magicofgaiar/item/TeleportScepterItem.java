package com.gaiaryde.magicofgaiar.item;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class TeleportScepterItem extends Item {

    public TeleportScepterItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!world.isClientSide()) {
            Vec3 look = player.getLookAngle();
            Vec3 pos = player.getEyePosition();

            ThrownEnderpearl pearl = new ThrownEnderpearl(EntityType.ENDER_PEARL, world);
            pearl.setOwner(player);
            pearl.setPos(
                    pos.x + look.x * 1.5,
                    pos.y + look.y * 1.5,
                    pos.z + look.z * 1.5
            );
            pearl.shoot(look.x, look.y, look.z, 1.5F, 0F);

            world.addFreshEntity(pearl);
            player.getCooldowns().addCooldown(stack, 40);
        }

        return InteractionResult.SUCCESS;
    }
}