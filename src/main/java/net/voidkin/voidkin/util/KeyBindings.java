package net.voidkin.voidkin.util;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import net.neoforged.neoforge.common.util.Lazy;
import org.lwjgl.glfw.GLFW;

public class KeyBindings {
    public static final String KEY_CATEGORY_VOIDKIN = "key.category.voidkin.voidkin";
    public static final String KEY_QUIVER_OPEN = "key.voidkin.quiver_open";

    public static final KeyMapping QUIVER_KEY = new KeyMapping(KEY_QUIVER_OPEN, KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_V, KeyMapping.Category.MISC);
    public static final Lazy<KeyMapping> PRESS_QUIVER_KEY = Lazy.of(() -> QUIVER_KEY);


    public static void register(){

    }
}
