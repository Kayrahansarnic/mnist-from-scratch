import java.io.*;

public class Ex09 {
    public static void main(String[] args) throws IOException {
        DataInputStream img = new DataInputStream(new FileInputStream(
                "../data/train-images-idx3-ubyte/train-images-idx3-ubyte"));
        DataInputStream lbl = new DataInputStream(new FileInputStream(
                "../data/train-labels-idx1-ubyte/train-labels-idx1-ubyte"));

        // TODO 1: img'nin 16 baytlık başlığını atla (4 kez readInt)
        // TODO 2: lbl'nin 8 baytlık başlığını atla (2 kez readInt)

        img.readInt();
        img.readInt();
        img.readInt();
        img.readInt();

        lbl.readInt();
        lbl.readInt();

        byte[] pixels = new byte[28 * 28];
        img.readFully(pixels);              // ilk resmin 784 pikseli
        int label = lbl.readUnsignedByte(); // ilk etiket

        // TODO 3: 28 satır x 28 sütun yazdır
        //   r. satır, c. sütundaki piksel: pixels[r * 28 + c] & 0xFF

        for (int r = 0; r < 28; r++) {
            for (int c = 0; c < 28; c++) {
                int v = pixels[r * 28 + c] & 0xFF;
                if (v > 128) System.out.print("##");
                else         System.out.print("  ");
            }
            System.out.println();
        }

        System.out.println("label: " + label);
        img.close();
        lbl.close();

    }

}
