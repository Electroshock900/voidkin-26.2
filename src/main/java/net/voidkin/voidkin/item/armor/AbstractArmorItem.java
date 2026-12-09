package net.voidkin.voidkin.item.armor;

import com.google.common.collect.Multimap;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.*;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Function;

/**
 * basic armor item.
 */
public abstract class AbstractArmorItem extends Item {

    public AbstractArmorItem(Properties pProperties) {
        super(pProperties);
    }

    /*public static boolean isFullSetActive(LivingEntity living, Holder<ArmorMaterial> materials) {
        if (living == null) {
            return false;
        }
        Item head = living.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof Item armorItem ? armorItem : null;
        Item chestPlate = living.getItemBySlot(EquipmentSlot.CHEST).getItem();
        Item chest;
        if (chestPlate instanceof AirItem) {
            return false;
        } else {
            chest = (Item) living.getItemBySlot(EquipmentSlot.CHEST).getItem();
        }
        Item legs = living.getItemBySlot(EquipmentSlot.LEGS).getItem() instanceof Item armorItem ? armorItem : null;
        Item feet = living.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof Item armorItem ? armorItem : null;
        return (head != null && legs != null && feet != null) && (head.argetMaterial() == materials && chest.getMaterial() == materials && legs.getMaterial() == materials && feet.getMaterial() == materials);
    }
*/
    public Multimap<Attribute, AttributeModifier> getAttributeMods(EquipmentSlot slot) {return null;}

    //region display / model

    /**
     * creates a custom texture for your armor in
     * <br>{@code <nameSpace>:textures/models/armor/custom/<id>.png}
     */
    public static Identifier makeCustomTextureLocation(String nameSpace, String id) {
        return Identifier.fromNamespaceAndPath(nameSpace, "textures/models/armor/custom/" + id + ".png");
    }


}
