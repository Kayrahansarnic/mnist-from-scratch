import java.io.IOException;

/**
 * MNIST dosyalarının doğru okunduğunu kontrol eder.
 */
public class MnistDatasetTest {
    public static void main(String[] args) throws IOException {
        String dir = "../data/";
        MnistDataset train = new MnistDataset(
                dir + "train-images-idx3-ubyte/train-images-idx3-ubyte",
                dir + "train-labels-idx1-ubyte/train-labels-idx1-ubyte");

        System.out.println("Örnek sayısı: " + train.size());
        System.out.println("İlk etiket: " + train.getLabel(0));

        Matrix x = train.getInput(0);
        System.out.println("Girdi boyutu: " + x.rows() + "x" + x.cols());

        Matrix y = train.getTarget(0);
        System.out.print("Hedef (one-hot): ");
        for (int i = 0; i < y.rows(); i++) System.out.print((int) y.get(i, 0) + " ");
        System.out.println();
    }
}
