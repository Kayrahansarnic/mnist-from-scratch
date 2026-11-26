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
