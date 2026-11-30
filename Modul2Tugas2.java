
import java.util.Scanner;

public class Modul2Tugas2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Berat badan (kg) : ");
        double berat = input.nextDouble();

        System.out.print("Tinggi badan (m) : ");
        double tinggi = input.nextDouble();

        if (berat <= 0 || tinggi <= 0) {
            System.out.println("Berat dan tinggi badan harus lebih dari 0!");
        } else {

            double imt = berat / (tinggi * tinggi);

            System.out.printf("IMT = %.2f ", imt);

            if (imt <= 18.5) {
                System.out.println("Termasuk kurus");
            } else if (imt <= 25) {
                System.out.println("Termasuk normal");
            } else if (imt <= 30) {
                System.out.println("Termasuk gemuk");
            } else {
                System.out.println("Termasuk kegemukan");
            }
        }

        input.close();
    }
}