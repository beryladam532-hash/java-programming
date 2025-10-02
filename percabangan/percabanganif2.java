package percabangan;
import java.util.Scanner;
//ini bisa pakai scanner untk baca input dari keyboard
public class percabanganif2 {
     //nama program yang bakal dijalankan pertama kali
    public static void main(String[] args) {
    //metode utama tempat program mulai dijalankan
        Scanner input = new Scanner(System.in);
        //bikin objek scanner dengan nama "input" buat baca data user
        int belanja;
         //variabel belanja tipe int (bilangan bulat)

        System.out.print("Inputkan total belanja anda:  ");
         //nampilin teks ke layar biar user tau jarus memasukan teks
        belanja = input.nextInt();
        //user masukin angka dan disimpen sebagai variabel

        if (belanja >= 500000) {
        //percabangan if --> ngecek kondisi
         //"apakah belanja >= 500000?"
         //kalau iya akan mucul kata 'True'    
            System.out.println("Selamat Anda mendapatkan hadiah Hoshino");
             //ini akan muncul jika syarat belanja terpenuhi
        } else {
            //kalau belanja <500ribu kondisi false dan akan masuk ke bagian else
            int selisihbelanja = 500000 - belanja;
            //hitunh berapa kurang biar sampe 500ribu
            System.out.println("belanja anda kurang dari RP. 500.000");
            //kasih info kalu belanja kurang
            System.out.println("Silahka tambah lagi belanjanya senilai RP. " + selisihbelanja);
            //kasih tau user harus nambah belanja berapa biar bisa dapat hadiah
            System.out.println("Agar dapat waifu");
            //pesan tambahan biar jelas
        }
    }
}

