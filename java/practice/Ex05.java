public class Ex05 {
    static double[] matVec(double[][] W, double[] x) {
        // TODO: W.length uzunluğunda bir sonuç dizisi oluştur
        // TODO: her satır için iç çarpımı hesapla (Ex03.dot kullanabilirsin)

        double[] solution = new double[W.length];
        for(int i = 0;i < W.length;i++){
                solution [i] = Ex03.dot(W[i], x);

        }
        return solution;
    }

    public static void main(String[] args) {
        double[][] W = {{1, 2, 3},
                {4, 5, 6}};
        double[] x = {1, 1, 1};
        System.out.println(java.util.Arrays.toString(matVec(W, x)));
    }
}
