package net.i2mine.jetgames.games.tictactoe;

import net.i2mine.jetgames.core.Game;
import net.i2mine.jetgames.resources.JGIcons;
import net.i2mine.jetgames.resources.JGMessages;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;

public class TicTacToe implements Game {
    @Override
    public @NotNull String getName() {
        return JGMessages.get("game.TicTacToe.title");
    }

    @Override
    public @NotNull Icon getIcon() {
        return JGIcons.Games.TicTacToe;
    }

    @Override
    public JComponent createComponent() {
        return null;
    }

    @Override
    public void dispose() {

    }
}
