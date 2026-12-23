package com.gaiaryde.magicofgaiar.item;

import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class LightningScepterItem extends Item {

    public LightningScepterItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!world.isClientSide()) {
            HitResult hit = player.pick(50.0, 1.0F, false);

            if (hit.getType() == HitResult.Type.BLOCK) {
                BlockHitResult blockHit = (BlockHitResult) hit;
                Vec3 pos = Vec3.atBottomCenterOf(blockHit.getBlockPos());

                LightningBolt lightning = new LightningBolt(EntityType.LIGHTNING_BOLT, world);
                lightning.setPos(pos.x, pos.y, pos.z);
                world.addFreshEntity(lightning);

                player.getCooldowns().addCooldown(stack, 30);
            }
        }

        return InteractionResult.SUCCESS;
    }
}