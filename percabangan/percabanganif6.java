package percabangan;

import javax.swing.JOptionPane; // import library biar bisa munculin input dialog


public class percabanganif6 {
 

    public static void main(String[] args) {
        // bikin variabel untuk simpan inputan user
        String platnomor = JOptionPane.showInputDialog("Inputkan kode plat nomor kendaraan");

        // switch case buat cek inputan user
        switch (platnomor) {
            case "P":  
                // kalau user input P, cetak kota-kota berikut
                System.out.println("Jember, Banyuwangi, Bondowoso, Situbondo");
                break;

            case "N":
                // kalau input N, cetak kota-kota ini
                System.out.println("Lumajang, Probolinggo, Pasuruan, Malang");
                break;

            case "L":
                // kalau input L, cetak Surabaya
                System.out.println("Surabaya");
                break;

            default:
                // kalau input selain yang ada di atas, munculin pesan error
                System.out.println("Yang Anda inputkan tidak tersedia dalam data kami");
        }
    }
}
