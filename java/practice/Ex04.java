public class Ex04 {
    public static void main(String[] args) {
        double[][] m = new double[3][4];
        // TODO 1: her m[i][j] hücresine i * 10 + j yaz
        // TODO 2: matrisi satır satır yazdır

        for(int i = 0;i < m.length; i++){
            for(int j = 0; j < 4; j++){
                m[i][j] = i*10 + j;
                System.out.print(m[i][j] + " ");
            }
            System.out.println("");
        }


        System.out.println("satir: " + m.length + ", sutun: " + m[0].length);
    }
}
