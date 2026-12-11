package net.i2mine.jetgames;

import com.intellij.openapi.project.Project;
import com.intellij.openapi.wm.ToolWindow;
import com.intellij.openapi.wm.ToolWindowFactory;
import com.intellij.ui.components.JBList;
import com.intellij.ui.content.Content;
import com.intellij.ui.content.ContentFactory;
import net.i2mine.jetgames.core.Game;
import net.i2mine.jetgames.games.tictactoe.Temp;
import net.i2mine.jetgames.games.tictactoe.TicTacToe;
import net.i2mine.jetgames.swing.GameCellRenderer;
import org.jspecify.annotations.NonNull;

import javax.swing.*;
import java.awt.*;

public class GamingToolWindowFactory implements ToolWindowFactory {

    @Override
    public void createToolWindowContent(@NonNull Project project, @NonNull ToolWindow toolWindow) {
        GamingToolWindow window = new GamingToolWindow();
        Content content = ContentFactory.getInstance().createContent(window.getContent(), null, false);
        toolWindow.getContentManager().addContent(content);
    }

    @Override
    public boolean shouldBeAvailable(@NonNull Project project) {
        return true;
    }

    public static class GamingToolWindow {
        private final JBList<Game> content = new JBList<>(new TicTacToe(), new Temp(), new TicTacToe());

        private GamingToolWindow() {
            content.setLayoutOrientation(JBList.HORIZONTAL_WRAP);
            content.setVisibleRowCount(-1);
            content.setCellRenderer(new GameCellRenderer(90));
        }

        private JComponent getContent() {
            return content;
        }
    }
}
