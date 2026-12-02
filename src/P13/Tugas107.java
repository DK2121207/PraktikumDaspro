package P13;

import java.util.Scanner;

public class Tugas107 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int banyakResponden = 10, banyakPertanyaan = 6, jawaban;
        int[][] survei = new int[banyakResponden][banyakPertanyaan];
        double rataPerResponden, rataPerPertanyaan, rataSeluruh;

        // a. Menyimpan hasil survey
        for (int i = 0; i < banyakResponden; i++) {
            System.out.println("Responden ke-" + (i+1));
            for (int j = 0; j < banyakPertanyaan; j++) {
                do {
                    System.out.print(String.format("Masukkan jawaban untuk pertanyaan ke-%d: ", (j+1)));
                    jawaban = sc.nextInt();
                    if (jawaban < 1 || jawaban > 5) {
                        System.out.println("Rentang jawaban yang valid adalah 1-5");
                    }
                } while (jawaban < 1 || jawaban > 5);
                survei[i][j] = jawaban;
            }
        }

        // b. Menampilkan nilai rata-rata untuk setiap responden
        System.out.println();
        for (int i = 0; i < banyakResponden; i++) {
            rataPerResponden = 0;
            System.out.println("Responden ke-"+(i+1));
            for (int j = 0; j < banyakPertanyaan; j++) {
                rataPerResponden += survei[i][j];
            }
            rataPerResponden /= banyakPertanyaan;
            System.out.println("Rata-rata jawaban: " + rataPerResponden);
        }

        // c. Menampilkan nilai rata-rata untuk setiap pertanyaan
        System.out.println();
        for (int i = 0; i < banyakPertanyaan; i++) {
            rataPerPertanyaan = 0;
            System.out.println("Pertanyaan ke-" + (i+1));
            for (int j = 0; j < banyakResponden; j++) {
                rataPerPertanyaan += survei[j][i];
            }
            rataPerPertanyaan /= banyakResponden;
            System.out.println("Rata-rata jawaban: " + rataPerPertanyaan);
        }

        // d. Menampilkan nilai rata-rata secara keseluruhan
        System.out.println();
        rataSeluruh = 0;
        for (int i = 0; i < banyakResponden; i++) {
            for (int j = 0; j < banyakPertanyaan; j++) {
                rataSeluruh += survei[i][j];
            }
        }
        rataSeluruh /= (banyakResponden * banyakPertanyaan);
        System.out.println("Rata-rata dari seluruh jawaban: " + rataSeluruh);
    }
}
