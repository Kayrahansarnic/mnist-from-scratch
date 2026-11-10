import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        String dir = "../data/";
        byte[][] trainImages = MnistLoader.loadImages(dir + "train-images-idx3-ubyte/train-images-idx3-ubyte");
        int[] trainLabels = MnistLoader.loadLabels(dir + "train-labels-idx1-ubyte/train-labels-idx1-ubyte");
        byte[][] testImages = MnistLoader.loadImages(dir + "t10k-images-idx3-ubyte/t10k-images-idx3-ubyte");
        int[] testLabels = MnistLoader.loadLabels(dir + "t10k-labels-idx1-ubyte/t10k-labels-idx1-ubyte");

        System.out.println("Eğitim: " + trainImages.length + " resim, " + trainLabels.length + " etiket");
        System.out.println("Test:   " + testImages.length + " resim, " + testLabels.length + " etiket");

        System.out.println("\nİlk eğitim resmi, etiket = " + trainLabels[0]);
        MnistLoader.printDigit(trainImages[0]);

        int[] sayac = new int[10];
        for (int label : trainLabels) sayac[label]++;
        System.out.println("\nRakam dağılımı:");
        for (int d = 0; d < 10; d++)
            System.out.println(d + ": " + sayac[d]);

        Matrix x = MnistLoader.toInput(trainImages[0]);
        double max = 0;
        for (int i = 0; i < x.rows(); i++) max = Math.max(max, x.get(i, 0));
        System.out.println("\nGirdi boyutu: " + x.rows() + "x" + x.cols() + ", en büyük piksel: " + max);
    }
}

