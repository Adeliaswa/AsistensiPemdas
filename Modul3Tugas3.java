
import java.util.Scanner;

public class Modul3Tugas3 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int pilihan;
        double volume;

        do {

            System.out.println("\n===== MENU VOLUME BANGUN RUANG =====");
            System.out.println("0. KELUAR");
            System.out.println("1. HITUNG VOLUME BALOK");
            System.out.println("2. HITUNG VOLUME BOLA");
            System.out.println("3. HITUNG VOLUME KERUCUT");
            System.out.println("4. HITUNG VOLUME SILINDER");
            System.out.println("5. HITUNG VOLUME LIMAS SEGITIGA");

            System.out.print("\nMASUKKAN PILIHAN ANDA: ");
            pilihan = input.nextInt();

            switch (pilihan) {

                case 1:
                    System.out.print("Masukkan panjang balok: ");
                    double panjang = input.nextDouble();

                    System.out.print("Masukkan lebar balok: ");
                    double lebar = input.nextDouble();

                    System.out.print("Masukkan tinggi balok: ");
                    double tinggi = input.nextDouble();

                    if (panjang <= 0 || lebar <= 0 || tinggi <= 0) {
                        System.out.println("Ukuran harus lebih dari 0!");
                    } else {
                        volume = panjang * lebar * tinggi;
                        System.out.printf("Volume balok = %.2f%n", volume);
                    }
                    break;

                case 2:
                    System.out.print("Masukkan jari-jari bola: ");
                    double rBola = input.nextDouble();

                    if (rBola <= 0) {
                        System.out.println("Jari-jari harus lebih dari 0!");
                    } else {
                        volume = (4.0 / 3.0) * Math.PI
                                 * Math.pow(rBola, 3);

                        System.out.printf("Volume bola = %.2f%n", volume);
                    }
                    break;

                case 3:
                    System.out.print("Masukkan jari-jari kerucut: ");
                    double rKerucut = input.nextDouble();

                    System.out.print("Masukkan tinggi kerucut: ");
                    double tKerucut = input.nextDouble();

                    if (rKerucut <= 0 || tKerucut <= 0) {
                        System.out.println("Ukuran harus lebih dari 0!");
                    } else {
                        volume = (1.0 / 3.0) * Math.PI
                                 * Math.pow(rKerucut, 2) * tKerucut;

                        System.out.printf("Volume kerucut = %.2f%n", volume);
                    }
                    break;

                case 4:
                    System.out.print("Masukkan jari-jari silinder: ");
                    double rSilinder = input.nextDouble();

                    System.out.print("Masukkan tinggi silinder: ");
                    double tSilinder = input.nextDouble();

                    if (rSilinder <= 0 || tSilinder <= 0) {
                        System.out.println("Ukuran harus lebih dari 0!");
                    } else {
                        volume = Math.PI * Math.pow(rSilinder, 2)
                                 * tSilinder;

                        System.out.printf("Volume silinder = %.2f%n", volume);
                    }
                    break;

                case 5:
                    System.out.print("Masukkan alas segitiga: ");
                    double alas = input.nextDouble();

                    System.out.print("Masukkan tinggi segitiga: ");
                    double tinggiSegitiga = input.nextDouble();

                    System.out.print("Masukkan tinggi limas: ");
                    double tinggiLimas = input.nextDouble();

                    if (alas <= 0 || tinggiSegitiga <= 0 ||
                        tinggiLimas <= 0) {

                        System.out.println("Ukuran harus lebih dari 0!");

                    } else {

                        double luasAlas = 0.5 * alas * tinggiSegitiga;

                        volume = (1.0 / 3.0) * luasAlas * tinggiLimas;

                        System.out.printf(
                            "Volume limas segitiga = %.2f%n", volume);
                    }
                    break;

                case 0:
                    System.out.println("Program selesai. Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 0);

        input.close();
    }
}