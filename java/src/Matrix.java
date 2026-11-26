import java.util.Random;
import java.util.function.DoubleUnaryOperator;

public class Matrix {
    private final double[][] data;

    public Matrix(int rows, int cols) {
        data = new double[rows][cols];
    }

    public Matrix(double[][] data) {
        this.data = new double[data.length][data[0].length];
        for (int i = 0; i < data.length; i++)
            for (int j = 0; j < data[0].length; j++)
                this.data[i][j] = data[i][j];
    }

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

    public Matrix add(Matrix other) {
        checkSameSize(other);
        Matrix result = new Matrix(rows(), cols());
        for (int i = 0; i < rows(); i++)
            for (int j = 0; j < cols(); j++)
                result.set(i, j, get(i, j) + other.get(i, j));
        return result;
    }

    public Matrix subtract(Matrix other) {
        checkSameSize(other);
        Matrix result = new Matrix(rows(), cols());
        for (int i = 0; i < rows(); i++)
            for (int j = 0; j < cols(); j++)
                result.set(i, j, get(i, j) - other.get(i, j));
        return result;
    }

    public Matrix hadamard(Matrix other) {
        checkSameSize(other);
        Matrix result = new Matrix(rows(), cols());
        for (int i = 0; i < rows(); i++)
            for (int j = 0; j < cols(); j++)
                result.set(i, j, get(i, j) * other.get(i, j));
        return result;
    }

    public Matrix scale(double k) {
        Matrix result = new Matrix(rows(), cols());
        for (int i = 0; i < rows(); i++)
            for (int j = 0; j < cols(); j++)
                result.set(i, j, get(i, j) * k);
        return result;
    }

    public Matrix transpose() {
        Matrix result = new Matrix(cols(), rows());
        for (int i = 0; i < rows(); i++)
            for (int j = 0; j < cols(); j++)
                result.set(j, i, get(i, j));
        return result;
    }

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

    private void checkSameSize(Matrix other) {
        if (cols() != other.cols() || rows() != other.rows()) {
            throw new IllegalArgumentException(
                    "Boyutlar uyuşmuyor: " + rows() + "x" + cols() + " ve " + other.rows() + "x" + other.cols());
        }
    }
}
