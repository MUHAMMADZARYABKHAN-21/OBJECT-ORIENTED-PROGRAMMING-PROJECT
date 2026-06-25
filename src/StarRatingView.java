import javax.swing.*;
import java.awt.*;

/**
 * StarRatingView
 * --------------
 * Paints a row of five stars filled to a given rating value (0..5), with an
 * optional "(n)" review-count label beside it.
 */
public class StarRatingView extends JComponent {

    private final double value;
    private final int reviews;
    private final int starSize;
    private final boolean showNumber;

    public StarRatingView(double value, int reviews, int starSize, boolean showNumber) {
        this.value = value;
        this.reviews = reviews;
        this.starSize = starSize;
        this.showNumber = showNumber;
        int w = UI.starsWidth(starSize) + (showNumber ? 70 : 6);
        Dimension d = new Dimension(w, starSize + 4);
        setPreferredSize(d);
        setMinimumSize(d);
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        UI.aa(g);
        UI.paintStars(g, 0, 2, starSize, value);
        if (showNumber) {
            g.setFont(UI.SMALL_B);
            g.setColor(UI.STAR.darker());
            String txt = reviews == 0 ? "New"
                    : String.format("%.1f (%d)", value, reviews);
            int tx = UI.starsWidth(starSize) + 8;
            FontMetrics fm = g.getFontMetrics();
            g.drawString(txt, tx, (starSize + fm.getAscent()) / 2 + 2);
        }
        g.dispose();
    }
}
