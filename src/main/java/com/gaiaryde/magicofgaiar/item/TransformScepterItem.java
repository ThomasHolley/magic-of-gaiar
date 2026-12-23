package com.gaiaryde.magicofgaiar.item;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.entity.projectile.ProjectileUtil;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class TransformScepterItem extends Item {

    public TransformScepterItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!world.isClientSide()) {
            Vec3 start = player.getEyePosition();
            Vec3 look = player.getLookAngle();
            Vec3 end = start.add(look.scale(20.0));

            Entity target = null;
            double closestDist = 20.0;

            for (Entity entity : world.getEntities(player, player.getBoundingBox().expandTowards(look.scale(10.0)).inflate(1.0))) {
                if (entity.equals(player)) continue;
                AABB box = entity.getBoundingBox().inflate(0.3);
                var result = box.clip(start, end);
                if (result.isPresent()) {
                    double dist = start.distanceTo(result.get());
                    if (dist < closestDist) {
                        closestDist = dist;
                        target = entity;
                    }
                }
            }

            if (target != null) {
                Pig pig = new Pig(EntityType.PIG, world);
                pig.setPos(target.getX(), target.getY(), target.getZ());
                world.addFreshEntity(pig);
                target.discard();
                player.getCooldowns().addCooldown(stack, 30);
            }
        }

        return InteractionResult.SUCCESS;
    }
}