public class LatihanVoid {
    static void cetakJudul() {
        System.out.println("  LATIHAN METHOD VOID");
    }
    static void cetakNama(String nama) {
        System.out.println("Halo, " + nama + "!");
    }
    static void cetakBiodata(String nama, int umur) {
        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + umur + " tahun");
    }
    static void cetakGaris() {
        System.out.println("-----------------------------");
    }
    public static void main(String[] args) {
        cetakJudul();
        cetakNama("Andi");
        cetakNama("Budi");
        cetakGaris();
        cetakBiodata("Citra", 20);
        cetakBiodata("Dewi", 19);
        cetakGaris();
        System.out.println("Selesai!");
    }
}
