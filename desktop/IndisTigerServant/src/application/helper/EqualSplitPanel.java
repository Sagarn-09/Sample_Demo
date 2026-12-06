package application.helper;
// Custom 50/50 Layout Manager Container guaranteeing exact identical block width

import javax.swing.*;
import java.awt.*;


public class EqualSplitPanel extends JPanel {

    private final Component left;
    private final Component right;
    private final int gap;

    public EqualSplitPanel(Component left, Component right, int gap) {
        this.left = left;
        this.right = right;
        this.gap = gap;
        setOpaque(false);
        setLayout(null);
        add(left);
        add(right);
    }

    @Override
    public void doLayout() {
        int w = getWidth();
        int h = getHeight();
        Insets insets = getInsets();
        int top = insets.top;
        int bottom = insets.bottom;
        int leftPad = insets.left;
        int rightPad = insets.right;

        int availW = Math.max(0, w - leftPad - rightPad - gap);
        int availH = Math.max(0, h - top - bottom);

        int leftWidth = (int) (availW / 2);
        int rightWidth = availW - leftWidth;

        left.setBounds(leftPad, top, leftWidth, availH);
        right.setBounds(leftPad + leftWidth + gap, top, rightWidth, availH);
    }

    @Override
    public Dimension getPreferredSize() {
        Dimension d1 = left.getPreferredSize();
        Dimension d2 = right.getPreferredSize();
        Insets insets = getInsets();
        return new Dimension(
                d1.width + d2.width + gap + insets.left + insets.right,
                Math.max(d1.height, d2.height) + insets.top + insets.bottom
        );
    }
}
