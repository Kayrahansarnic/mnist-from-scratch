public class Ex10 {
    public static void main(String[] args) {
        Matrix m = new Matrix(2, 3);
        m.set(0, 0, 1.5);
        m.set(1, 2, -2.0);

        System.out.println(m.rows() + "x" + m.cols());
        System.out.println(m.get(0, 0) + " " + m.get(1, 2) + " " + m.get(0, 1));

        // System.out.println(m.data[0][0]);   // bu satırı açınca ne oluyor?
    }
}