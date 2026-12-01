package P13;

import java.util.Scanner;

public class BioskopWithScanner07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int baris, kolom, pilihMenu;
        String nama, pilihan;
        String[] menu = {
                "Input data penonton",
                "Tampilkan daftar penonton",
                "Exit",
        };
        String[][] penonton = new String[4][2];

        while (true) {
            System.out.println(String.format("%-10s %-10s", "Menu", "Fungsi"));
            for (int i = 0; i < 3; i++) {
                System.out.println(String.format("%-10d %-10s", (i + 1), menu[i]));
            }
            
            System.out.print("Pilih menu (1-3): ");
            pilihMenu = sc.nextInt();
            sc.nextLine();

            if (pilihMenu == 1) {
                while (true) {
                    System.out.print("Masukkan nama: ");
                    nama = sc.nextLine();
                    do {
                        System.out.print("Masukkan baris: ");
                        baris = sc.nextInt();
                        System.out.print("Masukkan kolom: ");
                        kolom = sc.nextInt();
                        sc.nextLine();

                        if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[0].length) {
                            System.out.println(String.format(
                                    "Baris atau kolom tidak tersedia, rentang baris valid (1-%d), rentang kolom valid (1-%d)\n",
                                    penonton.length, penonton[0].length));
                            continue;
                        }
                        
                        if (penonton[baris - 1][kolom - 1] != null) {
                            System.out.println(String.format(
                                    "Kursi baris ke-%d kolom ke-%d telah terisi penonton lain, input ulang\n", baris,
                                    kolom));
                        }
                    } while (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[0].length
                            || penonton[baris - 1][kolom - 1] != null);

                    penonton[baris - 1][kolom - 1] = nama;

                    System.out.print("Input penonton lainnya? (y/n): ");
                    pilihan = sc.nextLine();

                    if (pilihan.equalsIgnoreCase("n")) {
                        System.out.println();
                        break;
                    }

                }

            } else if (pilihMenu == 2) {
                for (int i = 0; i < penonton.length; i++) {
                    System.out.print("Penonton pada baris ke-" + (i + 1) + ": ");
                    for (int j = 0; j < penonton[0].length; j++) {
                        if (penonton[i][j] == null) {
                            System.out.print("***");
                        } else {
                            System.out.print(penonton[i][j]);
                        }
                        if (j != penonton[0].length - 1) {
                            System.out.print(", ");
                        }
                    }
                    System.out.println();
                    
                }
                System.out.println();

            } else if (pilihMenu == 3) {
                break;
            }

        }
    }
}
