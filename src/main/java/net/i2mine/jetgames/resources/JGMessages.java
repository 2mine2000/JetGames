package net.i2mine.jetgames.resources;

import com.intellij.DynamicBundle;
import org.jetbrains.annotations.PropertyKey;

import java.util.function.Supplier;

public class JGMessages extends DynamicBundle {
    private static final String BUNDLE = "messages.JetGamesMessages";
    private static final JGMessages INSTANCE = new JGMessages();

    protected JGMessages() {
        super(BUNDLE);
    }

    public static String get(@PropertyKey(resourceBundle = BUNDLE) String key, Object... args) {
        return INSTANCE.getMessage(key, args);
    }

    public static Supplier<String> getLazy(@PropertyKey(resourceBundle = BUNDLE) String key, Object... args) {
        return INSTANCE.getLazyMessage(key, args);
    }
}
