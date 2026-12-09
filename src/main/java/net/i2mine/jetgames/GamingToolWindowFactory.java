package net.i2mine.jetgames;

import com.intellij.openapi.project.Project;
import com.intellij.openapi.wm.ToolWindow;
import com.intellij.openapi.wm.ToolWindowFactory;
import com.intellij.ui.ColoredListCellRenderer;
import com.intellij.ui.components.JBList;
import com.intellij.ui.content.Content;
import com.intellij.ui.content.ContentFactory;
import com.intellij.util.IconUtil;
import net.i2mine.jetgames.core.Game;
import net.i2mine.jetgames.games.tictactoe.TicTacToe;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import javax.swing.*;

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
        private final JBList<Game> content = new JBList<>(new TicTacToe(), new TicTacToe(), new TicTacToe());

        private GamingToolWindow() {
            content.setFixedCellHeight(44);
            content.setCellRenderer(new ColoredListCellRenderer<>() {
                @Override
                protected void customizeCellRenderer(@NotNull JList<? extends Game> list, Game game, int index, boolean selected, boolean hasFocus) {
                    setIcon(IconUtil.scale(game.getIcon(), this, 2.5f));
                    append(game.getName());
                }
            });
        }

        private JComponent getContent() {
            return content;
        }
    }
}
