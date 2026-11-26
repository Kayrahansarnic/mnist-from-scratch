import java.util.Random;

/**
 * Tam bağlı katman: z = W × x + b, ardından a = aktivasyon(z).
 * PyTorch'taki nn.Linear + aktivasyon ikilisinin karşılığı.
 */
public class DenseLayer extends Layer {
    private Matrix W;               // ağırlıklar (çıktı sayısı × girdi sayısı)
    private Matrix b;               // bias (çıktı sayısı × 1)
    private Activation activation;  // Sigmoid, ReLU, ...

    public DenseLayer(int inputSize, int outputSize, Activation activation, Random rng) {
        // Std = 1/√girdi: z'nin aşırı büyüyüp aktivasyonu doyurmasını önler
        this.W = Matrix.random(outputSize, inputSize, 1 / Math.sqrt(inputSize), rng);
        // Bias sıfırla başlar; nöronlar arasındaki simetriyi zaten W kırıyor
        this.b = new Matrix(outputSize, 1);
        this.activation = activation;
    }

    @Override
    public Matrix forward(Matrix input) {
        this.input = input;                     // backward için sakla
        Matrix z = W.multiply(input).add(b);    // karıştır
        this.output = activate(z);              // bük
        return output;
    }

    @Override
    public Matrix backward(Matrix grad, double lr) {
        // 1. Bükmeyi geri sar (zincir kuralı)
        Matrix dz = activationGradient(grad);

        // 2. Suçu dağıt
        Matrix dW = dz.multiply(input.transpose());
        Matrix db = dz;
        Matrix dInput = W.transpose().multiply(dz);   // W güncellenmeden ÖNCE hesaplanmalı

        // 3. Ağırlıkları güncelle (gradient descent: W_yeni = W_eski − lr × dW)
        W = W.subtract(dW.scale(lr));
        b = b.subtract(db.scale(lr));

        // 4. Gradyanı bir önceki katmana ilet
        return dInput;
    }

    // Bük adımı. Alt sınıflar farklı bir aktivasyon için override edebilir.
    protected Matrix activate(Matrix z) {
        return z.map(v -> activation.apply(v));
    }

    // Bükmeyi geri sarar: dz = grad ⊙ aktivasyonun türevi. Alt sınıflar override edebilir.
    protected Matrix activationGradient(Matrix grad) {
        return grad.hadamard(output.map(v -> activation.derivative(v)));
    }
}
