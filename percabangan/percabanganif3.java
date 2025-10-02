package percabangan;
import java.util.Scanner;
//import scaner biar bisa input keyboard
public class percabanganif3 {
    //nama class utama

    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
         //bikin objek scanner dengan nama 'input' untuk baca input user

        System.out.print("Inputkan score angka: ");
        //menampilkan teks ke layar supaya user masukan teks
        int score = input.nextInt();
        //user masukin angka dan disimpan sebagai variabel
        String nilaihuruf;
        //variabel buat nyimpen hasil konversi nilai

        if (score >= 80 && score <= 100) {
            //kalau 80 sampai 100
            nilaihuruf = "A";
        } else if (score >= 71 && score <= 80) {
            //kalau nilai 71 sampai 80
            nilaihuruf = "B";
        } else if (score >= 51 && score <= 70) {
            //kalai nilai 51 sampai 70
            nilaihuruf = "c";
        } else if (score >= 21 && score <= 50) {
            //kalau nilai 21 samapi 50
            nilaihuruf = "D";
        } else {
            //kalo kurang dari 20
            nilaihuruf = "E";
        }
        System.out.println("Nilainya adalah " + nilaihuruf);
        //nampilin hasil nilai huruf ke layar
        
    }
}
