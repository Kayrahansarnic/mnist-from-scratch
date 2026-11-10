import java.io.IOException;
import java.util.Random;
import java.util.function.DoubleUnaryOperator;

public class Train {
    static DoubleUnaryOperator sigmoid = v -> 1 / (1 + Math.exp(-v));
    static DoubleUnaryOperator sigmoidTurev = a -> a * (1 - a);

    static Matrix softmax(Matrix z) {
        double max = z.get(0, 0);
        for (int i = 1; i < z.rows(); i++) max = Math.max(max, z.get(i, 0));
        final double m = max;
        Matrix e = z.map(v -> Math.exp(v - m));
        double sum = 0;
        for (int i = 0; i < e.rows(); i++) sum += e.get(i, 0);
        return e.scale(1.0 / sum);
    }

    static Matrix oneHot(int label) {
        Matrix y = new Matrix(10, 1);
        y.set(label, 0, 1.0);
        return y;
    }

    static int argmax(Matrix a) {
        int best = 0;
        for (int i = 1; i < a.rows(); i++)
            if (a.get(i, 0) > a.get(best, 0)) best = i;
        return best;
    }

    public static void main(String[] args) throws IOException {
        String dir = "../data/";
        byte[][] trainImages = MnistLoader.loadImages(dir + "train-images-idx3-ubyte/train-images-idx3-ubyte");
        int[] trainLabels = MnistLoader.loadLabels(dir + "train-labels-idx1-ubyte/train-labels-idx1-ubyte");
        byte[][] testImages = MnistLoader.loadImages(dir + "t10k-images-idx3-ubyte/t10k-images-idx3-ubyte");
        int[] testLabels = MnistLoader.loadLabels(dir + "t10k-labels-idx1-ubyte/t10k-labels-idx1-ubyte");

        Random rng = new Random(42);
        int hidden = 128;
        Matrix W1 = Matrix.random(hidden, 784, 1 / Math.sqrt(784), rng);
        Matrix b1 = new Matrix(hidden, 1);
        Matrix W2 = Matrix.random(10, hidden, 1 / Math.sqrt(hidden), rng);
        Matrix b2 = new Matrix(10, 1);
        double lr = 0.1;
        int epochs = 1;

        int[] order = new int[trainImages.length];
        for (int i = 0; i < order.length; i++) order[i] = i;

        for (int epoch = 1; epoch <= epochs; epoch++) {
            long t0 = System.currentTimeMillis();

            // her epoch'ta sırayı karıştır
            for (int i = order.length - 1; i > 0; i--) {
                int j = rng.nextInt(i + 1);
                int tmp = order[i]; order[i] = order[j]; order[j] = tmp;
            }

            double toplamLoss = 0;
            int dogru = 0;
            for (int s = 0; s < order.length; s++) {
                int n = order[s];
                Matrix x = MnistLoader.toInput(trainImages[n]);
                Matrix y = oneHot(trainLabels[n]);

                // forward
                Matrix a1 = W1.multiply(x).add(b1).map(sigmoid);
                Matrix a2 = softmax(W2.multiply(a1).add(b2));

                toplamLoss += -Math.log(a2.get(trainLabels[n], 0) + 1e-12);
                if (argmax(a2) == trainLabels[n]) dogru++;

                // backward
                Matrix dz2 = a2.subtract(y);
                Matrix dW2 = dz2.multiply(a1.transpose());
                Matrix dz1 = W2.transpose().multiply(dz2).hadamard(a1.map(sigmoidTurev));
                Matrix dW1 = dz1.multiply(x.transpose());

                // update
                W2 = W2.subtract(dW2.scale(lr));
                b2 = b2.subtract(dz2.scale(lr));
                W1 = W1.subtract(dW1.scale(lr));
                b1 = b1.subtract(dz1.scale(lr));

                if ((s + 1) % 10000 == 0)
                    System.out.printf("  %d/%d  ortalama loss = %.4f%n", s + 1, order.length, toplamLoss / (s + 1));
            }

            // test seti: ağırlıklar güncellenmez, sadece ölçülür
            int testDogru = 0;
            for (int n = 0; n < testImages.length; n++) {
                Matrix x = MnistLoader.toInput(testImages[n]);
                Matrix a1 = W1.multiply(x).add(b1).map(sigmoid);
                Matrix a2 = softmax(W2.multiply(a1).add(b2));
                if (argmax(a2) == testLabels[n]) testDogru++;
            }

            long sure = (System.currentTimeMillis() - t0) / 1000;
            System.out.printf("Epoch %d: eğitim doğruluğu = %.2f%%, test doğruluğu = %.2f%%  (%d sn)%n",
                    epoch, 100.0 * dogru / order.length, 100.0 * testDogru / testImages.length, sure);
        }
    }
}