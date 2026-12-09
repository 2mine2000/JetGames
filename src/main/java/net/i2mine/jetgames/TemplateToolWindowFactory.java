package net.i2mine.jetgames;

import com.intellij.openapi.project.Project;
import com.intellij.openapi.wm.ToolWindow;
import com.intellij.openapi.wm.ToolWindowFactory;
import com.intellij.ui.components.JBPanel;
import com.intellij.ui.content.Content;
import com.intellij.ui.content.ContentFactory;
import net.i2mine.jetgames.resources.JGMessages;
import org.jspecify.annotations.NonNull;

import javax.swing.*;
import java.util.Random;

public class TemplateToolWindowFactory implements ToolWindowFactory {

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
        private final JBPanel<JBPanel<?>> content = new JBPanel<>();

        private GamingToolWindow() {
            JLabel label = new JLabel(JGMessages.get("toolwindow.MyToolWindow.number.label", "?"));
            content.add(label);

            JButton button = new JButton(JGMessages.get("toolwindow.MyToolWindow.shuffle.button"));
            button.addActionListener(_-> label.setText(JGMessages.get("toolwindow.MyToolWindow.number.label",
                    new Random(System.currentTimeMillis()).nextInt(1000))));
            content.add(button);
        }

        private JBPanel<JBPanel<?>> getContent() {
            return content;
        }
    }
}
