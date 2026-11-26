/**
 * Bütün katmanların türediği soyut sınıf.
 * forward ve backward'ın gövdesi olmadığı için Layer'dan doğrudan nesne oluşturulamaz;
 * önce bu iki metodu yazan bir alt sınıf gerekir (DenseLayer gibi).
 * Interface yerine abstract class olmasının sebebi, alt sınıflarla paylaşılan alanlar (input, output) tutması.
 */
public abstract class Layer {
    protected Matrix input;    // katmana son gelen girdi (backward'da dW hesabı için)
    protected Matrix output;   // katmanın son ürettiği çıktı (aktivasyonun türevi için)

    // Girdiyi alır, katmanın çıktısını döndürür
    public abstract Matrix forward(Matrix input);

    // Gradyanı alır, ağırlıkları günceller,
    // bir önceki katmana gidecek gradyanı döndürür
    public abstract Matrix backward(Matrix grad, double lr);
}
