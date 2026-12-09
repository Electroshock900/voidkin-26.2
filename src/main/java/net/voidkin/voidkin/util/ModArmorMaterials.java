package net.voidkin.voidkin.util;

import com.google.common.collect.Maps;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Util;
import net.minecraft.world.item.*;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.voidkin.voidkin.Voidkin;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.crafting.Ingredient;
import net.voidkin.voidkin.item.ModItems;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class ModArmorMaterials{
    public static final ResourceKey<? extends Registry<EquipmentAsset>> ROOT_ID = ResourceKey.createRegistryKey(Identifier.withDefaultNamespace("equipment_asset"));

    public static final ResourceKey<EquipmentAsset> AMETHYST_KEY = ResourceKey.create(ROOT_ID, Identifier.fromNamespaceAndPath(Voidkin.MODID, "amethyst"));
    public static final ResourceKey<EquipmentAsset> DARK_KEY = ResourceKey.create(ROOT_ID, Identifier.fromNamespaceAndPath(Voidkin.MODID, "dark"));
    public static final ResourceKey<EquipmentAsset> BLOOD_KEY = ResourceKey.create(ROOT_ID, Identifier.fromNamespaceAndPath(Voidkin.MODID, "blood"));
    public static final ResourceKey<EquipmentAsset> CACTUS_KEY = ResourceKey.create(ROOT_ID, Identifier.fromNamespaceAndPath(Voidkin.MODID, "cactus"));


    public static final ArmorMaterial AMETHYST = new ArmorMaterial(27,
            makeDefense(3, 6, 8, 3, 10),
            19, SoundEvents.ARMOR_EQUIP_COPPER,
            3.0F, 0.1F,
            ModTags.Items.AMETHYST_REPAIRABLE, AMETHYST_KEY);

    public static final ArmorMaterial DARK = new ArmorMaterial(1300,
            makeDefense( 8, 10, 13, 8,20),
            22,
            SoundEvents.ARMOR_EQUIP_NETHERITE,
            4.20F, 2.6F,
            ModTags.Items.ABYSSAL_REPAIRABLE, DARK_KEY);

    public static final ArmorMaterial BLOOD = new ArmorMaterial(1000,
            makeDefense( 8, 10, 13, 8,12),
            22, SoundEvents.ARMOR_EQUIP_GENERIC,
            4.20F, 2.6F,
            ModTags.Items.BLOOD_REPAIRABLE, BLOOD_KEY);

    public static final ArmorMaterial CACTUS = new ArmorMaterial(1000,
            makeDefense( 6, 7, 8, 6, 10),
            22, SoundEvents.ARMOR_EQUIP_GENERIC,
            2.0F, 1.3F,
            ModTags.Items.CACTUS, CACTUS_KEY);


    private static Map<ArmorType, Integer> makeDefense(int boots, int legs, int chest, int helm, int body) {
        return Maps.newEnumMap(
                Map.of(ArmorType.BOOTS, boots, ArmorType.LEGGINGS, legs, ArmorType.CHESTPLATE, chest, ArmorType.HELMET, helm, ArmorType.BODY, body)
        );
    }
}
