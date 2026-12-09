package net.voidkin.voidkin.datagen;


import net.minecraft.core.Holder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Util;
import net.minecraft.world.item.JukeboxSong;
import net.voidkin.voidkin.sounds.ModSounds;

public class ModJukeboxSongs {
    public static void bootstrap(BootstrapContext<JukeboxSong> context) {
        register(context, ModSounds.ALASTOR_KEY, ((Holder.Reference<SoundEvent>) ModSounds.ALASTOR.getDelegate()), 160, 15);
        register(context, ModSounds.BAR_BRAWL_KEY, ((Holder.Reference<SoundEvent>) ModSounds.BAR_BRAWL.getDelegate()), 162, 15);
        register(context, ModSounds.BRIGHTER_KEY, ((Holder.Reference<SoundEvent>) ModSounds.BRIGHTER.getDelegate()), 154, 15);
        register(context, ModSounds.DAISIES_KEY, ((Holder.Reference<SoundEvent>) ModSounds.DAISIES.getDelegate()), 145, 15);
        register(context, ModSounds.GRAVITY_KEY, ((Holder.Reference<SoundEvent>) ModSounds.GRAVITY.getDelegate()), 112, 15);
        register(context, ModSounds.LOSER_BABY_KEY, ((Holder.Reference<SoundEvent>) ModSounds.LOSER_BABY.getDelegate()), 173, 15);
        register(context, ModSounds.LOSIN_STREAK_KEY, ((Holder.Reference<SoundEvent>) ModSounds.LOSIN_STREAK.getDelegate()), 108, 15);
        register(context, ModSounds.HUSK_LOVE_KEY, ((Holder.Reference<SoundEvent>) ModSounds.HUSK_LOVE.getDelegate()), 162, 15);
        register(context, ModSounds.UPSIDE_DOWN_KEY, ((Holder.Reference<SoundEvent>) ModSounds.UPSIDE_DOWN.getDelegate()), 121, 15);

    }

    private static void register(BootstrapContext<JukeboxSong> context, ResourceKey<JukeboxSong> key,
                                 Holder.Reference<SoundEvent> soundEvent, int lengthInSeconds, int comparatorOutput) {
        context.register(key, new JukeboxSong(soundEvent,
                Component.translatable(Util.makeDescriptionId("jukebox_song", key.identifier())), lengthInSeconds, comparatorOutput));
    }
}
