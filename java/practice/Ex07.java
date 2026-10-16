public class Ex07 {
    public static void main(String[] args) {
        byte b = (byte) 200;
        System.out.println(b);
        System.out.println(b & 0xFF);


        byte[] raw = {(byte) 0, (byte) 128, (byte) 255};
        // TODO: raw'daki her byte'ı 0-255 arası int olarak yazdır

        for(int i = 0;i< raw.length;i++){
            System.out.println(raw[i] & 0xFF);
        }

    }
}