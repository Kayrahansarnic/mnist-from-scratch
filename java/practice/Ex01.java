public class Ex01 {
    public static void main(String[] args) {
        System.out.println(7 / 2);
        System.out.println(7 / 2.0);

        double[] pixels = {0.0, 0.5, 1.0, 0.25};
        double sum = 0;
        // TODO: for döngüsüyle pixels'in her elemanını sum'a ekle

        for (int i = 0; i<4;i++){
            sum += pixels[i];
        }
        double mean = sum / pixels.length;
        System.out.println("ortalama: " + mean);
    }
}
