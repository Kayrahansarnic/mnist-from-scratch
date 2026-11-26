import java.util.Random;

public class XorTest {
    public static void main(String[] args) {
        Random rng = new Random(42);
        NeuralNetwork net = new NeuralNetwork()
                .add(new DenseLayer(2, 4, new Sigmoid(), rng))
                .add(new DenseLayer(4, 1, new Sigmoid(), rng));
        Loss loss = new MeanSquaredError();
        double lr = 0.5;

        double[][][] X = {{{0},{0}}, {{0},{1}}, {{1},{0}}, {{1},{1}}};
        double[][][] Y = {{{0}}, {{1}}, {{1}}, {{0}}};

        for (int epoch = 0; epoch <= 5000; epoch++) {
            double total = 0;
            for (int n = 0; n < 4; n++) {
                Matrix x = new Matrix(X[n]);
                Matrix y = new Matrix(Y[n]);

                Matrix a = net.forward(x);
                total += loss.compute(a, y);
                net.backward(loss.gradient(a, y), lr);
            }
            if (epoch % 500 == 0)
                System.out.println("epoch " + epoch + "  loss = " + total);
        }

        System.out.println();
        for (int n = 0; n < 4; n++) {
            Matrix a = net.forward(new Matrix(X[n]));
            System.out.printf("%d XOR %d = %.3f%n", (int) X[n][0][0], (int) X[n][1][0], a.get(0, 0));
        }
    }
}
