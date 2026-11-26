import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;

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

    @Override
    public Matrix getInput(int i) {
        Matrix x = new Matrix(images[i].length, 1);
        for (int p = 0; p < images[i].length; p++) {
            x.set(p, 0, (images[i][p] & 0xFF) / 255.0);
        }
        return x;
    }

    @Override
    public Matrix getTarget(int i) {
        Matrix y = new Matrix(10, 1);
        y.set(labels[i], 0, 1.0);
        return y;
    }

    public int getLabel(int i) {
        return labels[i];
    }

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
