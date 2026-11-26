/**
 * ReLU aktivasyonu: negatif değerleri 0 yapar, pozitifleri olduğu gibi bırakır.
 * Türevi pozitif bölgede hep 1 olduğu için gizli katmanlarda Sigmoid'den daha hızlı öğrenir.
 */
public class ReLU implements Activation {

    @Override
    public double apply(double x) {
        return Math.max(0, x);
    }

    @Override
    public double derivative(double a) {
        return a > 0 ? 1 : 0;
    }
}
