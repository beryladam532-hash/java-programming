import java.util.Scanner;
public class Operatorlogika_13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);    
    
        System.out.println("berikut ini manakah yang termasuk jenis operator di dalam pemograman java?");
        System.out.println("A operator indosat");
        System.out.println("B operator aritmatika");
        System.out.println("C operator telkomsel");
        System.out.println("D operator assigment");
        System.out.print("jawaban anda");

        char jawaban = (input.next()).charAt(0); //char at () umtuk menkonversi string ke char
        boolean cekjawaban = ( jawaban == 'B') || (jawaban == 'D');
        System.out.println("hasil jawaban: " + cekjawaban);
    }    
}
