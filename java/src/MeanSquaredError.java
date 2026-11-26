public class MeanSquaredError implements Loss {

    @Override
    public double compute(Matrix a, Matrix y) {
        double loss = 0;
        for (int i = 0; i < a.rows(); i++) {
            double fark = a.get(i, 0) - y.get(i, 0);
            loss += 0.5 * fark * fark;
        }
        return loss;
    }

    @Override
    public Matrix gradient(Matrix a, Matrix y) {
        return a.subtract(y);
    }
}
