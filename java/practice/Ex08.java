import java.io.*;

public class Ex08 {
    public static void main(String[] args) throws IOException {
        String path = "../data/train-images-idx3-ubyte/train-images-idx3-ubyte";
        DataInputStream in = new DataInputStream(new FileInputStream(path));

        int magic = in.readInt();
        // TODO: count, rows ve cols'u da aynı şekilde oku
        int count = in.readInt();
        int rows = in.readInt();
        int cols = in.readInt();
        in.close();

        System.out.println(magic + " " + count + " " + rows + " " + cols);
        // TODO: magic 2051 değilse: throw new IOException("not an image file: " + magic);
        if (magic != 2051)
            throw new IOException("not an image file: " + magic);
    }
}