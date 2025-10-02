package percabangan;
import java.io.*;

public class percabanganif4 {
       public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in)); 
        // BufferedReader dipake buat input string dari user

        System.out.print("Merk nya apa: "); 
        String merk = input.readLine(); // user masukin merk, disimpan di variabel merk

        int ukuran = 0; // buat nyimpen ukuran
        int harga = 0;  // buat nyimpen harga

        // kalau merk yang dimasukin "ABC"
        if (merk.equals("ABC")) {
            System.out.print("Ukurannya apa: "); 
            ukuran = Integer.parseInt(input.readLine()); // user masukin ukuran (diubah ke int)

            // cek ukuran celana
            if (ukuran >= 26 && ukuran <= 30) {
                harga = 160000; // kalau 26-30 harganya 160rb
            } else if (ukuran >= 31 && ukuran <= 34) {
                harga = 180000; // kalau 31-34 harganya 180rb
            }

            // tampilkan hasil
            System.out.println("Merk: " + merk);
            System.out.println("Ukuran: " + ukuran);
            System.out.println("Harga: Rp. " + harga);

        // kalau merk yang dimasukin "DEF"
        } else if (merk.equals("DEF")) {
            System.out.print("Ukurannya apa: "); 
            ukuran = Integer.parseInt(input.readLine());

            if (ukuran >= 26 && ukuran <= 30) {
                harga = 210000; // kalau 26-30 harganya 210rb
            } else if (ukuran >= 31 && ukuran <= 34) {
                harga = 220000; // kalau 31-34 harganya 220rb
            }

            // tampilkan hasil
            System.out.println("Merk: " + merk);
            System.out.println("Ukuran: " + ukuran);
            System.out.println("Harga: Rp. " + harga);

        } else { 
            // kalau merk yang dimasukin bukan "ABC" atau "DEF"
            System.out.println("Maaf, tidak ada merk yang anda inputkan");
        }
    }
}