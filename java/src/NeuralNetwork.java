import java.util.ArrayList;
import java.util.List;

public class NeuralNetwork {
    private List<Layer> layers = new ArrayList<>();

    public NeuralNetwork add(Layer layer) {
        layers.add(layer);
        return this;
    }

    public Matrix forward(Matrix x) {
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

    public void train(Dataset data, Loss loss, double lr, int epochs) {
        int printEvery = Math.max(1, epochs / 10);

        for (int epoch = 1; epoch <= epochs; epoch++) {
            double total = 0;
            for (int i = 0; i < data.size(); i++) {
                Matrix x = data.getInput(i);
                Matrix y = data.getTarget(i);

                Matrix a = forward(x);
                total += loss.compute(a, y);
                backward(loss.gradient(a, y), lr);
            }
            if (epoch % printEvery == 0)
                System.out.println("Epoch " + epoch + "  ortalama loss = " + total / data.size());
        }
    }

    public Matrix predict(Matrix x) {
        return forward(x);
    }

    public double evaluate(Dataset data) {
        int correct = 0;
        for (int i = 0; i < data.size(); i++) {
            int tahmin = argmax(predict(data.getInput(i)));
            int dogru = argmax(data.getTarget(i));
            if (tahmin == dogru) correct++;
        }
        return (double) correct / data.size();
    }

    private static int argmax(Matrix m) {
        int best = 0;
        for (int i = 1; i < m.rows(); i++)
            if (m.get(i, 0) > m.get(best, 0)) best = i;
        return best;
    }
}
