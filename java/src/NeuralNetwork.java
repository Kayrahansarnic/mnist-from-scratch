import java.util.ArrayList;
import java.util.List;

public class NeuralNetwork {
    private List<Layer> layers = new ArrayList<>();

    public NeuralNetwork add(Layer layer) {
        layers.add(layer);
        return this;
    }

    public Matrix forward(Matrix x){
        Matrix current = x;
        for (Layer layer : layers) {
            current = layer.forward(current);
        }
        return current;
    }

    public void backward(Matrix grad, double lr) {
        for (int i = layers.size() - 1; i >= 0; i--) {
            grad = layers.get(i).backward(grad, lr);
        }
    }
}