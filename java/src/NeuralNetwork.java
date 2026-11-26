import java.util.ArrayList;
import java.util.List;

/**
 * Katmanları sırayla tutan ve eğiten sinir ağı. PyTorch'taki nn.Sequential'ın karşılığı.
 * Liste sadece Layer tipini bilir; içindeki DenseLayer mı SoftmaxLayer mı olduğunu bilmez (polymorphism).
 */
public class NeuralNetwork {
    private List<Layer> layers = new ArrayList<>();

    // Ağa bir katman ekler. Ağın kendisini döndürdüğü için çağrılar zincirlenebilir:
    // new NeuralNetwork().add(...).add(...)
    public NeuralNetwork add(Layer layer) {
        layers.add(layer);
        return this;
    }

    // Katmanları baştan sona gezer: her katmanın çıktısı bir sonrakinin girdisi olur
    public Matrix forward(Matrix x) {
        Matrix current = x;
        for (Layer layer : layers) {
            current = layer.forward(current);
        }
        return current;
    }

    // Katmanları sondan başa gezer: her katman kendini günceller ve gradyanı bir öncekine iletir
    public void backward(Matrix grad, double lr) {
        for (int i = layers.size() - 1; i >= 0; i--) {
            grad = layers.get(i).backward(grad, lr);
        }
    }

    // Öğrenme döngüsü: tahmin et → hatayı ölç → suçluyu bul → düzelt
    public void train(Dataset data, Loss loss, double lr, int epochs) {
        int printEvery = Math.max(1, epochs / 10);

        for (int epoch = 1; epoch <= epochs; epoch++) {
            double total = 0;
            for (int i = 0; i < data.size(); i++) {
                Matrix x = data.getInput(i);
                Matrix y = data.getTarget(i);

                Matrix a = forward(x);                  // 1. tahmin et
                total += loss.compute(a, y);            // 2. hatayı ölç
                backward(loss.gradient(a, y), lr);      // 3-4. suçluyu bul, düzelt
            }
            if (epoch % printEvery == 0)
                System.out.println("Epoch " + epoch + "  ortalama loss = " + total / data.size());
        }
    }

    // Eğitilmiş ağla tahmin yapar
    public Matrix predict(Matrix x) {
        return forward(x);
    }

    // Doğru tahmin oranını döndürür (0-1 arası)
    public double evaluate(Dataset data) {
        int correct = 0;
        for (int i = 0; i < data.size(); i++) {
            int tahmin = argmax(predict(data.getInput(i)));
            int dogru = argmax(data.getTarget(i));
            if (tahmin == dogru) correct++;
        }
        return (double) correct / data.size();
    }

    // En büyük değerin satır numarasını döndürür
    private static int argmax(Matrix m) {
        int best = 0;
        for (int i = 1; i < m.rows(); i++)
            if (m.get(i, 0) > m.get(best, 0)) best = i;
        return best;
    }
}
