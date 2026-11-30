
import java.util.Scanner;

public class Modul3Tugas1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai n = ");
        int n = input.nextInt();

        for (int i = 1; i <= n; i++) {

            //mencetak spasi
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }

            //mencetak bintang
            for (int k = 1; k <= i; k++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        input.close();
    }
}