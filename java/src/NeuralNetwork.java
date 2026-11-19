import java.util.ArrayList;
import java.util.List;

public class NeuralNetwork {
    private List<Layer> layers = new ArrayList<>();

    public NeuralNetwork add(Layer layer) {
        layers.add(layer);
        return this;
    }

    // forward'u buraya sen yaz
    public Matrix forward(Matrix x){
        Matrix current = x;                  // sopa başlangıçta girdide
        for (Layer layer : layers) {
            current = layer.forward(current);  // sopayı al, işle, geri koy
        }
        return current;                      // sopa en sonda: son katmanın çıktısı
    }
}