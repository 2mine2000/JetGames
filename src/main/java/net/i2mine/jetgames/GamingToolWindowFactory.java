package net.i2mine.jetgames;

import com.intellij.openapi.project.Project;
import com.intellij.openapi.wm.ToolWindow;
import com.intellij.openapi.wm.ToolWindowFactory;
import com.intellij.ui.ColoredListCellRenderer;
import com.intellij.ui.components.JBList;
import com.intellij.ui.content.Content;
import com.intellij.ui.content.ContentFactory;
import com.intellij.util.IconUtil;
import com.intellij.util.ui.JBUI;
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
            content.setFixedCellHeight(64);
            content.setFixedCellWidth(64);
            content.setLayoutOrientation(JBList.HORIZONTAL_WRAP);
            content.setVisibleRowCount(-1);

            content.setCellRenderer(new ColoredListCellRenderer<>() {
                @Override
                protected void customizeCellRenderer(@NotNull JList<? extends Game> list, Game game, int index, boolean selected, boolean hasFocus) {
                    Icon icon = game.getIcon();
                    int size = Math.max(icon.getIconWidth(), icon.getIconHeight());
                    int wanted = 60;
                    float factor = (float) wanted /size;
                    setIcon(IconUtil.scale(game.getIcon(), this, factor));
                }
            });
        }

        private JComponent getContent() {
            return content;
        }
    }
}
