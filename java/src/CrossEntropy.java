public class CrossEntropy implements Loss {

    @Override
    public double compute(Matrix a, Matrix y) {
        double loss = 0;
        for (int i = 0; i < a.rows(); i++) {
            loss -= y.get(i, 0) * Math.log(a.get(i, 0) + 1e-12);
        }
        return loss;
    }

    @Override
    public Matrix gradient(Matrix a, Matrix y) {
        return a.subtract(y);
    }
}
