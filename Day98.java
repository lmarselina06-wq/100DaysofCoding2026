import java.util.Scanner;
public class LatihanRekursif {
    static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    static void tampilFibonacci(int n, int i) {
        if (i >= n) {
            return;
        }

        System.out.print(fibonacci(i) + " ");
        tampilFibonacci(n, i + 1);
    }
    static void tampilSatuSampaiN(int n, int i) {
        if (i > n) {
            return;
        }

        System.out.print(i + " ");
        tampilSatuSampaiN(n, i + 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai N: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Nilai N harus lebih dari 0.");
        } else {
            System.out.println("\nDeret Fibonacci:");
            tampilFibonacci(n, 0);

            System.out.println("\n\nDeret 1 sampai " + n + ":");
            tampilSatuSampaiN(n, 1);
        }

        input.close();
    }
    }
