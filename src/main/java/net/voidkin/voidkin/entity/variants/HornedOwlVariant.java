package net.voidkin.voidkin.entity.variants;

import java.util.Arrays;
import java.util.Comparator;

public enum HornedOwlVariant {
    MUD(0),
    MUD_HORNED(1),
    BONE(2),
    BONE_HORNED(3);
    private static final HornedOwlVariant[] BY_ID = Arrays.stream(values()).sorted(
            Comparator.comparingInt(HornedOwlVariant::getId)).toArray(HornedOwlVariant[]::new);
    private final int id;

    HornedOwlVariant(int id) {
        this.id = id;
    }

    public int getId() {
        return this.id;
    }

    public static HornedOwlVariant byId(int id) {
        return BY_ID[id % BY_ID.length];
    }
}
