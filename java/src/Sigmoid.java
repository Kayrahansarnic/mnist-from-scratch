/**
 * Sigmoid aktivasyonu: çıktıyı 0 ile 1 arasına sıkıştırır.
 * Çıkışında 0-1 arası bir sonuç istenen katmanlarda kullanılır (örneğin XOR).
 */
public class Sigmoid implements Activation {

    @Override
    public double apply(double x) {
        return 1 / (1 + Math.exp(-x));
    }

    @Override
    public double derivative(double a) {
        return a * (1 - a);
    }
}
