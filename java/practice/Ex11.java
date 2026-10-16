public class Ex11 {
    public static void main(String[] args) {
        Matrix a = new Matrix(2, 3);
        Matrix b = new Matrix(3, 2);
        double[][] av = {{1, 2, 3}, {4, 5, 6}};
        double[][] bv = {{7, 8}, {9, 10}, {11, 12}};
        for (int i = 0; i < 2; i++) for (int j = 0; j < 3; j++) a.set(i, j, av[i][j]);
        for (int i = 0; i < 3; i++) for (int j = 0; j < 2; j++) b.set(i, j, bv[i][j]);

        System.out.print(a.multiply(b));
        a.multiply(a);   // (2x3)·(2x3): hata vermeli
    }
}
