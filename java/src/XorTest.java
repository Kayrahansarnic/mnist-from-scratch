import java.util.Random;

/**
 * Bütün yapıyı XOR problemiyle test eder.
 * Gizli katmanda ReLU, çıkışta Sigmoid; ReLU'yu Sigmoid ile değiştirmek tek satırlık bir iş (polymorphism).
 */
public class XorTest {
    public static void main(String[] args) {
        Random rng = new Random(42);
        NeuralNetwork net = new NeuralNetwork()
                .add(new DenseLayer(2, 4, new ReLU(), rng))
                .add(new DenseLayer(4, 1, new Sigmoid(), rng));
        Dataset data = new XorDataset();

        net.train(data, new MeanSquaredError(), 0.5, 5000);

        System.out.println();
        for (int i = 0; i < data.size(); i++) {
            Matrix x = data.getInput(i);
            System.out.printf("%.0f XOR %.0f = %.3f%n", x.get(0, 0), x.get(1, 0), net.predict(x).get(0, 0));
        }
    }
}
