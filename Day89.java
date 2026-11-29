public class day89 {

    static int tambah(int angka1, int angka2) {
        int hasil = angka1 + angka2;
        return hasil;
    }

    static int kurang(int angka1, int angka2) {
        return angka1 - angka2;
    }

    static int kali(int angka1, int angka2) {
        return angka1 * angka2;
    }
    static String buatPesan(String nama) {
        return "Halo " + nama + ", selamat belajar Java!";
    }

    public static void main(String[] args) {

        int a = 10;
        int b = 5;
        int hasilTambah = tambah(a, b);
        int hasilKurang = kurang(a, b);
        int hasilKali = kali(a, b);

        System.out.println("Angka pertama : " + a);
        System.out.println("Angka kedua   : " + b);
        System.out.println("Penjumlahan   : " + hasilTambah);
        System.out.println("Pengurangan   : " + hasilKurang);
        System.out.println("Perkalian     : " + hasilKali);

        System.out.println();
        System.out.println(buatPesan("Andi"));
    }
}
