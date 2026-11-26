import java.util.Random;

public class DenseLayer extends Layer {

    protected Matrix activate(Matrix z) {
        return z.map(v -> activation.apply(v));
    }

    protected Matrix activationGradient(Matrix grad) {
        return grad.hadamard(output.map(v -> activation.derivative(v)));
    }

    private Matrix W;
    private Matrix b;
    private Activation activation;

        public DenseLayer(int inputSize, int outputSize, Activation activation, Random rng){
            this.W = Matrix.random(outputSize, inputSize,  1 / Math.sqrt(inputSize), rng);
            this.b = new Matrix(outputSize, 1);
            this.activation = activation;
        }

    @Override
    public Matrix forward(Matrix input) {
        this.input = input;
        Matrix z = W.multiply(input).add(b);
        this.output = activate(z);
        return output;
    }

    @Override
    public Matrix backward(Matrix grad, double lr) {

        Matrix dz = activationGradient(grad);

        Matrix dW = dz.multiply(input.transpose());
        Matrix db = dz;
        Matrix dInput = W.transpose().multiply(dz);

        W = W.subtract(dW.scale(lr));
        b = b.subtract(db.scale(lr));

        return dInput;
    }

}
