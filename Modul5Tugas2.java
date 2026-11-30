import java.util.Scanner;

public class Modul5Tugas2 {

    public static boolean isPrima(int bilangan) {

        if (bilangan <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(bilangan); i++) {
            if (bilangan % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan sebuah bilangan: ");
        int bilangan = input.nextInt();

        if (isPrima(bilangan)) {
            System.out.println(
                bilangan + " merupakan bilangan prima."
            );
        } else {
            System.out.println(
                bilangan + " bukan merupakan bilangan prima."
            );
        }

        System.out.println("\nBilangan prima dari 1 sampai 100:");

        for (int i = 1; i <= 100; i++) {

            if (isPrima(i)) {
                System.out.print(i + " ");
            }
        }

        System.out.println();

        input.close();
    }
}