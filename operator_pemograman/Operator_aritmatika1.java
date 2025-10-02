import java.util.Scanner;//biar bias ambil input dari keyboard

public class Operator_aritmatika1 { //mendefenisikan class di java, semua kode harus ada di dalam class
    public static void main (String[]args) { //ini adalah metode utama yang akan diesekusi  pertama kali kalo program dijalankan
        Scanner input = new Scanner(System.in); //membuat objek scanner dalam input. system in artinya input diambil dari keyboard

        System.out.print("Inputkan alas: "); //menampilkan teks ke layar (tanpa pindah baris) kalo print langsung pindah ke baris baru
        int alas = input.nextInt(); // variabel alas tipe int inpu.nextlnt () baca input angka dri keyboard

        System.out.print("Inputkan tinggi: ");
        int tinggi = input.nextInt();

        double LuasSegitiga = 0.5 * (alas * tinggi); //double supaya bis hasilnya desimal 
        System.out.println("/nMaka Luas Segitiga = " + LuasSegitiga); //ini untuk menampilkan hasil perhitungan
    }
}