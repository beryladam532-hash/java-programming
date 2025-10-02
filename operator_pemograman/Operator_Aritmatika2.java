
import java.io.*; // import semua class dari pack java.io untuk bisa menggunakan BufferedReader


public class Operator_Aritmatika2 { //mendefinisikan sebuah class
    public static void main(String[] args) throws IOException { //public bisa dipanggil dari mana saja. static bisa jalan tanpa bikin objek dari class. void tidak mengembalikan nilai. main titik awal eksekusi java. throws IOExpection artinya metode ini bisa menghasilkan error input/output.
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));//system in ambil input dari keyboard. inputstreamreader ubah input jadi teks. bufferreader supaya input bisa dibaca baris per baris dengan readline

        System.out.print("Inputkan nilai a: ");//ini untuk cetak teks ke layar ( tanpa pindah baris )
        int a = Integer.parseInt(input.readLine());//ini untuk baca input dari keyboard lalu ubah ke integer

        System.out.print("Inputkan nilai b: ");
        int b = Integer.parseInt(input.readLine());
        
        System.out.print("Inputkan nilai c: ");
        int c = Integer.parseInt(input.readLine());

        int hasil = a + b * c;//hitung hasilnya
        System.out.println(" \nMaka Hasil Perhitungan = " + hasil);//cetak hasil perhitunganya
    }
}
