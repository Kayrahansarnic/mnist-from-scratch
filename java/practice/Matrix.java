public class Matrix {
    private final double[][] data;

    public Matrix(int rows, int cols) {
        // TODO: data'yı rows x cols boyutunda oluştur
        data = new double[rows][cols];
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

    public void set(int i, int j, double[][] value) {
        data[i][j] = value;

    }

    public Matrix multiply(Matrix other) {
        // TODO 1: cols() != other.rows() ise IllegalArgumentException fırlat
        // TODO 2: rows() x other.cols() boyutunda bir sonuç Matrix'i oluştur
        // TODO 3: üç iç içe döngüyle doldur ve döndür
        if(cols() != other.rows())
            throw new IllegalArgumentException("boyutlar uyusmuyor");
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

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (double[] row : data) sb.append(java.util.Arrays.toString(row)).append("\n");
        return sb.toString();
    }

    public Matrix transpose() {
    }

    public boolean add(Matrix b) {
    }
}