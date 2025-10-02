package percabangan;

import java.util.Scanner;

public class percabanganif5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // bikin scanner biar bisa nerima input user

        System.out.print("Inputkan angka hari: ");  
        int angkahari = input.nextInt(); // user masukin angka, disimpan di variabel angkahari

        // switch dipake buat ngecek angka yang dimasukin user
        switch (angkahari) {
            case 1: // kalau angkahari = 1
                System.out.println("Hari Minggu"); // tampilin Minggu
                break; // stop biar gak lanjut ke case lain samapai seterusnya

            case 2:
                System.out.println("Hari Senin");
                break;

            case 3:
                System.out.println("Hari Selasa");
                break;

            case 4:
                System.out.println("Hari Rabu");
                break;

            case 5:
                System.out.println("Hari Kamis");
                break;

            case 6:
                System.out.println("Hari Jum'at");
                break;

            case 7:
                System.out.println("Hari Sabtu");
                break;

            default: // kalau angkahari bukan 1–7
                System.out.println("Angka yang anda inputkan tidak tersedia");
        }
    }
}

