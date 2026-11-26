/**
 * Hatanın nasıl ölçüleceğini tanımlayan sözleşme.
 * XOR'da MeanSquaredError, MNIST'te CrossEntropy kullanılır; ağın kodu ikisinde de aynı kalır.
 */
public interface Loss {

    // Hatanın büyüklüğünü döndürür (eğitimi takip etmek için). a: tahmin, y: doğru cevap
    double compute(Matrix a, Matrix y);

    // Geri yayılımın başlangıç noktası olan gradyanı döndürür
    Matrix gradient(Matrix a, Matrix y);
}
