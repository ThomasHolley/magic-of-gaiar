package com.gaiaryde.magicofgaiar.item;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.EntityType;

public class IceScepterItem extends Item {

    public IceScepterItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!world.isClientSide()) {
            ServerLevel serverLevel = (ServerLevel) world;

            Vec3 look = player.getLookAngle();
            Vec3 pos = player.getEyePosition();

            Snowball snowball = new Snowball(EntityType.SNOWBALL, world);
            snowball.setOwner(player);
            snowball.setPos(
                    pos.x + look.x * 1.5,
                    pos.y + look.y * 1.5,
                    pos.z + look.z * 1.5
            );
            snowball.shoot(look.x, look.y, look.z, 1.5F, 0F);

            world.addFreshEntity(snowball);
            player.getCooldowns().addCooldown(stack, 5);
        }

        return InteractionResult.SUCCESS;
    }
}