package net.voidkin.voidkin.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.FluidTagsProvider;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.fluid.ModFluids;
import net.voidkin.voidkin.util.ModTags;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModFluidTagGenerator extends FluidTagsProvider {
    public ModFluidTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, String modId) {
        super(output, provider, Voidkin.MODID);
    }
    public ModFluidTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        super(output, provider, Voidkin.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        this.tag(ModTags.Fluids.VOID_FLUIDS).add(ModFluids.getRK(ModFluids.SOURCE_ENDER_BLOOD.get()), ModFluids.getRK(ModFluids.FLOWING_ENDER_BLOOD.get()));
        this.tag(ModTags.Fluids.DEITY_FLUIDS).add(ModFluids.getRK(ModFluids.SOURCE_DEITY_BLOOD.get()), ModFluids.getRK(ModFluids.FLOWING_DEITY_BLOOD.get()));
        this.tag(ModTags.Fluids.BLOOD_FLUIDS).add(ModFluids.getRK(ModFluids.SOURCE_BLOOD.get()), ModFluids.getRK(ModFluids.FLOWING_BLOOD.get()));

        //this.tag(FluidTags.LAVA).add(new Fluid[]{Fluids.LAVA, Fluids.FLOWING_LAVA});
    }
}
