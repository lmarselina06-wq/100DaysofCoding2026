
import java.util.Scanner;
public class MethodRekursif {

    static int faktorial(int angka) {
        if (angka == 0 || angka == 1) {
            return 1;
        }
        return angka * faktorial(angka - 1);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        int angka = input.nextInt();
        int hasil = faktorial(angka);
        System.out.println("Hasil faktorial dari " + angka + " = " + hasil);

        input.close();
    }
}
