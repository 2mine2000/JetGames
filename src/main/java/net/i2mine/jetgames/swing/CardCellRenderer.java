package net.i2mine.jetgames.swing;

import com.intellij.openapi.util.text.HtmlChunk;
import com.intellij.openapi.util.text.StringUtil;
import com.intellij.ui.JBColor;
import com.intellij.ui.components.JBLabel;
import com.intellij.ui.components.JBPanel;
import com.intellij.util.IconUtil;
import com.intellij.util.ui.GraphicsUtil;
import com.intellij.util.ui.JBUI;

import javax.swing.*;
import javax.swing.plaf.basic.BasicHTML;
import javax.swing.text.View;
import java.awt.*;

public abstract class CardCellRenderer<T> extends JBPanel<JBPanel<?>> implements ListCellRenderer<T> {
    private static final String HTML = "";
    private final JBLabel titleLabel = new TitleLabel();
    private final JBLabel iconLabel = new JBLabel();

    private final int width;
    private Icon icon;
    private boolean selected;

    public CardCellRenderer(int width) {
        this.width = JBUI.scale(width);

        setOpaque(false);
        setBorder(JBUI.Borders.empty(5));
        setLayout(new BorderLayout());

        int cardSize = innerWidth();
        iconLabel.setPreferredSize(new Dimension(cardSize, cardSize));
        iconLabel.setBorder(JBUI.Borders.empty(5));
        iconLabel.setHorizontalAlignment(JBLabel.CENTER);
        iconLabel.setVerticalAlignment(JBLabel.CENTER);

        titleLabel.setHorizontalAlignment(JBLabel.CENTER);
        titleLabel.setVerticalAlignment(JBLabel.TOP);

        add(iconLabel, BorderLayout.NORTH);
        add(titleLabel, BorderLayout.CENTER);
    }

    @Override
    public Component getListCellRendererComponent(JList<? extends T> list, T value, int index, boolean isSelected, boolean cellHasFocus) {
        selected = isSelected;

        if (icon == null) {
            icon = getScaledIcon(value);
        }
        iconLabel.setIcon(icon);
        titleLabel.setText(
                HtmlChunk.div().style("text-align: center;").addText(getTitle(value)).wrapWith(HtmlChunk.html()).toString()
        );
        titleLabel.setFont(list.getFont());
        titleLabel.setForeground(list.getForeground());
        return this;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            GraphicsUtil.setupAAPainting(g2);
            int scaledArc = JBUI.scale(10);
            Rectangle card = iconLabel.getBounds();

            g2.setColor(JBUI.CurrentTheme.DefaultTabs.hoverBackground());
            g2.fillRoundRect(card.x, card.y, card.width, card.height, scaledArc, scaledArc);
            g2.setColor(JBUI.CurrentTheme.DefaultTabs.borderColor().brighter());
            g2.setStroke(new BasicStroke(JBUI.scale(2)));
            g2.drawRoundRect(card.x, card.y, card.width - 1, card.height - 1, scaledArc, scaledArc);
        }
        finally {
            g2.dispose();
        }
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(width, super.getPreferredSize().height);
    }

    private Icon getScaledIcon(T value) {
        Icon icon = getIcon(value);
        int size = Math.max(icon.getIconWidth(), icon.getIconHeight());
        int targetSize = (this.getWidth() == 0 ? this.getPreferredSize().width : this.getWidth()) - iconLabel.getInsets().right * 2 - getInsets().right * 2;
        return IconUtil.scale(icon, iconLabel, (float) targetSize / size);
    }

    private int innerWidth() {
        Insets insets = getInsets();
        return width - insets.left - insets.right;
    }

    public abstract Icon getIcon(T value);

    public abstract String getTitle(T value);


    private final class TitleLabel extends JBLabel {
        @Override
        public Dimension getPreferredSize() {
            View view = (View) getClientProperty(BasicHTML.propertyKey);
            int width = innerWidth();
            if (view == null || width <= 0) return super.getPreferredSize();

            Insets insets = getInsets();
            view.setSize(width - insets.left - insets.right, 0);
            int height = (int) Math.ceil(view.getPreferredSpan(View.Y_AXIS));
            return new Dimension(width, height + insets.top + insets.bottom);
        }
    }
}
