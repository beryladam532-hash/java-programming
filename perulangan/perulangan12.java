package perulangan;
import java.util.Scanner;
public class perulangan12 {
    public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            int menu = 0;
    
            do {
                System.out.println("---------------------------");
                System.out.println("Menu:");
                System.out.println("1. Penjumlahan");
                System.out.println("2. Pengurangan");
                System.out.println("3. Keluar");
                System.out.print("Masukkan menu pilihan Anda: ");
                menu = input.nextInt();
    
                switch (menu) {
                    case 1:
                        System.out.println("Anda memilih menu PENJUMLAHAN");
                        break;
                    case 2:
                        System.out.println("Anda memilih menu PENGURANGAN");
                        break;
                    case 3:
                        System.out.println("Program berhenti!");
                        break;
                    default:
                        System.out.println("Pilihan tidak valid, coba lagi!");
                }
    
                System.out.println("\n");
            } while (menu != 3);
        }
}
