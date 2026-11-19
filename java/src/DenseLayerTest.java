import java.util.Random;

public class DenseLayerTest {
    public static void main(String[] args) {
        DenseLayer layer = new DenseLayer(3, 2, new ReLU(), new Random(42));
        Matrix x = new Matrix(new double[][]{{1}, {2}, {3}});
        layer.forward(x).print();
    }
}