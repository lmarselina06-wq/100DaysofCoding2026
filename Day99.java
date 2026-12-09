import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai N: ");
        int N = input.nextInt();
        System.out.println("Bilangan prima dari 2 sampai " + N + ":");
        for (int angka = 2; angka <= N; angka++) {
            boolean prima = true;
            for (int pembagi = 2; pembagi < angka; pembagi++) {
                if (angka % pembagi == 0) {
                    prima = false;
                    break;
                }
            }
            if (prima) {
                System.out.print(angka + " ");
            }
        }
        input.close();
    }
}
