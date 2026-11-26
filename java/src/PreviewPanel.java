import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

public class PreviewPanel extends JPanel {
    private static final int SCALE = 4;
    private Matrix input;

    public PreviewPanel() {
        setPreferredSize(new Dimension(28 * SCALE, 28 * SCALE));
        setMaximumSize(getPreferredSize());
    }

    public void setInput(Matrix input) {
        this.input = input;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, 28 * SCALE, 28 * SCALE);
        if (input == null) return;
        for (int r = 0; r < 28; r++) {
            for (int c = 0; c < 28; c++) {
                int v = (int) Math.round(input.get(r * 28 + c, 0) * 255);
                g.setColor(new Color(v, v, v));
                g.fillRect(c * SCALE, r * SCALE, SCALE, SCALE);
            }
        }
    }
}
