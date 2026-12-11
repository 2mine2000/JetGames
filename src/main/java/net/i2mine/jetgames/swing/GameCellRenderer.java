package net.i2mine.jetgames.swing;

import net.i2mine.jetgames.core.Game;

import javax.swing.*;

public class GameCellRenderer extends CardCellRenderer<Game>{
    public GameCellRenderer(int width) {
        super(width);
    }

    @Override
    public Icon getIcon(Game value) {
        return value.getIcon();
    }

    @Override
    public String getTitle(Game value) {
        return value.getName();
    }
}
