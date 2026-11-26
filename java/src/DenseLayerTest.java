import java.util.Random;

public class DenseLayerTest {
    public static void main(String[] args) {
        DenseLayer layer = new DenseLayer(3, 2, new Sigmoid(), new Random(42));
        Loss loss = new MeanSquaredError();
        Matrix x = new Matrix(new double[][]{{1}, {2}, {3}});
        Matrix y = new Matrix(new double[][]{{1}, {0}});
        double lr = 0.1;

        for (int step = 0; step <= 100; step++) {
            Matrix a = layer.forward(x);
            double l = loss.compute(a, y);
            layer.backward(loss.gradient(a, y), lr);

            if (step % 10 == 0)
                System.out.println("step " + step + "  loss = " + l);
        }

        System.out.println("\nSon tahmin:");
        layer.forward(x).print();
    }
}
