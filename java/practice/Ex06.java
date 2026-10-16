public class Ex06 {
    static double[] softmax(double[] z) {
        // TODO 1: z'nin en büyük elemanını bul
        // TODO 2: her eleman için Math.exp(z[i] - max), toplamı da biriktir
        // TODO 3: her değeri toplama böl

        // 1) En büyük DEĞER (Ex02'ye benziyor, ama bu sefer indeks değil değer tutuyoruz)
        double max = z[0];
        for (int i = 1; i < z.length; i++) {
            if (z[i] > max){
                max = z[i];
            }
        }

        // 2) exp'ler ve toplamları
        double[] e = new double[z.length];
        double sum = 0;
        for (int i = 0; i < z.length; i++) {
            e[i] = Math.exp(z[i] - max);
            sum += e[i];
        }

        // 3) Her birini toplama böl
        for (int i = 0; i < z.length; i++) {
            e[i] = e[i] / sum;
        }
        return e;
    }

    static void show(double[] p) {
        for (double v : p) System.out.printf("%.4f ", v);
        System.out.println();
    }

    public static void main(String[] args) {
        double[] p = softmax(new double[]{1, 2, 3});
        show(p);

        double s = 0;
        for (double v : p) s += v;
        System.out.println("toplam: " + s);

        show(softmax(new double[]{1000, 1001, 1002}));
    }
}