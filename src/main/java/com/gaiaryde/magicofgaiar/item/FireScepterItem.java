package com.gaiaryde.magicofgaiar.item;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class FireBombScepterItem extends Item {

    public FireBombScepterItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!world.isClientSide()) {
            ServerLevel serverLevel = (ServerLevel) world;

            Vec3 look = player.getLookAngle();
            Vec3 pos = player.getEyePosition();

            LargeFireball  fireball = new LargeFireball (
                    serverLevel,
                    player,
                    look,
                    1
            );

            fireball.setPos(
                    pos.x + look.x * 1.5,
                    pos.y + look.y * 1.5,
                    pos.z + look.z * 1.5
            );

            serverLevel.addFreshEntity(fireball);

            player.getCooldowns().addCooldown(stack, 20);
        }

        return InteractionResult.SUCCESS;
    }
}