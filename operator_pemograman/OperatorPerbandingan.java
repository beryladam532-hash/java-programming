public class OperatorPerbandingan {
    public static void main(String [] args) {
        boolean hasilperbandingan;
        int a = 10;
        int b = 15;

        System.out.println("Nilai a = " + a + "\nNilai b = " + b + "\n");

        //membandingkan apakah sama a dengan b?
        hasilperbandingan = a == b;
        System.out.println("a == b ? " + hasilperbandingan);
        
        //membandingkan apakah a dengan b tidak sama?
        hasilperbandingan = a != b;
        System.out.println("a != b ? " + hasilperbandingan);

        //membandingkan apakah a lebih besar dari b?
        hasilperbandingan = a > b;
        System.out.println("a >+ b ? " + hasilperbandingan);

        //membandingkan apakah a lebih kecil dari b?
        hasilperbandingan = a < b;
        System.out.println("a < b ? " + hasilperbandingan);

        //membandingkan apakah a lebih besar sama dengan b?
        hasilperbandingan = a >=b;
        System.out.println("a >= b ? " + hasilperbandingan);

        //membandingkan apakah a lebih kecil sama dengan b?
        hasilperbandingan = a <= b;
        System.out.println("a <= b ? " + hasilperbandingan);
    }
}