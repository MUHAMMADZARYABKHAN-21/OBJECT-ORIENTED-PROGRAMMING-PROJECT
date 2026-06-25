import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * RoundedButton
 * -------------
 * A custom-painted button with rounded corners, hover and press states and
 * three visual variants (filled, outline, ghost). Demonstrates custom 2D
 * graphics and encapsulated component state.
 */
public class RoundedButton extends JButton {

    public enum Variant { FILLED, OUTLINE, GHOST }

    private final Variant variant;
    private Color base;
    private boolean hover = false;
    private boolean pressed = false;
    private int arc = 12;

    public RoundedButton(String text, Variant variant, Color base) {
        super(text);
        this.variant = variant;
        this.base = base;
        setFont(UI.BOLD);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        setForeground(variant == Variant.FILLED ? Color.WHITE : base);

        addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { hover = true; repaint(); }
            public void mouseExited(MouseEvent e)  { hover = false; pressed = false; repaint(); }
            public void mousePressed(MouseEvent e) { pressed = true; repaint(); }
            public void mouseReleased(MouseEvent e){ pressed = false; repaint(); }
        });
    }

    public static RoundedButton filled(String t, Color c) { return new RoundedButton(t, Variant.FILLED, c); }
    public static RoundedButton outline(String t, Color c){ return new RoundedButton(t, Variant.OUTLINE, c); }
    public static RoundedButton ghost(String t, Color c)  { return new RoundedButton(t, Variant.GHOST, c); }

    public void setArc(int a) { this.arc = a; }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        UI.aa(g);
        int w = getWidth(), h = getHeight();

        Color fill = base;
        if (pressed)      fill = UI.darker(base, 0.85f);
        else if (hover)   fill = UI.darker(base, 0.92f);

        switch (variant) {
            case FILLED:
                UI.fillRound(g, 0, 0, w, h, arc, fill);
                break;
            case OUTLINE:
                if (hover) UI.fillRound(g, 0, 0, w, h, arc, new Color(base.getRed(), base.getGreen(), base.getBlue(), 26));
                UI.drawRound(g, 0, 0, w, h, arc, base, 1.5f);
                break;
            case GHOST:
                if (hover) UI.fillRound(g, 0, 0, w, h, arc, new Color(0, 0, 0, 14));
                break;
        }

        // centred label
        g.setFont(getFont());
        FontMetrics fm = g.getFontMetrics();
        g.setColor(variant == Variant.FILLED ? Color.WHITE : base);
        int tx = (w - fm.stringWidth(getText())) / 2;
        int ty = (h - fm.getHeight()) / 2 + fm.getAscent();
        g.drawString(getText(), tx, ty);
        g.dispose();
    }
}
