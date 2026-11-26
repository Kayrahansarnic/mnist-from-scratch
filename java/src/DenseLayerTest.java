import java.util.Random;

/**
 * Tek bir DenseLayer'ın öğrenebildiğini test eder: loss her adımda düşmeli,
 * tahmin [1, 0] hedefine yaklaşmalı.
 */
public class DenseLayerTest {
    public static void main(String[] args) {
        DenseLayer layer = new DenseLayer(3, 2, new Sigmoid(), new Random(42));
        Loss loss = new MeanSquaredError();
        Matrix x = new Matrix(new double[][]{{1}, {2}, {3}});
        Matrix y = new Matrix(new double[][]{{1}, {0}});   // hedef
        double lr = 0.1;

        for (int step = 0; step <= 100; step++) {
            Matrix a = layer.forward(x);                    // 1. tahmin et
            double l = loss.compute(a, y);                  // 2. hatayı ölç
            layer.backward(loss.gradient(a, y), lr);        // 3-4. suçluyu bul, düzelt

            if (step % 10 == 0)
                System.out.println("step " + step + "  loss = " + l);
        }

        System.out.println("\nSon tahmin:");
        layer.forward(x).print();
    }
}
