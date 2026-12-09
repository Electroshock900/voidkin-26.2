package net.voidkin.voidkin.item.custom;

import net.minecraft.world.item.Item;
import net.voidkin.voidkin.util.ModToolTiers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class BloodCactusSwordItem extends Item {
    public BloodCactusSwordItem(Properties properties) {
        super(properties.stacksTo(1)   );
    }

    // Fire an arrow and play the animation when releasing the mouse button
    @Override
    public boolean releaseUsing(ItemStack stack, Level level, LivingEntity shooter, int ticksRemaining) {
        if (shooter instanceof Player player) {
            if (stack.getDamageValue() >= stack.getMaxDamage() - 1)
                return false;

            // Add a cooldown so you can't fire rapidly
            player.getCooldowns().addCooldown(this.getDefaultInstance(), 5);

            if (!level.isClientSide()) {
                /*Blood_Spine arrow = new Blood_Spine(level, player);
                arrow.tickCount = 35;
                for(int times = 0; times < 10; ++times) {
                    arrow.shootFromRotation(player, player.getXRot(), player.getYRot(), 0, 1, 1);
                }


                arrow.setBaseDamage(7.5);
                arrow.isNoGravity();

                stack.hurtAndBreak(1, shooter, p -> p.broadcastBreakEvent(shooter.getUsedItemHand()));
                level.addFreshEntity(arrow);
*/
                // Trigger our animation
                // We could trigger this outside of the client-side check if only wanted the animation to play for the shooter
                // But we'll fire it on the server so all nearby players can see it
                //triggerAnim(player.json, GeoItem.getOrAssignId(stack, (ServerLevel)level), "shoot_controller", "shoot");
            }
        }
        return false;
    }


    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 72000;
    }

}
