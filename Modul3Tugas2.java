
import java.util.Scanner;

public class Modul3Tugas2 {

    public static String[] bentukHuruf(char huruf) {

        switch (huruf) {

            case 'F':
                return new String[] {
                    "*****",
                    "*    ",
                    "**** ",
                    "*    ",
                    "*    "
                };

            case 'A':
                return new String[] {
                    " *** ",
                    "*   *",
                    "*****",
                    "*   *",
                    "*   *"
                };

            case 'H':
                return new String[] {
                    "*   *",
                    "*   *",
                    "*****",
                    "*   *",
                    "*   *"
                };

            case 'R':
                return new String[] {
                    "**** ",
                    "*   *",
                    "**** ",
                    "*  * ",
                    "*   *"
                };

            case 'I':
                return new String[] {
                    "*****",
                    "  *  ",
                    "  *  ",
                    "  *  ",
                    "*****"
                };

            default:
                return new String[] {
                    "Huruf tidak tersedia"
                };
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama (contoh: FAHRI): ");
        String nama = input.nextLine().toUpperCase();

        System.out.println("\nNama dalam bentuk huruf:");

        //perulangan untuk setiap huruf nama
        for (int i = 0; i < nama.length(); i++) {

            char huruf = nama.charAt(i);

            String[] pola = bentukHuruf(huruf);

            System.out.println("\nHuruf " + huruf + ":");

            //perulangan untuk mencetak bentuk huruf
            for (int j = 0; j < pola.length; j++) {
                System.out.println(pola[j]);
            }
        }

        input.close();
    }
}