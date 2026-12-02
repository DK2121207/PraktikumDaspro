package P13;

import java.util.Scanner;

public class SIAKAD07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int baris, kolom;
        // int[][] nilai = new int[4][3];
        int[][] nilai;

        do {
            System.out.print("Masukkan jumlah mahasiswa: ");
            baris = sc.nextInt();
            System.out.print("Masukkan jumlah mata kuliah: ");
            kolom = sc.nextInt();
            if (baris < 1 || kolom < 1) {
                System.out.println("Baris dan kolom minimal 1");
            }
        } while (baris < 1 || kolom < 1);

        nilai = new int[baris][kolom];

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Input nilai mahasiswa ke-" + (i + 1));
            double totalPerSiswa = 0;

            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
                nilai[i][j] = sc.nextInt();
                totalPerSiswa += nilai[i][j];
            }
            System.out.println("Nilai rata-rata: " + (totalPerSiswa / nilai[i].length));

        }

        System.out.println("\n======================");
        System.out.println("Rata-rata nilai setiap mata kuliah:");

        for (int j = 0; j < nilai[0].length; j++) {
            double totalPerMatkul = 0;

            for (int i = 0; i < nilai.length; i++) {
                totalPerMatkul += nilai[i][j];

            }

            System.out.println("Mata kuliah " + (j + 1) + ": " + totalPerMatkul / nilai.length);

        }
    }
}
