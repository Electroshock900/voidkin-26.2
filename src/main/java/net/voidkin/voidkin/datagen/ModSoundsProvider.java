package net.voidkin.voidkin.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.sounds.ModSounds;

public class ModSoundsProvider extends SoundDefinitionsProvider {

    public ModSoundsProvider(PackOutput output) {
        super(output, Voidkin.MODID);
    }

    @Override
    public void registerSounds() {
        add(ModSounds.SOUND_BLOCK_BREAK.get(), definition().subtitle("sounds.voidkin.sound_block_break").with(sound(Identifier.fromNamespaceAndPath(Voidkin.MODID, "sound_block_break"))));
        add(ModSounds.SOUND_BLOCK_FALL.get(), definition().subtitle("sounds.voidkin.sound_block_fall").with(sound(Identifier.fromNamespaceAndPath(Voidkin.MODID, "sound_block_fall"))));
        add(ModSounds.SOUND_BLOCK_HIT.get(), definition().subtitle("sounds.voidkin.sound_block_hit").with(sound(Identifier.fromNamespaceAndPath(Voidkin.MODID, "sound_block_hit"))));
        add(ModSounds.SOUND_BLOCK_PLACE.get(), definition().subtitle("sounds.voidkin.sound_block_place").with(sound(Identifier.fromNamespaceAndPath(Voidkin.MODID, "sound_block_place"))));
        add(ModSounds.SOUND_BLOCK_STEP.get(), definition().subtitle("sounds.voidkin.sound_block_step").with(sound(Identifier.fromNamespaceAndPath(Voidkin.MODID, "sound_block_step"))));

        add(ModSounds.ALASTOR.get(), definition().subtitle("sounds.voidkin.alastor_mashup").with(sound(Identifier.fromNamespaceAndPath(Voidkin.MODID, "alastor_mashup")).stream()));
        add(ModSounds.BAR_BRAWL.get(), definition().subtitle("sounds.voidkin.bar_brawl").with(sound(Identifier.fromNamespaceAndPath(Voidkin.MODID, "bar_brawl")).stream()));
        add(ModSounds.BRIGHTER.get(), definition().subtitle("sounds.voidkin.brighter").with(sound(Identifier.fromNamespaceAndPath(Voidkin.MODID, "brighter")).stream()));
        //add(ModSounds.DAISIES.get(), definition().subtitle("sounds.voidkin.daisies").with(sound(Identifier.fromNamespaceAndPath(Voidkin.MODID, "daisies")).stream()));
        add(ModSounds.GRAVITY.get(), definition().subtitle("sounds.voidkin.gravity").with(sound(Identifier.fromNamespaceAndPath(Voidkin.MODID, "gravity")).stream()));
        add(ModSounds.HUSK_LOVE.get(), definition().subtitle("sounds.voidkin.husk_love").with(sound(Identifier.fromNamespaceAndPath(Voidkin.MODID, "love_in_a_bottle")).stream()));
        add(ModSounds.LOSER_BABY.get(), definition().subtitle("sounds.voidkin.loser_baby").with(sound(Identifier.fromNamespaceAndPath(Voidkin.MODID, "loser_baby")).stream()));
        add(ModSounds.LOSIN_STREAK.get(), definition().subtitle("sounds.voidkin.losin_streak").with(sound(Identifier.fromNamespaceAndPath(Voidkin.MODID, "losin_streak")).stream()));
        add(ModSounds.UPSIDE_DOWN.get(), definition().subtitle("sounds.voidkin.upside_down").with(sound(Identifier.fromNamespaceAndPath(Voidkin.MODID, "upside_down")).stream()));






    }
}
