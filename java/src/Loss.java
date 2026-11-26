public interface Loss {

    double compute(Matrix a, Matrix y);

    Matrix gradient(Matrix a, Matrix y);
}
