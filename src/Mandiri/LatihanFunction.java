package Mandiri;

public class LatihanFunction {
    public static void main(String[] args) {
        int number = 50;
        String nama = "kocag";
        System.out.println(nama);

        String namaModif = String.join("-", nama ,"hidup" , "sentosa");
        System.out.println(namaModif);
    }

    static int hitungJumlahAngka(int... angka) {
        int hasil = 0;
        for (int i : angka) {
            hasil += i;
        }
        return hasil;
    }
}
