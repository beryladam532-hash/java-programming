import java.util.Scanner;

public class tugas2_5 {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Inputkan nama lengkap: ");
        String nama = input.nextLine();
    
     System.out.print("inputkan usia: ");
     int usia = input.nextInt();

     System.out.print("Inputkan kota asal: ");
        String kotaasal = input.next();

        System.out.print("Inputkan tinggi: ");
        double tinggi = input.nextDouble();

        System.out.print("\n======= Output =======");
        System.out.print("Nama Lengkap: " + nama);
        System.out.print("Usia: " + usia);
        System.out.print("Kota Asal: " + kotaasal);
        System.out.print("Tinggi Badan: " + tinggi );
    }
}
