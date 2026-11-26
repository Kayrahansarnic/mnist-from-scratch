import java.util.Random;

public class SoftmaxLayer extends DenseLayer {

    public SoftmaxLayer(int inputSize, int outputSize, Random rng) {
        super(inputSize, outputSize, null, rng);
    }

    @Override
    protected Matrix activate(Matrix z) {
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

    @Override
    protected Matrix activationGradient(Matrix grad) {
        return grad;
    }
}
