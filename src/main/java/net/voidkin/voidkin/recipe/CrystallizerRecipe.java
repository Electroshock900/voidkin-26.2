package net.voidkin.voidkin.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.voidkin.voidkin.recipe.recipeinput.CrystallizerRecipeInput;

public record CrystallizerRecipe(Ingredient inputItem, ItemStackTemplate output) implements Recipe<CrystallizerRecipeInput> {
    public static final MapCodec<CrystallizerRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Ingredient.CODEC.fieldOf("ingredient").forGetter(CrystallizerRecipe::inputItem),
                    ItemStackTemplate.CODEC.fieldOf("result").forGetter(CrystallizerRecipe::output)
            ).apply(instance, CrystallizerRecipe::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, CrystallizerRecipe> STREAM_CODEC =
            StreamCodec.composite(
                    Ingredient.CONTENTS_STREAM_CODEC,
                    CrystallizerRecipe::inputItem,

                    ItemStackTemplate.STREAM_CODEC,
                    CrystallizerRecipe::output,

                    CrystallizerRecipe::new);


    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> list = NonNullList.create();
        list.add(inputItem);
        return list;
    }

    @Override
    public boolean matches(CrystallizerRecipeInput crystallizerRecipeInput, Level level) {
        if(level.isClientSide()) {
            return false;
        }

        return inputItem.test(crystallizerRecipeInput.getItem(0));
    }

    @Override
    public boolean showNotification() {
        return false;
    }

    @Override
    public String group() {
        return "Crystallizing";
    }


    @Override
    public ItemStack assemble(CrystallizerRecipeInput crystallizerRecipeInput) {
        return output.create().copy();
    }

    @Override
    public RecipeSerializer<? extends Recipe<CrystallizerRecipeInput>> getSerializer() {
        return ModRecipes.CRYSTALLIZER_SERIALIZER.get();
    }

    @Override
    public RecipeType<? extends Recipe<CrystallizerRecipeInput>> getType() {
        return ModRecipes.CRYSTALLIZER_TYPE.get();
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.CRAFTING_MISC;
    }


}