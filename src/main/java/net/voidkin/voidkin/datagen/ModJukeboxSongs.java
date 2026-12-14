package net.voidkin.voidkin.datagen;


import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Util;
import net.minecraft.world.item.JukeboxSong;
import net.voidkin.voidkin.Voidkin;
import net.voidkin.voidkin.sounds.ModSounds;

public class ModJukeboxSongs {

    public static final ResourceKey<JukeboxSong> BAR_BRAWL_KEY = createSong("bar_brawl");
    public static final ResourceKey<JukeboxSong> GRAVITY_KEY = createSong("gravity");
    public static final ResourceKey<JukeboxSong> DAISIES_KEY = createSong( "daisies");
    public static final ResourceKey<JukeboxSong> UPSIDE_DOWN_KEY = createSong("upside_down");
    public static final ResourceKey<JukeboxSong> LOSER_BABY_KEY = createSong("loser_baby");
    public static final ResourceKey<JukeboxSong> LOSIN_STREAK_KEY = createSong("losin_streak");
    public static final ResourceKey<JukeboxSong> HUSK_LOVE_KEY = createSong( "love_in_a_bottle");
    public static final ResourceKey<JukeboxSong> ALASTOR_KEY = createSong("alastor_mashup");
    public static final ResourceKey<JukeboxSong> BRIGHTER_KEY = createSong("brighter");


    public static void bootstrap(BootstrapContext<JukeboxSong> context) {
        register(context, ALASTOR_KEY, ((Holder.Reference<SoundEvent>) ModSounds.ALASTOR.getDelegate()), 160, 15);
        register(context, BAR_BRAWL_KEY, ((Holder.Reference<SoundEvent>) ModSounds.BAR_BRAWL.getDelegate()), 162, 15);
        register(context, BRIGHTER_KEY, ((Holder.Reference<SoundEvent>) ModSounds.BRIGHTER.getDelegate()), 154, 15);
        //register(context, DAISIES_KEY, ((Holder.Reference<SoundEvent>) ModSounds.DAISIES.getDelegate()), 145, 15);
        register(context, GRAVITY_KEY, ((Holder.Reference<SoundEvent>) ModSounds.GRAVITY.getDelegate()), 112, 15);
        register(context, LOSER_BABY_KEY, ((Holder.Reference<SoundEvent>) ModSounds.LOSER_BABY.getDelegate()), 173, 15);
        register(context, LOSIN_STREAK_KEY, ((Holder.Reference<SoundEvent>) ModSounds.LOSIN_STREAK.getDelegate()), 108, 15);
        register(context, HUSK_LOVE_KEY, ((Holder.Reference<SoundEvent>) ModSounds.HUSK_LOVE.getDelegate()), 162, 15);
        register(context, UPSIDE_DOWN_KEY, ((Holder.Reference<SoundEvent>) ModSounds.UPSIDE_DOWN.getDelegate()), 121, 15);

    }



    private static ResourceKey<JukeboxSong> createSong(String name) {
        return ResourceKey.create(Registries.JUKEBOX_SONG, Identifier.fromNamespaceAndPath(Voidkin.MOD_ID, name));
    }

    private static void register(BootstrapContext<JukeboxSong> context, ResourceKey<JukeboxSong> registryKey,
                                 final Holder.Reference<SoundEvent> soundEvent, int lengthInSeconds, int comparatorOutput) {
        context.register(registryKey, new JukeboxSong(soundEvent,
                Component.translatable(Util.makeDescriptionId("jukebox_song", registryKey.identifier())), lengthInSeconds, comparatorOutput));
    }

}
