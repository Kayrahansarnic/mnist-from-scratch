import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

public class DigitCanvas extends JPanel {
    private static final int SIZE = 280;
    private static final int BRUSH = 22;

    private final BufferedImage image = new BufferedImage(SIZE, SIZE, BufferedImage.TYPE_INT_RGB);
    private Point last;
    private Runnable onDrawingFinished;

    public DigitCanvas() {
        setPreferredSize(new Dimension(SIZE, SIZE));
        clear();

        MouseAdapter mouse = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                last = e.getPoint();
                drawLine(last, last);
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                Point p = e.getPoint();
                drawLine(last, p);
                last = p;
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (onDrawingFinished != null) onDrawingFinished.run();
            }
        };
        addMouseListener(mouse);
        addMouseMotionListener(mouse);
    }

    public void setOnDrawingFinished(Runnable action) {
        this.onDrawingFinished = action;
    }

    public void clear() {
        Graphics2D g = image.createGraphics();
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, SIZE, SIZE);
        g.dispose();
        repaint();
    }

    public Matrix toInput() {
        int minX = SIZE, minY = SIZE, maxX = -1, maxY = -1;
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                if (gray(image, x, y) > 20) {
                    minX = Math.min(minX, x);
                    maxX = Math.max(maxX, x);
                    minY = Math.min(minY, y);
                    maxY = Math.max(maxY, y);
                }
            }
        }
        if (maxX < 0) return null;

        int bw = maxX - minX + 1;
        int bh = maxY - minY + 1;
        double scale = 20.0 / Math.max(bw, bh);
        int sw = Math.max(1, (int) Math.round(bw * scale));
        int sh = Math.max(1, (int) Math.round(bh * scale));

        BufferedImage current = image.getSubimage(minX, minY, bw, bh);
        while (current.getWidth() / 2 > sw && current.getHeight() / 2 > sh) {
            current = resize(current, Math.max(sw, current.getWidth() / 2), Math.max(sh, current.getHeight() / 2));
        }
        BufferedImage small = resize(current, sw, sh);

        double total = 0, cx = 0, cy = 0;
        for (int y = 0; y < sh; y++) {
            for (int x = 0; x < sw; x++) {
                int v = gray(small, x, y);
                total += v;
                cx += (x + 0.5) * v;
                cy += (y + 0.5) * v;
            }
        }
        int ox = (int) Math.round(14 - cx / total);
        int oy = (int) Math.round(14 - cy / total);

        Matrix input = new Matrix(784, 1);
        for (int y = 0; y < sh; y++) {
            for (int x = 0; x < sw; x++) {
                int tx = x + ox;
                int ty = y + oy;
                if (tx >= 0 && tx < 28 && ty >= 0 && ty < 28) {
                    input.set(ty * 28 + tx, 0, gray(small, x, y) / 255.0);
                }
            }
        }
        return input;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(image, 0, 0, null);
    }

    private void drawLine(Point a, Point b) {
        Graphics2D g = image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(Color.WHITE);
        g.setStroke(new BasicStroke(BRUSH, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.drawLine(a.x, a.y, b.x, b.y);
        g.dispose();
        repaint();
    }

    private static int gray(BufferedImage img, int x, int y) {
        return img.getRGB(x, y) & 0xFF;
    }

    private static BufferedImage resize(BufferedImage src, int w, int h) {
        BufferedImage dst = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = dst.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g.drawImage(src, 0, 0, w, h, null);
        g.dispose();
        return dst;
    }
}
