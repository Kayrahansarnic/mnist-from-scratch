/**
 * Sigmoid ve ReLU'yu aynı test koduyla dener.
 * test metodu sadece Activation tipini bilir; hangi apply'ın çalışacağına Java çalışma anında karar verir.
 */
public class ActivationTest {

    public static void test(String name, Activation act) {
        double[] values = {-2, 0, 3};
        System.out.println(name + ":");
        for (double x : values) {
            double a = act.apply(x);
            double d = act.derivative(a);
            System.out.println("x = " + x + "  apply = " + a + "  derivative = " + d);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Activation act = new Sigmoid();
        test("Sigmoid", act);

        act = new ReLU();
        test("ReLU", act);
    }
}
