import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

/**
 * StatCard
 * --------
 * A small dashboard tile showing a metric: a coloured icon disc, a large
 * value and a caption (e.g. "12  Active Orders").
 */
public class StatCard extends RoundCard {

    private final String value;
    private final String caption;
    private final Color accent;
    private final String icon;

    public StatCard(String value, String caption, Color accent, String icon) {
        this.value = value;
        this.caption = caption;
        this.accent = accent;
        this.icon = icon;
        arc(16).shadow(true);
        setPreferredSize(new Dimension(220, 110));
    }

    @Override
    protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        Graphics2D g = (Graphics2D) g0.create();
        UI.aa(g);
        int pad = 8;

        // icon disc
        int disc = 44, dx = pad + 18, dy = pad + 22;
        g.setColor(new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 38));
        g.fillOval(dx, dy, disc, disc);
        g.setColor(accent);
        g.setStroke(new BasicStroke(2.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        drawIcon(g, dx + disc / 2, dy + disc / 2, 11);

        // value
        g.setColor(UI.INK);
        g.setFont(UI.DISPLAY);
        g.drawString(value, dx + disc + 16, dy + 26);

        // caption
        g.setColor(UI.MUTED);
        g.setFont(UI.SMALL);
        g.drawString(caption, dx + disc + 16, dy + 46);
        g.dispose();
    }

    private void drawIcon(Graphics2D g, int cx, int cy, int r) {
        switch (icon) {
            case "bag":
                g.drawRoundRect(cx - r, cy - r / 2, 2 * r, (int) (r * 1.6), 3, 3);
                g.drawArc(cx - r / 2, cy - r, r, r, 0, 180);
                break;
            case "star":
                g.fill(UI.starShape(cx, cy, r, r * 0.42));
                break;
            case "cash":
                g.drawRoundRect(cx - r, cy - r * 2 / 3, 2 * r, (int) (r * 1.3), 3, 3);
                g.drawOval(cx - 3, cy - 3, 6, 6);
                break;
            case "check":
                g.drawOval(cx - r, cy - r, 2 * r, 2 * r);
                g.draw(new Line2D.Float(cx - r * 0.4f, cy, cx - r * 0.05f, cy + r * 0.4f));
                g.draw(new Line2D.Float(cx - r * 0.05f, cy + r * 0.4f, cx + r * 0.5f, cy - r * 0.4f));
                break;
            default:
                g.drawOval(cx - r, cy - r, 2 * r, 2 * r);
        }
    }
}
