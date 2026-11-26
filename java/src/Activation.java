/**
 * Bir aktivasyon fonksiyonunun ne yapması gerektiğini tanımlayan sözleşme.
 * Sigmoid ve ReLU bu interface'i uygular; katmanlar sadece Activation tipini bilir (polymorphism).
 */
public interface Activation {

    // Aktivasyonun kendisi: z değerini "büker"
    double apply(double x);

    // Türev, aktivasyonun ÇIKTISI (a) cinsinden.
    // Backward'da elimizde z değil a olduğu için bu şekilde tanımlandı.
    double derivative(double a);
}
