import java.util.Random;

public class NeuralNetworkTest {
    public static void main(String[] args) {
        Random rng = new Random(42);
        NeuralNetwork net = new NeuralNetwork()
                .add(new DenseLayer(2, 4, new Sigmoid(), rng))
                .add(new DenseLayer(4, 1, new Sigmoid(), rng));

        Matrix x = new Matrix(new double[][]{{1}, {0}});
        Matrix out = net.forward(x);
        System.out.println("Boyut: " + out.rows() + "x" + out.cols());
        out.print();
    }
}