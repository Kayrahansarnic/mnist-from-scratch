import java.io.IOException;
import java.util.Random;

/**
 * Projenin ana programı: MNIST el yazısı rakamlarını tanıyan ağı eğitir ve test eder.
 */
public class Main {
    public static void main(String[] args) throws IOException {
        // 1. Veriyi yükle
        String dir = "../data/";
        Dataset train = new MnistDataset(
                dir + "train-images-idx3-ubyte/train-images-idx3-ubyte",
                dir + "train-labels-idx1-ubyte/train-labels-idx1-ubyte");
        Dataset test = new MnistDataset(
                dir + "t10k-images-idx3-ubyte/t10k-images-idx3-ubyte",
                dir + "t10k-labels-idx1-ubyte/t10k-labels-idx1-ubyte");

        // 2. Ağı kur: 784 piksel → 128 gizli nöron → 10 rakam
        Random rng = new Random(42);
        NeuralNetwork net = new NeuralNetwork()
                .add(new DenseLayer(784, 128, new Sigmoid(), rng))
                .add(new SoftmaxLayer(128, 10, rng));

        // 3. Eğit ve test et
        net.train(train, new CrossEntropy(), 0.1, 1);
        System.out.printf("Test doğruluğu: %.2f%%%n", 100 * net.evaluate(test));
    }
}
