/**
 * Matrix işlemlerini, elle doğrulanmış sonuçlarla karşılaştırır.
 */
public class MatrixTest {

    // Matrisi beklenen değerlerle karşılaştırıp OK ya da HATA yazdırır
    static void check(String name, Matrix actual, double[][] expected) {
        if (actual.rows() != expected.length || actual.cols() != expected[0].length) {
            System.out.println("HATA  " + name + " (boyut yanlış)");
            return;
        }
        for (int i = 0; i < expected.length; i++) {
            for (int j = 0; j < expected[0].length; j++) {
                if (Math.abs(actual.get(i, j) - expected[i][j]) > 1e-9) {
                    System.out.println("HATA  " + name + " (" + i + "," + j + ") konumunda");
                    return;
                }
            }
        }
        System.out.println("OK    " + name);
    }

    public static void main(String[] args) {
        Matrix A = new Matrix(new double[][]{{1, 2, 3}, {4, 5, 6}});
        Matrix B = new Matrix(new double[][]{{7, 8}, {9, 10}, {11, 12}});
        Matrix C = new Matrix(new double[][]{{1, 2}, {3, 4}});
        Matrix D = new Matrix(new double[][]{{5, 6}, {7, 8}});

        check("multiply", A.multiply(B), new double[][]{{58, 64}, {139, 154}});
        check("add", A.add(A), new double[][]{{2, 4, 6}, {8, 10, 12}});
        check("transpose", A.transpose(), new double[][]{{1, 4}, {2, 5}, {3, 6}});
        check("multiply x transpose", A.multiply(A.transpose()), new double[][]{{14, 32}, {32, 77}});
        check("subtract", C.subtract(D), new double[][]{{-4, -4}, {-4, -4}});
        check("scale", C.scale(2), new double[][]{{2, 4}, {6, 8}});
        check("hadamard", C.hadamard(D), new double[][]{{5, 12}, {21, 32}});

        // Farklı boyutlu matrisleri toplamak hata fırlatmalı
        try {
            A.add(B);
            System.out.println("HATA  add farklı boyut: hata fırlatmadı");
        } catch (IllegalArgumentException e) {
            System.out.println("OK    add farklı boyut: " + e.getMessage());
        }
    }
}
