public class ReLU implements Activation {

    @Override
    public double apply(double x) {
        return Math.max(0, x);
    }

    @Override
    public double derivative(double a) {
        if(a > 0){
            return 1;
        }
        else
            return 0;

    }
}
