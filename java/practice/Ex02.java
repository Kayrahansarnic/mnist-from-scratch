public class Ex02 {
    static int argmax(double[] a) {
        // TODO: en büyük elemanın indeksini döndür

        int best = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] > a[best]) {
                best = i;
            }
        }
        return best;
    }
    public static void main(String[] args) {
        double[] probs = {0.10, 0.05, 0.70, 0.15};
        System.out.println("tahmin: " + argmax(probs));

        double[] probs2 = {0.30, 0.10, 0.25, 0.35};
        System.out.println("tahmin: " + argmax(probs2));
    }
}