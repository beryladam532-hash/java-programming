
import java.io.Console;


public class tugas3 {
    public static void main(String[] args) {
        Console input = System.console();
        
        System.out.print("Inputkan jenis kelamin: ");
        String jeniskelamin = input.readLine();

        System.out.print("Inputkan nomor sepatu: ");
        int nosepatu = Integer.parseInt(input.readLine());

        System.out.print("Inputkan apakah sudah menikah?: ");
        Boolean sudahmenikah = (ParseBoolean (input.readLine()));
        
        //menampilkan output
        System.out.print("\n======= Output =======");
        System.out.print("Jenis Kelamin: "+ jeniskelamin);
        System.out.print("Nomor Sepatu: " + nosepatu);
        System.out.print("Sudah Menikah? " + sudahmenikah);
    }
}
