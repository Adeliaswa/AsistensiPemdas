import java.math.BigInteger;
import java.util.Scanner;

public class Modul5Tugas1 {

    public static BigInteger faktorial(int n) {
        BigInteger hasil = BigInteger.ONE;

        for (int i = 1; i <= n; i++) {
            hasil = hasil.multiply(BigInteger.valueOf(i));
        }

        return hasil;
    }

    public static BigInteger permutasi(int n, int r) {
        return faktorial(n).divide(faktorial(n - r));
    }

    public static BigInteger kombinasi(int n, int r) {
        return faktorial(n).divide(
            faktorial(n - r).multiply(faktorial(r))
        );
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n================================");
            System.out.println("Program Penghitung Kombinasi dan Permutasi");
            System.out.println("1. Menghitung Permutasi");
            System.out.println("2. Menghitung Kombinasi");
            System.out.println("3. Keluar");
            System.out.println("================================");
            System.out.print("Masukkan pilihan Anda: ");

            pilihan = input.nextInt();

            if (pilihan == 1 || pilihan == 2) {

                System.out.print("Masukkan nilai n: ");
                int n = input.nextInt();

                System.out.print("Masukkan nilai r: ");
                int r = input.nextInt();

                if (n < 0 || r < 0 || r > n) {
                    System.out.println(
                        "Input tidak valid! Pastikan n >= r dan keduanya tidak negatif."
                    );
                    continue;
                }

                if (pilihan == 1) {

                    BigInteger hasil = permutasi(n, r);

                    System.out.println("\nRumus Permutasi:");
                    System.out.println("P(n,r) = n! / (n-r)!");
                    System.out.println("P(" + n + "," + r + ") = " + hasil);

                    System.out.println(
                        "Maka hasil permutasinya adalah: " + hasil
                    );

                } else {

                    BigInteger hasil = kombinasi(n, r);

                    System.out.println("\nRumus Kombinasi:");
                    System.out.println("C(n,r) = n! / ((n-r)! x r!)");
                    System.out.println("C(" + n + "," + r + ") = " + hasil);

                    System.out.println(
                        "Maka hasil kombinasinya adalah: " + hasil
                    );
                }

            } else if (pilihan == 3) {

                System.out.println("Program selesai. Terima kasih!");

            } else {

                System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 3);

        input.close();
    }
}