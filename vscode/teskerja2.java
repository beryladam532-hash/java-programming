package vscode;

import java.util.Scanner;

public class teskerja2 {
      public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Seleksi Masuk Perusahaan ===");

        System.out.print("Apakah Anda lulusan minimal S1? (ya/tidak): ");
        String pendidikan = input.nextLine();

        System.out.print("Apakah Anda memiliki pengalaman kerja minimal 2 tahun? (ya/tidak): ");
        String pengalaman = input.nextLine();

        System.out.print("Apakah Anda bisa berbahasa Inggris? (ya/tidak): ");
        String bahasa = input.nextLine();

        System.out.print("Apakah usia Anda di bawah 30 tahun? (ya/tidak): ");
        String usia = input.nextLine();

        // Percabangan if-else
        if (pendidikan.equalsIgnoreCase("ya") &&
            pengalaman.equalsIgnoreCase("ya") &&
            bahasa.equalsIgnoreCase("ya") &&
            usia.equalsIgnoreCase("ya")) {
            
            System.out.println("\nSelamat! Anda LOLOS seleksi kerja.");
        } else {
            System.out.println("\nMaaf, Anda TIDAK LOLOS seleksi kerja.");
        }

            input.close();
    }
}
