package snw.mods.rfm.api.util;

import org.jetbrains.annotations.Nullable;

public enum TriState {
    TRUE,
    FALSE,
    DEFAULT;

    /**
     * Convenient method for checking if this is {@link #DEFAULT}. <br>
     * {@link #DEFAULT} cannot provide a boolean value, so call to {@link #asBoolean()} on {@link #DEFAULT} will fail.
     *
     * @return True if this is {@link #DEFAULT}
     */
    public boolean isDefault() {
        return this == DEFAULT;
    }

    /**
     * Return a boolean value to represent this state. <br>
     * Calling this method using {@link #DEFAULT} will fail because it does not provide a boolean value.
     *
     * @return Boolean representation of this state
     */
    public boolean asBoolean() {
        if (isDefault()) {
            throw new IllegalStateException("TriState.DEFAULT cannot be casted to a boolean");
        }
        return this == TRUE;
    }

    public static TriState fromBoolean(boolean b) {
        return b ? TRUE : FALSE;
    }

    public static TriState fromNullableBoolean(@Nullable Boolean bool) {
        if (bool == null) {
            return DEFAULT;
        } else {
            return fromBoolean(bool);
        }
    }
}
