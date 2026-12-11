package net.voidkin.voidkin.block;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.block.entity.*;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, Voidkin.MOD_ID);



    public static final Supplier<BlockEntityType<CrystallizerBlockEntity>> CRYSTALLIZER =
            BLOCK_ENTITIES.register("crystallizer", () -> new BlockEntityType<>(
                    CrystallizerBlockEntity::new, ModBlocks.CRYSTALLIZER.get()));



    public static final Supplier<BlockEntityType<ModSignBlockEntity>> MOD_SIGN =
            BLOCK_ENTITIES.register("mod_sign", () ->
                    new BlockEntityType<>(ModSignBlockEntity::new,
                            ModBlocks.DARK_SIGN.get(), ModBlocks.DARK_WALL_SIGN.get(),
                            ModBlocks.BLOOD_SIGN.get(), ModBlocks.BLOOD_WALL_SIGN.get(),
                            ModBlocks.VOID_SIGN.get(), ModBlocks.VOID_WALL_SIGN.get(),
                            ModBlocks.VERAWOOD_SIGN.get(), ModBlocks.VERAWOOD_WALL_SIGN.get()
                    ));

    public static final Supplier<BlockEntityType<ModHangingSignBlockEntity>> MOD_HANGING_SIGN =
            BLOCK_ENTITIES.register("mod_hanging_sign", () ->
                    new BlockEntityType<>(ModHangingSignBlockEntity::new,
                            ModBlocks.DARK_HANGING_SIGN.get(), ModBlocks.DARK_WALL_HANGING_SIGN.get(),
                            ModBlocks.BLOOD_HANGING_SIGN.get(), ModBlocks.BLOOD_WALL_HANGING_SIGN.get(),
                            ModBlocks.VOID_HANGING_SIGN.get(), ModBlocks.VOID_WALL_HANGING_SIGN.get(),
                            ModBlocks.VERAWOOD_HANGING_SIGN.get(), ModBlocks.VERAWOOD_WALL_HANGING_SIGN.get()
                    ));


    public static final Supplier<BlockEntityType<PedestalBlockEntity>> VOID_ALTAR_BE =
            BLOCK_ENTITIES.register("void_altar_be", () -> new BlockEntityType<>(
                    PedestalBlockEntity::new, ModBlocks.VOID_ALTAR.get()));

    public static void register(IEventBus eventBus){
        BLOCK_ENTITIES.register(eventBus);
    }
}
