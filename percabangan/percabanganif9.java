package percabangan;

import java.util.Scanner;//import scaner

public class percabanganif9 {
        public static void main(String[] args) {
        Scanner input = new Scanner(System.in);//bikin scanner
        int angka1 = 0, angka2 = 0;//deklarasi variabel

        //tampilkan menu pilihan
        System.out.println("Pilihan menu:");
        System.out.println("1. Penentuan Angka Terbesar");
        System.out.println("2. Penentuan Angka Ganjil dan Genap");
        System.out.print("Masukkan pilihan Anda: ");
        int pilihanmenu = input.nextInt();//simpan pilihan user

        switch (pilihanmenu) {//pakai switch buat pilih menu
            case 1:
            //kalau pilih 1 jalankan program cari angka terbesar
                System.out.print("Inputkan Angka Pertama: ");
                angka1 = input.nextInt();

                System.out.print("Inputkan Angka Kedua: ");
                angka2 = input.nextInt();

                if (angka1 > angka2) {
                    System.out.println("Angka pertama: " + angka1 + " lebih besar dari angka kedua: " + angka2);
                } else {
                    System.out.println("Angka kedua: " + angka2 + " lebih besar dari angka pertama: " + angka1);
                }
                break;

            case 2://kalau pilih 2 jalankan program ganjil genap
                System.out.print("Inputkan Angka Pertama: ");
                angka1 = input.nextInt();

                System.out.print("Inputkan Angka Kedua: ");
                angka2 = input.nextInt();

                if (angka1 % 2 == 0) {
                    System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GENAP");
                } else {
                    System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GANJIL");
                }

                if (angka2 % 2 == 0) {
                    System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GENAP");
                } else {
                    System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GANJIL");
                }
                break;

            default:
            //kalau user pilih selain 1 atau 2
                System.out.println("Pilihan angka tak tersedia");
        }
    }
}