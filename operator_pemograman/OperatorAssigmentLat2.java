
import javax.swing.JOptionPane;


public class OperatorAssigmentLat2 {
    public static void main(String[] args) {
        int sirup = 5;
        int deterjen = 6;
        int mie = 10;

        sirup += Integer.parseInt(JOptionPane.showInputDialog("berapa jumlah sirup yang datang?"));
        deterjen += Integer.parseInt(JOptionPane.showInputDialog("berapa deterjen yang akan datang"));
        mie +=  Integer.parseInt(JOptionPane.showInputDialog("berapa mie instan yang akan datang"));

        System.out.println("Berikut ini daftar barang di toko");
        System.out.println("sirup: " + sirup + "botol");
        System.out.println("Deterjen: " + deterjen + "bungkus");
        System.out.println("Mie instan: "+ mie + "bungkus");
    }
}
