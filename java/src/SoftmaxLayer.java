import java.util.Random;

/**
 * Çıkış katmanı: DenseLayer'ın aynısı, ama aktivasyon olarak Softmax kullanır.
 * Ağırlıkları ve W × x + b hesabını üst sınıftan miras alır;
 * sadece farklı olan iki adımı (activate ve activationGradient) override eder.
 * CrossEntropy loss ile birlikte kullanılmalıdır.
 */
public class SoftmaxLayer extends DenseLayer {

    public SoftmaxLayer(int inputSize, int outputSize, Random rng) {
        // Aktivasyon nesnesi kullanılmıyor; onu kullanan iki metodu override ediyoruz
        super(inputSize, outputSize, null, rng);
    }

    // Softmax: çıkışları toplamı 1 olan olasılıklara çevirir
    @Override
    protected Matrix activate(Matrix z) {
        // En büyük değeri çıkarmak sonucu değiştirmez, ama exp()'in taşmasını önler
        double max = z.get(0, 0);
        for (int i = 1; i < z.rows(); i++)
            max = Math.max(max, z.get(i, 0));
        final double m = max;

        Matrix e = z.map(v -> Math.exp(v - m));
        double sum = 0;
        for (int i = 0; i < e.rows(); i++)
            sum += e.get(i, 0);
        return e.scale(1.0 / sum);
    }

    // Softmax + CrossEntropy birlikte kullanıldığında gelen gradyan (a − y) zaten dz'dir
    @Override
    protected Matrix activationGradient(Matrix grad) {
        return grad;
    }
}
