package net.voidkin.voidkin.worldgen.biomes;

import net.voidkin.voidkin.Voidkin;
import net.minecraft.resources.Identifier;
import terrablender.api.Regions;

public class ModTerraBlender {
    public static void registerBiomes() {
        Regions.register(new ModOverworldRegion(Identifier.fromNamespaceAndPath(Voidkin.MODID, "overworld"), 5));
    }
}
