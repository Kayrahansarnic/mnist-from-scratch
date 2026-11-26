public abstract class Layer {
    protected Matrix input;
    protected Matrix output;

    public abstract Matrix forward(Matrix input);

    public abstract Matrix backward(Matrix grad, double lr);
}
