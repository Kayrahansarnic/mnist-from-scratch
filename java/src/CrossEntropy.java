/**
 * Cross-entropy loss: −log(doğru sınıfa verilen olasılık).
 * Emin olup yanılmayı ağır cezalandırır. Sınıflandırmada SoftmaxLayer ile birlikte kullanılır.
 */
public class CrossEntropy implements Loss {

    @Override
    public double compute(Matrix a, Matrix y) {
        double loss = 0;
        for (int i = 0; i < a.rows(); i++) {
            // y one-hot olduğu için sadece doğru sınıfın satırı toplama katkı yapar.
            // 1e-12, log(0)'dan kaçmak için.
            loss -= y.get(i, 0) * Math.log(a.get(i, 0) + 1e-12);
        }
        return loss;
    }

    // Softmax ile birlikte kullanıldığında gradyan sadece a − y olur
    @Override
    public Matrix gradient(Matrix a, Matrix y) {
        return a.subtract(y);
    }
}
