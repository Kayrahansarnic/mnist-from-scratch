import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class ProbabilityPanel extends JPanel {
    private static final int ROW = 22;
    private static final Color BAR = new Color(170, 185, 195);
    private static final Color BEST = new Color(15, 111, 102);

    private Matrix probabilities;

    public ProbabilityPanel() {
        setPreferredSize(new Dimension(260, ROW * 10 + 8));
    }

    public void setProbabilities(Matrix probabilities) {
        this.probabilities = probabilities;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        Graphics2D g = (Graphics2D) g0;
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));

        int best = -1;
        if (probabilities != null) {
            best = 0;
            for (int d = 1; d < 10; d++)
                if (probabilities.get(d, 0) > probabilities.get(best, 0)) best = d;
        }

        int barX = 24;
        int barMax = getWidth() - barX - 56;
        for (int d = 0; d < 10; d++) {
            int y = 4 + d * ROW;
            double p = probabilities == null ? 0 : probabilities.get(d, 0);

            g.setColor(Color.DARK_GRAY);
            g.drawString(String.valueOf(d), 6, y + 15);

            g.setColor(d == best ? BEST : BAR);
            g.fillRect(barX, y + 4, (int) Math.round(p * barMax), ROW - 8);

            g.setColor(Color.DARK_GRAY);
            g.drawString(String.format("%.1f%%", 100 * p), barX + barMax + 6, y + 15);
        }
    }
}
