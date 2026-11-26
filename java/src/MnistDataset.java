import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;

/**
 * MNIST el yazısı rakam veri setini IDX dosyalarından okur.
 * Resimler byte olarak saklanır (60.000 resim için ~47 MB; double olsaydı ~376 MB);
 * matrise sadece getInput çağrıldığında çevrilir.
 */
public class MnistDataset implements Dataset {
    private final byte[][] images;
    private final int[] labels;

    public MnistDataset(String imagePath, String labelPath) throws IOException {
        this.images = readImages(imagePath);
        this.labels = readLabels(labelPath);
    }

    @Override
    public int size() {
        return images.length;
    }

    // i. resmi 784x1'lik, 0-1 arası bir matrise çevirir
    @Override
    public Matrix getInput(int i) {
        Matrix x = new Matrix(images[i].length, 1);
        for (int p = 0; p < images[i].length; p++) {
            // & 0xFF: Java'da byte işaretli olduğu için pikseli tekrar 0-255 aralığına çevirir
            // / 255.0: pikseli 0-1 aralığına çeker (büyük girdiler aktivasyonu doyurur)
            x.set(p, 0, (images[i][p] & 0xFF) / 255.0);
        }
        return x;
    }

    // i. etiketi 10x1'lik one-hot matrise çevirir. Örnek: 5 → [0,0,0,0,0,1,0,0,0,0]
    @Override
    public Matrix getTarget(int i) {
        Matrix y = new Matrix(10, 1);
        y.set(labels[i], 0, 1.0);
        return y;
    }

    // i. resmin rakamını döndürür
    public int getLabel(int i) {
        return labels[i];
    }

    // Resim dosyası: başlık (magic 2051, resim sayısı, satır, sütun) + her piksel 1 bayt
    private static byte[][] readImages(String path) throws IOException {
        try (DataInputStream in = new DataInputStream(
                new BufferedInputStream(new FileInputStream(path)))) {
            int magic = in.readInt();
            if (magic != 2051)
                throw new IOException("Bu bir resim dosyası değil, magic = " + magic);
            int n = in.readInt();
            int rows = in.readInt();
            int cols = in.readInt();

            byte[][] images = new byte[n][rows * cols];
            for (int i = 0; i < n; i++)
                in.readFully(images[i]);
            return images;
        }
    }

    // Etiket dosyası: başlık (magic 2049, etiket sayısı) + her etiket 1 bayt
    private static int[] readLabels(String path) throws IOException {
        try (DataInputStream in = new DataInputStream(
                new BufferedInputStream(new FileInputStream(path)))) {
            int magic = in.readInt();
            if (magic != 2049)
                throw new IOException("Bu bir etiket dosyası değil, magic = " + magic);
            int n = in.readInt();

            int[] labels = new int[n];
            for (int i = 0; i < n; i++)
                labels[i] = in.readUnsignedByte();
            return labels;
        }
    }
}
