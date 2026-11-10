import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class MnistLoader {

    public static byte[][] loadImages(String path) throws IOException {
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

    public static int[] loadLabels(String path) throws IOException {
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

    // 784 baytlık resmi 784x1'lik, 0-1 arası bir girdi matrisine çevirir
    public static Matrix toInput(byte[] image) {
        Matrix x = new Matrix(image.length, 1);
        for (int i = 0; i < image.length; i++)
            x.set(i, 0, (image[i] & 0xFF) / 255.0);
        return x;
    }

    public static void printDigit(byte[] image) {
        for (int r = 0; r < 28; r++) {
            StringBuilder line = new StringBuilder();
            for (int c = 0; c < 28; c++) {
                int p = image[r * 28 + c] & 0xFF;
                line.append(p > 170 ? '#' : p > 85 ? '+' : p > 0 ? '.' : ' ');
            }
            System.out.println(line);
        }
    }
}
