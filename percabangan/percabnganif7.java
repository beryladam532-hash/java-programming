package percabangan;

import java.util.Scanner; //untuk import scanner buat input dri keyboard

public class percabnganif7 { 
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // bikin scanner baru 

        System.out.print("Inputkan Angka Pertama: ");
        int angka1 = input.nextInt(); //simpan angka pertama

        System.out.print("Inputkan Angka Kedua: ");
        int angka2 = input.nextInt();// simpan angka kedua
        
        //cek angka mana yang lebih besar 
        if (angka1 > angka2) {
            //kalau angka 1 lebih besar
            System.out.println("Angka pertama: " + angka1 + " lebih besar dari angka kedua: " + angka2);
        } else {
            //kalau tidak angak kedua yang lebih besar
            System.out.println("Angka kedua: " + angka2 + " lebih besar dari angka pertama: " + angka1);
        }
    }
}
