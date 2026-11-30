
import java.util.Scanner;

public class Modul2Tugas1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int pilihan;

        System.out.println("MENU:");
        System.out.println("1. Menghitung luas dan keliling persegi panjang");
        System.out.println("2. Menghitung luas dan keliling lingkaran");
        System.out.println("3. Menghitung luas dan keliling segitiga");

        System.out.print("\nPilihan anda: ");
        pilihan = input.nextInt();

        switch (pilihan) {

            case 1:
                System.out.print("Masukkan panjang: ");
                double panjang = input.nextDouble();

                System.out.print("Masukkan lebar: ");
                double lebar = input.nextDouble();

                if (panjang <= 0 || lebar <= 0) {
                    System.out.println("Ukuran harus lebih dari 0!");
                } else {
                    double luas = panjang * lebar;
                    double keliling = 2 * (panjang + lebar);

                    System.out.println("\nLuas persegi panjang : " + luas);
                    System.out.println("Keliling persegi panjang : " + keliling);
                }
                break;

            case 2:
                System.out.print("Masukkan jari-jari: ");
                double r = input.nextDouble();

                if (r <= 0) {
                    System.out.println("Jari-jari harus lebih dari 0!");
                } else {
                    double luas = Math.PI * r * r;
                    double keliling = 2 * Math.PI * r;

                    System.out.printf("\nLuas lingkaran : %.2f%n", luas);
                    System.out.printf("Keliling lingkaran : %.2f%n", keliling);
                }
                break;

            case 3:
                System.out.print("Masukkan a: ");
                double a = input.nextDouble();

                System.out.print("Masukkan b: ");
                double b = input.nextDouble();

                System.out.print("Masukkan c: ");
                double c = input.nextDouble();

                if (a <= 0 || b <= 0 || c <= 0 ||
                    a + b <= c || a + c <= b || b + c <= a) {

                    System.out.println("Sisi segitiga tidak valid!");

                } else {
                    double keliling = a + b + c;
                    double s = keliling / 2;

                    double luas = Math.sqrt(
                        s * (s - a) * (s - b) * (s - c)
                    );

                    System.out.println("\nKeliling segitiga : " +
                        keliling + " cm");

                    System.out.println("Luas segitiga : " +
                        luas + " cm2");
                }
                break;

            default:
                System.out.println(
                    "Data tak ditemukan, program dihentikan ..."
                );
        }

        input.close();
    }
}