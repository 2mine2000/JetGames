package net.i2mine.jetgames.resources;

import com.intellij.openapi.util.IconLoader;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;

public class JGIcons {
    private static @NotNull Icon load(@NotNull String path) {
        return IconLoader.getIcon("/icons/" + path + ".svg", JGIcons.class);
    }

    /** 20x20 */
    public static final Icon GamesTab = load("gamesTab");

    public static final class Games {
        public static final Icon TicTacToe = load("games/ticTacToe");

    }
}
