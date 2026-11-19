import java.util.Random;

public class DenseLayerTest {
    public static void main(String[] args) {
        DenseLayer layer = new DenseLayer(3, 2, new Sigmoid(), new Random(42));
        Matrix x = new Matrix(new double[][]{{1}, {2}, {3}});
        Matrix y = new Matrix(new double[][]{{1}, {0}});
        double lr = 0.1;

        for (int step = 0; step <= 100; step++) {
            Matrix a = layer.forward(x);
            Matrix err = a.subtract(y);

            double loss = 0;
            for (int i = 0; i < err.rows(); i++)
                loss += 0.5 * err.get(i, 0) * err.get(i, 0);

            layer.backward(err, lr);

            if (step % 10 == 0)
                System.out.println("step " + step + "  loss = " + loss);
        }

        System.out.println("\nSon tahmin:");
        layer.forward(x).print();
    }
}