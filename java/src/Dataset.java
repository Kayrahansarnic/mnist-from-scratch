/**
 * Bir veri setinin ne sağlaması gerektiğini tanımlayan sözleşme.
 * NeuralNetwork.train sadece bu üç metodu kullanır; verinin XOR'dan mı MNIST'ten mi geldiğini bilmez.
 */
public interface Dataset {

    // Kaç örnek var
    int size();

    // i. örneğin girdisi
    Matrix getInput(int i);

    // i. örneğin doğru cevabı
    Matrix getTarget(int i);
}
