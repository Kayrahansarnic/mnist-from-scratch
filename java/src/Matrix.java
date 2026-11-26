import java.util.Random;
import java.util.function.DoubleUnaryOperator;

/**
 * Ağın bütün hesaplarını yapan matris sınıfı.
 * Veri private tutulur; dışarıdan sadece get/set ve işlem metotlarıyla erişilir (encapsulation).
 */
public class Matrix {
    private final double[][] data;

    // Verilen boyutta, içi sıfırlarla dolu bir matris oluşturur
    public Matrix(int rows, int cols) {
        data = new double[rows][cols];
    }

    // Verilen diziyi kopyalayarak bir matris oluşturur.
    // Kopyalama sayesinde dışarıdaki dizi değişse bile matris etkilenmez.
    public Matrix(double[][] data) {
        this.data = new double[data.length][data[0].length];
        for (int i = 0; i < data.length; i++)
            for (int j = 0; j < data[0].length; j++)
                this.data[i][j] = data[i][j];
    }

    // Ortalaması 0, standart sapması std olan rastgele sayılarla dolu bir matris oluşturur.
    // Katmanların ağırlıklarını başlatmak için kullanılır.
    public static Matrix random(int rows, int cols, double std, Random rng) {
        Matrix m = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                m.set(i, j, rng.nextGaussian() * std);
        return m;
    }

    public int rows() {
        return data.length;
    }

    public int cols() {
        return data[0].length;
    }

    public double get(int i, int j) {
        return data[i][j];
    }

    public void set(int i, int j, double value) {
        data[i][j] = value;
    }

    // Matris çarpımı: (m x n) × (n x p) = (m x p)
    public Matrix multiply(Matrix other) {
        if (cols() != other.rows())
            throw new IllegalArgumentException(
                    "Çarpım için boyutlar uyuşmuyor: " + rows() + "x" + cols() + " ve " + other.rows() + "x" + other.cols());

        Matrix result = new Matrix(rows(), other.cols());
        for (int i = 0; i < rows(); i++) {
            for (int j = 0; j < other.cols(); j++) {
                double s = 0;
                for (int k = 0; k < cols(); k++) {
                    s += get(i, k) * other.get(k, j);
                }
                result.set(i, j, s);
            }
        }
        return result;
    }

    // Eleman bazlı toplama
    public Matrix add(Matrix other) {
        checkSameSize(other);
        Matrix result = new Matrix(rows(), cols());
        for (int i = 0; i < rows(); i++)
            for (int j = 0; j < cols(); j++)
                result.set(i, j, get(i, j) + other.get(i, j));
        return result;
    }

    // Eleman bazlı çıkarma
    public Matrix subtract(Matrix other) {
        checkSameSize(other);
        Matrix result = new Matrix(rows(), cols());
        for (int i = 0; i < rows(); i++)
            for (int j = 0; j < cols(); j++)
                result.set(i, j, get(i, j) - other.get(i, j));
        return result;
    }

    // Eleman bazlı çarpma (Hadamard çarpımı)
    public Matrix hadamard(Matrix other) {
        checkSameSize(other);
        Matrix result = new Matrix(rows(), cols());
        for (int i = 0; i < rows(); i++)
            for (int j = 0; j < cols(); j++)
                result.set(i, j, get(i, j) * other.get(i, j));
        return result;
    }

    // Her elemanı bir sayıyla çarpar
    public Matrix scale(double k) {
        Matrix result = new Matrix(rows(), cols());
        for (int i = 0; i < rows(); i++)
            for (int j = 0; j < cols(); j++)
                result.set(i, j, get(i, j) * k);
        return result;
    }

    // Satırları sütun, sütunları satır yapar
    public Matrix transpose() {
        Matrix result = new Matrix(cols(), rows());
        for (int i = 0; i < rows(); i++)
            for (int j = 0; j < cols(); j++)
                result.set(j, i, get(i, j));
        return result;
    }

    // Her elemana verilen fonksiyonu uygular (örneğin bir aktivasyon fonksiyonu)
    public Matrix map(DoubleUnaryOperator f) {
        Matrix result = new Matrix(rows(), cols());
        for (int i = 0; i < rows(); i++)
            for (int j = 0; j < cols(); j++)
                result.set(i, j, f.applyAsDouble(get(i, j)));
        return result;
    }

    @Override
    public String toString() {
        String string = "";
        for (int i = 0; i < rows(); i++) {
            for (int j = 0; j < cols(); j++) {
                string += data[i][j] + " ";
            }
            string += "\n";
        }
        return string;
    }

    public void print() {
        System.out.println(this);
    }

    // Eleman bazlı işlemler için iki matrisin aynı boyutta olduğunu kontrol eder.
    // Sadece sınıfın kendi içinden kullanıldığı için private.
    private void checkSameSize(Matrix other) {
        if (cols() != other.cols() || rows() != other.rows()) {
            throw new IllegalArgumentException(
                    "Boyutlar uyuşmuyor: " + rows() + "x" + cols() + " ve " + other.rows() + "x" + other.cols());
        }
    }
}
