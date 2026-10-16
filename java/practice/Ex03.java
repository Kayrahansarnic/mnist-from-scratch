public class Ex03 {
    static double dot(double[] a, double[] b) {
        // TODO: uzunluklar farklıysa: throw new IllegalArgumentException("boyutlar farkli: " + ...);
        // TODO: a[0]*b[0] + a[1]*b[1] + ... toplamını döndür

        double sum = 0;

        if(a.length != b.length){
            throw new IllegalArgumentException("boyutlar farkli: ");
        }
        else {
            for(int i = 0;i < a.length;i++){
                sum += (a[i]*b[i]);
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        double[] x = {1, 2, 3};
        double[] w = {4, 5, 6};
        System.out.println(dot(x, w));
        System.out.println(dot(new double[]{1, 2}, w));   // hata vermeli
    }
}
