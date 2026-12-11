package net.voidkin.voidkin.item.armor;

import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.util.ModArmorMaterials;

import javax.annotation.Nullable;

public class AbyssArmorItem extends Item {
    private static final Identifier TEXTURE_LOCATION = makeCustomTextureLocation(Voidkin.MODID, "abyss_armor");
    public AbyssArmorItem(Properties properties) {
        super(properties.rarity(Rarity.RARE));
    }

    @Override
    public ItemEnchantments getAllEnchantments(ItemStack stack, HolderLookup.RegistryLookup<Enchantment> lookup) {
        stack.enchant(lookup.get(Enchantments.THORNS).get(),5);
        stack.enchant(lookup.get(Enchantments.PROJECTILE_PROTECTION).get(),5);
        return super.getAllEnchantments(stack, lookup);
    }
    public static Identifier makeCustomTextureLocation(String nameSpace, String id) {
        return Identifier.fromNamespaceAndPath(nameSpace, "textures/models/armor/custom/" + id + ".png");
    }

}
