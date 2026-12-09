package net.voidkin.voidkin.item.projectiles;

import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ArrowItem;
import net.voidkin.voidkin.entity.projectiles.Cactus_Spine;
import net.voidkin.voidkin.entity.projectiles.Cactus_Spine;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;

public class Cactus_Spine_Item extends ArrowItem {
    public Cactus_Spine_Item(Properties properties) {
        super(properties);
    }
    public AbstractArrow createArrow(Level world, ItemStack stack, LivingEntity shooter, @Nullable ItemStack weapon){
        return new Cactus_Spine(world, shooter, stack.copyWithCount(1), weapon);
    }

    @Override
    public Projectile asProjectile(Level world, Position pos, ItemStack stack, Direction direction) {
        AbstractArrow spine = new Cactus_Spine(world, pos.x(), pos.y(), pos.z(), stack.copyWithCount(1),null);
        spine.pickup = AbstractArrow.Pickup.ALLOWED;
        return spine;
    }


    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 72000;
    }


}
