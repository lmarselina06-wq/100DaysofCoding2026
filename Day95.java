import java.util.Scanner;

public class day95 {

    static double penjumlahan(double a, double b) {
        return a + b;
    }

    static double pengurangan(double a, double b) {
        return a - b;
    }

    static double perkalian(double a, double b) {
        return a * b;
    }

    static double pembagian(double a, double b) {
        return a / b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama : ");
        double angka1 = input.nextDouble();

        System.out.print("Masukkan angka kedua   : ");
        double angka2 = input.nextDouble();

        System.out.println("\n=== HASIL PERHITUNGAN ===");

        System.out.println("Penjumlahan : " +
                penjumlahan(angka1, angka2));

        System.out.println("Pengurangan : " +
                pengurangan(angka1, angka2));

        System.out.println("Perkalian   : " +
                perkalian(angka1, angka2));

        if (angka2 != 0) {
            System.out.println("Pembagian   : " +
                    pembagian(angka1, angka2));
        } else {
            System.out.println("Pembagian   : Tidak dapat dibagi dengan 0");
        }

        input.close();
    }
}
