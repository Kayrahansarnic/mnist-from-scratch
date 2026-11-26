import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.UIManager;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Font;
import java.util.Random;

public class DigitApp {
    private final DigitCanvas canvas = new DigitCanvas();
    private final PreviewPanel preview = new PreviewPanel();
    private final ProbabilityPanel probabilities = new ProbabilityPanel();
    private final JLabel result = new JLabel("–");
    private final JLabel status = new JLabel("Ağ eğitiliyor, yaklaşık 1 dakika sürer...");
    private NeuralNetwork net;

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new DigitApp().open());
    }

    private void open() {
        JFrame frame = new JFrame("MNIST Rakam Tanıma");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        canvas.setOnDrawingFinished(this::predict);

        JButton clear = new JButton("Temizle");
        clear.addActionListener(e -> clearAll());

        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        canvas.setMaximumSize(canvas.getPreferredSize());
        left.add(alignLeft(canvas));
        left.add(Box.createVerticalStrut(10));
        left.add(alignLeft(clear));
        left.add(Box.createVerticalGlue());

        result.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 64));

        JPanel right = new JPanel();
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.add(caption("Tahmin"));
        right.add(alignLeft(result));
        right.add(Box.createVerticalStrut(10));
        right.add(caption("Ağın gördüğü (28×28)"));
        right.add(Box.createVerticalStrut(4));
        right.add(alignLeft(preview));
        right.add(Box.createVerticalStrut(14));
        right.add(caption("Olasılıklar"));
        right.add(alignLeft(probabilities));

        JPanel content = new JPanel(new BorderLayout(20, 12));
        content.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        content.add(left, BorderLayout.CENTER);
        content.add(right, BorderLayout.EAST);
        content.add(status, BorderLayout.SOUTH);

        frame.setContentPane(content);
        frame.pack();
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        trainInBackground();
    }

    private void trainInBackground() {
        new SwingWorker<NeuralNetwork, Void>() {
            @Override
            protected NeuralNetwork doInBackground() throws Exception {
                String dir = "../data/";
                Dataset train = new MnistDataset(
                        dir + "train-images-idx3-ubyte/train-images-idx3-ubyte",
                        dir + "train-labels-idx1-ubyte/train-labels-idx1-ubyte");

                Random rng = new Random(42);
                NeuralNetwork n = new NeuralNetwork()
                        .add(new DenseLayer(784, 128, new Sigmoid(), rng))
                        .add(new SoftmaxLayer(128, 10, rng));
                n.train(train, new CrossEntropy(), 0.1, 1);
                return n;
            }

            @Override
            protected void done() {
                try {
                    net = get();
                    status.setText("Hazır. Siyah alana bir rakam çizin.");
                } catch (Exception e) {
                    Throwable cause = e.getCause() != null ? e.getCause() : e;
                    status.setText("Eğitim başarısız: " + cause.getMessage());
                }
            }
        }.execute();
    }

    private void predict() {
        if (net == null) {
            status.setText("Ağ hâlâ eğitiliyor, birkaç saniye bekleyin...");
            return;
        }
        Matrix x = canvas.toInput();
        if (x == null) return;

        Matrix p = net.predict(x);
        int best = 0;
        for (int d = 1; d < 10; d++)
            if (p.get(d, 0) > p.get(best, 0)) best = d;

        preview.setInput(x);
        probabilities.setProbabilities(p);
        result.setText(String.valueOf(best));
        status.setText(String.format("Tahmin: %d (%%%.1f emin)", best, 100 * p.get(best, 0)));
    }

    private void clearAll() {
        canvas.clear();
        preview.setInput(null);
        probabilities.setProbabilities(null);
        result.setText("–");
        if (net != null) status.setText("Hazır. Siyah alana bir rakam çizin.");
    }

    private static JLabel caption(String text) {
        JLabel label = new JLabel(text);
        label.setFont(label.getFont().deriveFont(Font.BOLD));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private static <T extends JComponent> T alignLeft(T component) {
        component.setAlignmentX(Component.LEFT_ALIGNMENT);
        return component;
    }
}
