package net.voidkin.voidkin.fluid;

import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.common.SoundAction;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.voidkin.voidkin.Voidkin;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;

import java.util.function.Supplier;

public class ModFluidTypes {
    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, Voidkin.MOD_ID);

    public static final Supplier<FluidType> BLOOD_FLUID_TYPE = FLUID_TYPES.register("blood_fluid",
            () -> new FluidType(FluidType.Properties.create().density(15).viscosity(5).sound(SoundAction.get("drink"),
                    SoundEvents.HONEY_DRINK.value()))
    );

    public static IClientFluidTypeExtensions BLOOD_FLUID_EXTENSION = new IClientFluidTypeExtensions() {
        @Override
        public @Nullable Identifier getRenderOverlayTexture(Minecraft mc) {
            return IClientFluidTypeExtensions.super.getRenderOverlayTexture(mc);
        }

        @Override
        public void modifyFogColor(Camera camera, float partialTick, ClientLevel level, int renderDistance, float darkenWorldAmount, Vector4f fluidFogColor) {
            fluidFogColor.set(0xC0381015);
            IClientFluidTypeExtensions.super.modifyFogColor(camera, partialTick, level, renderDistance, darkenWorldAmount, fluidFogColor);
        }
    };
public static final Supplier<FluidType> DEITY_BLOOD_FLUID_TYPE = FLUID_TYPES.register("deity_blood_fluid",
            () -> new FluidType(FluidType.Properties.create().density(15).viscosity(5).sound(SoundAction.get("drink"),
                    SoundEvents.HONEY_DRINK.value()))
    );

    public static IClientFluidTypeExtensions DEITY_BLOOD_FLUID_EXTENSION = new IClientFluidTypeExtensions() {
        @Override
        public @Nullable Identifier getRenderOverlayTexture(Minecraft mc) {
            return IClientFluidTypeExtensions.super.getRenderOverlayTexture(mc);
        }

        @Override
        public void modifyFogColor(Camera camera, float partialTick, ClientLevel level, int renderDistance, float darkenWorldAmount, Vector4f fluidFogColor) {
            fluidFogColor.set(0xD9ff6E);
            IClientFluidTypeExtensions.super.modifyFogColor(camera, partialTick, level, renderDistance, darkenWorldAmount, fluidFogColor);
        }
    };
public static final Supplier<FluidType> ENDER_FLUID_TYPE = FLUID_TYPES.register("ender_fluid",
            () -> new FluidType(FluidType.Properties.create().density(15).viscosity(5).sound(SoundAction.get("drink"),
                    SoundEvents.HONEY_DRINK.value()))
    );

    public static IClientFluidTypeExtensions ENDER_FLUID_EXTENSION = new IClientFluidTypeExtensions() {
        @Override
        public @Nullable Identifier getRenderOverlayTexture(Minecraft mc) {
            return IClientFluidTypeExtensions.super.getRenderOverlayTexture(mc);
        }

        @Override
        public void modifyFogColor(Camera camera, float partialTick, ClientLevel level, int renderDistance, float darkenWorldAmount, Vector4f fluidFogColor) {
            fluidFogColor.set(0xA15f3298);
            IClientFluidTypeExtensions.super.modifyFogColor(camera, partialTick, level, renderDistance, darkenWorldAmount, fluidFogColor);
        }
    };
public static final Supplier<FluidType> DARK_ESSENCE_FLUID_TYPE = FLUID_TYPES.register("dark_essence_fluid",
            () -> new FluidType(FluidType.Properties.create().density(15).viscosity(5).sound(SoundAction.get("drink"),
                    SoundEvents.HONEY_DRINK.value()))
    );

    public static IClientFluidTypeExtensions DARK_ESSENCE_FLUID_EXTENSION = new IClientFluidTypeExtensions() {
        @Override
        public @Nullable Identifier getRenderOverlayTexture(Minecraft mc) {
            return IClientFluidTypeExtensions.super.getRenderOverlayTexture(mc);
        }

        @Override
        public void modifyFogColor(Camera camera, float partialTick, ClientLevel level, int renderDistance, float darkenWorldAmount, Vector4f fluidFogColor) {
            fluidFogColor.set(0x00bb00);
            IClientFluidTypeExtensions.super.modifyFogColor(camera, partialTick, level, renderDistance, darkenWorldAmount, fluidFogColor);
        }
    };
public static final Supplier<FluidType> VOID_LAVA_FLUID_TYPE = FLUID_TYPES.register("void_lava_fluid",
            () -> new FluidType(FluidType.Properties.create().density(-3).viscosity(5).sound(SoundAction.get("drink"),
                    SoundEvents.HONEY_DRINK.value()))
    );

    public static IClientFluidTypeExtensions VOID_LAVA_FLUID_EXTENSION = new IClientFluidTypeExtensions() {
        @Override
        public @Nullable Identifier getRenderOverlayTexture(Minecraft mc) {
            return IClientFluidTypeExtensions.super.getRenderOverlayTexture(mc);
        }

        @Override
        public void modifyFogColor(Camera camera, float partialTick, ClientLevel level, int renderDistance, float darkenWorldAmount, Vector4f fluidFogColor) {
            fluidFogColor.set(0x380013);
            IClientFluidTypeExtensions.super.modifyFogColor(camera, partialTick, level, renderDistance, darkenWorldAmount, fluidFogColor);
        }
    };
public static final Supplier<FluidType> SHIMMER_FLUID_TYPE = FLUID_TYPES.register("shimmer_fluid",
            () -> new FluidType(FluidType.Properties.create().density(15).viscosity(5).sound(SoundAction.get("drink"),
                    SoundEvents.HONEY_DRINK.value()))
    );

    public static IClientFluidTypeExtensions SHIMMER_FLUID_EXTENSION = new IClientFluidTypeExtensions() {
        @Override
        public @Nullable Identifier getRenderOverlayTexture(Minecraft mc) {
            return IClientFluidTypeExtensions.super.getRenderOverlayTexture(mc);
        }

        @Override
        public void modifyFogColor(Camera camera, float partialTick, ClientLevel level, int renderDistance, float darkenWorldAmount, Vector4f fluidFogColor) {
            fluidFogColor.set(0xFFFFFF);
            IClientFluidTypeExtensions.super.modifyFogColor(camera, partialTick, level, renderDistance, darkenWorldAmount, fluidFogColor);
        }
    };
public static final Supplier<FluidType> SOAP_WATER_FLUID_TYPE = FLUID_TYPES.register("soap_water_fluid",
            () -> new FluidType(FluidType.Properties.create().density(15).viscosity(5).sound(SoundAction.get("drink"),
                    SoundEvents.HONEY_DRINK.value()))
    );

    public static IClientFluidTypeExtensions SOAP_WATER_FLUID_EXTENSION = new IClientFluidTypeExtensions() {
        @Override
        public @Nullable Identifier getRenderOverlayTexture(Minecraft mc) {
            return IClientFluidTypeExtensions.super.getRenderOverlayTexture(mc);
        }

        @Override
        public void modifyFogColor(Camera camera, float partialTick, ClientLevel level, int renderDistance, float darkenWorldAmount, Vector4f fluidFogColor) {
            fluidFogColor.set(0xA1E038D0);
            IClientFluidTypeExtensions.super.modifyFogColor(camera, partialTick, level, renderDistance, darkenWorldAmount, fluidFogColor);
        }
    };

    public static void register(IEventBus eventBus){
        FLUID_TYPES.register(eventBus);
    }
}
