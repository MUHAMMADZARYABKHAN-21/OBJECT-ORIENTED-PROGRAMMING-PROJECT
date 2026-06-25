import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

/**
 * UI
 * --
 * The central design system for the whole app: colour palette, fonts and a
 * set of reusable 2D-graphics paint helpers (rounded rects, gradients, stars,
 * avatars). Keeping all styling here gives the application one consistent,
 * modern, marketplace-style look.
 */
public final class UI {

    private UI() {}

    // ---------- PALETTE ----------
    public static final Color PRIMARY      = new Color(29, 191, 115);   // brand green
    public static final Color PRIMARY_DARK = new Color(20, 150, 92);
    public static final Color ACCENT       = new Color(255, 118, 64);   // warm orange
    public static final Color SIDEBAR      = new Color(18, 24, 38);     // dark navy
    public static final Color SIDEBAR_HOVER= new Color(31, 40, 60);
    public static final Color SIDEBAR_ACTIVE = new Color(29, 191, 115);
    public static final Color PAGE         = new Color(244, 246, 249);  // app background
    public static final Color CARD         = Color.WHITE;
    public static final Color INK          = new Color(28, 33, 45);     // primary text
    public static final Color MUTED        = new Color(122, 130, 144);  // secondary text
    public static final Color LINE         = new Color(228, 231, 236);  // borders
    public static final Color STAR         = new Color(255, 183, 0);    // gold
    public static final Color DANGER       = new Color(228, 78, 78);
    public static final Color INFO         = new Color(58, 132, 255);

    // ---------- FONTS ----------
    private static final String FAM = "SansSerif";
    public static final Font DISPLAY = new Font(FAM, Font.BOLD, 30);
    public static final Font H1      = new Font(FAM, Font.BOLD, 22);
    public static final Font H2      = new Font(FAM, Font.BOLD, 17);
    public static final Font H3      = new Font(FAM, Font.BOLD, 15);
    public static final Font BODY    = new Font(FAM, Font.PLAIN, 14);
    public static final Font BOLD    = new Font(FAM, Font.BOLD, 14);
    public static final Font SMALL   = new Font(FAM, Font.PLAIN, 12);
    public static final Font SMALL_B = new Font(FAM, Font.BOLD, 12);
    public static final Font TINY    = new Font(FAM, Font.PLAIN, 11);

    // ---------- ANTIALIASING ----------
    public static void aa(Graphics2D g) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL,
                RenderingHints.VALUE_STROKE_PURE);
    }

    // ---------- COLOUR HELPERS ----------
    /** A deterministic vivid colour derived from any string (for avatars/thumbs). */
    public static Color colorFor(String seed) {
        int h = Math.abs(seed == null ? 0 : seed.hashCode());
        float hue = (h % 360) / 360f;
        return Color.getHSBColor(hue, 0.55f, 0.80f);
    }

    public static Color darker(Color c, float f) {
        return new Color(
                Math.max(0, (int) (c.getRed() * f)),
                Math.max(0, (int) (c.getGreen() * f)),
                Math.max(0, (int) (c.getBlue() * f)));
    }

    /** A colour for an order status badge. */
    public static Color statusColor(OrderStatus s) {
        switch (s) {
            case PENDING:     return new Color(245, 166, 35);
            case IN_PROGRESS: return INFO;
            case DELIVERED:   return new Color(150, 90, 230);
            case COMPLETED:   return PRIMARY;
            case CANCELLED:   return DANGER;
            default:          return MUTED;
        }
    }

    // ---------- PAINT PRIMITIVES ----------
    public static void fillRound(Graphics2D g, int x, int y, int w, int h, int arc, Color c) {
        g.setColor(c);
        g.fill(new RoundRectangle2D.Float(x, y, w, h, arc, arc));
    }

    public static void drawRound(Graphics2D g, int x, int y, int w, int h, int arc, Color c, float stroke) {
        g.setColor(c);
        g.setStroke(new BasicStroke(stroke));
        g.draw(new RoundRectangle2D.Float(x, y, w - 1, h - 1, arc, arc));
    }

    /** Soft drop shadow behind a rounded rectangle. */
    public static void shadow(Graphics2D g, int x, int y, int w, int h, int arc) {
        for (int i = 6; i >= 1; i--) {
            g.setColor(new Color(0, 0, 0, 6));
            g.fill(new RoundRectangle2D.Float(x - i, y - i + 3, w + 2 * i, h + 2 * i, arc + i, arc + i));
        }
    }

    public static void vGradient(Graphics2D g, int x, int y, int w, int h, Color top, Color bottom) {
        g.setPaint(new GradientPaint(x, y, top, x, y + h, bottom));
        g.fillRect(x, y, w, h);
    }

    public static void diagGradient(Graphics2D g, int x, int y, int w, int h, Color a, Color b) {
        g.setPaint(new GradientPaint(x, y, a, x + w, y + h, b));
        g.fillRect(x, y, w, h);
    }

    /** Draws a single 5-point star centred at (cx,cy). */
    public static Shape starShape(double cx, double cy, double rOuter, double rInner) {
        Path2D p = new Path2D.Double();
        for (int i = 0; i < 10; i++) {
            double r = (i % 2 == 0) ? rOuter : rInner;
            double a = Math.PI / 2 + i * Math.PI / 5;          // start pointing up
            double px = cx + Math.cos(a) * r;
            double py = cy - Math.sin(a) * r;
            if (i == 0) p.moveTo(px, py); else p.lineTo(px, py);
        }
        p.closePath();
        return p;
    }

    /** Paints a row of 5 stars filled to 'value' (0..5). */
    public static void paintStars(Graphics2D g, int x, int y, int size, double value) {
        aa(g);
        double gap = size * 1.25;
        for (int i = 0; i < 5; i++) {
            double cx = x + size / 2.0 + i * gap;
            double cy = y + size / 2.0;
            Shape star = starShape(cx, cy, size / 2.0, size / 4.5);
            g.setColor(new Color(225, 228, 233));
            g.fill(star);
            double fillAmount = Math.max(0, Math.min(1, value - i)); // portion of this star
            if (fillAmount > 0) {
                Shape clip = g.getClip();
                g.setClip(new Rectangle2D.Double(cx - size / 2.0, cy - size / 2.0,
                        size * fillAmount, size));
                g.setColor(STAR);
                g.fill(star);
                g.setClip(clip);
            }
        }
    }

    /** Width in px occupied by a 5-star row of the given size. */
    public static int starsWidth(int size) {
        return (int) (size / 2.0 + 4 * size * 1.25 + size / 2.0);
    }

    // ---------- SWING HELPERS ----------
    public static JLabel label(String text, Font font, Color color) {
        JLabel l = new JLabel(text);
        l.setFont(font);
        l.setForeground(color);
        return l;
    }

    public static void pad(JComponent c, int t, int l, int b, int r) {
        c.setBorder(BorderFactory.createEmptyBorder(t, l, b, r));
    }

    /** Forces a component to a fixed height in a vertical BoxLayout. */
    public static void capHeight(JComponent c, int h) {
        c.setMaximumSize(new Dimension(Integer.MAX_VALUE, h));
        c.setPreferredSize(new Dimension(c.getPreferredSize().width, h));
    }
}
