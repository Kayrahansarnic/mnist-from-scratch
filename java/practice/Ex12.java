interface Activation {
    double apply(double x);
}

class ReLU implements Activation {
    public double apply(double x) {
        // TODO: x pozitifse x, değilse 0
        if(x > 0)
            return x;
        else
            return 0;
    }
}

class Sigmoid implements Activation {
    public double apply(double x) {
        // TODO: 1 / (1 + e^(-x))
        return 1/ (1 + Math.exp(-x));
    }
}

public class Ex12 {
    public static void main(String[] args) {
        Activation[] list = {new ReLU(), new Sigmoid()};
        double[] inputs = {-2, 0, 2};

        for (Activation f : list) {
            System.out.print(f.getClass().getSimpleName() + ":");
            for (double x : inputs) System.out.printf(" %.4f", f.apply(x));
            System.out.println();
        }
    }
}