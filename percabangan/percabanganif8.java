package percabangan;

import java.util.Scanner; //import scanner

public class percabanganif8 { 
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);// membuat scanner baru

        System.out.print("Inputkan Angka Pertama: ");
        int angka1 = input.nextInt();//simpan angka 1

        System.out.print("Inputkan Angka Kedua: ");
        int angka2 = input.nextInt();//simpan angka 2

            //cek angka ke 1 ganjil apa genap
        if (angka1 % 2 == 0) {
            System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GENAP");
        } else {
            //kalau habis dibagi 2, berarti genap
            System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GANJIL");
        } //kalau sisanya 1, berarti ganjil

        if (angka2 % 2 == 0) {//cek angka ke 2 ganjil apa genap
            System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GENAP");
        } else {
            System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GANJIL");
        }
    }
}
