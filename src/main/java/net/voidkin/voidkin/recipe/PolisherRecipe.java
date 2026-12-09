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
import net.voidkin.voidkin.recipe.recipeinput.PolisherRecipeInput;

public record PolisherRecipe(Ingredient inputItem, ItemStackTemplate output) implements Recipe<PolisherRecipeInput> {
    public static final MapCodec<PolisherRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Ingredient.CODEC.fieldOf("ingredient").forGetter(PolisherRecipe::inputItem),
                    ItemStackTemplate.CODEC.fieldOf("result").forGetter(PolisherRecipe::output)
            ).apply(instance, PolisherRecipe::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, PolisherRecipe> STREAM_CODEC =
            StreamCodec.composite(
                    Ingredient.CONTENTS_STREAM_CODEC,
                    PolisherRecipe::inputItem,

                    ItemStackTemplate.STREAM_CODEC,
                    PolisherRecipe::output,

                    PolisherRecipe::new);


    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> list = NonNullList.create();
        list.add(inputItem);
        return list;
    }

    @Override
    public boolean matches(PolisherRecipeInput pInput, Level pLevel) {
        if(pLevel.isClientSide()){
            return false;
        }

        return inputItem.test(pInput.getItem(0));
    }

    @Override
    public ItemStack assemble(PolisherRecipeInput pInput) {
        return output.create().copy();
    }

    @Override
    public boolean showNotification() {
        return false;
    }

    @Override
    public String group() {
        return "Polishing";
    }


    @Override
    public RecipeSerializer<? extends Recipe<PolisherRecipeInput>> getSerializer() {
        return ModRecipes.POLISHER_SERIALIZER.get();
    }

    @Override
    public RecipeType<? extends Recipe<PolisherRecipeInput>> getType() {
        return ModRecipes.POLISHER_TYPE.get();
    }

    @Override
    public PlacementInfo placementInfo() {
        return null;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return null;
    }

}
