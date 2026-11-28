public class MethodVoid {

static void tampilkanJudul() {
System.out.println("");
System.out.println(" BELAJAR METHOD VOID JAVA");
System.out.println("");
}

static void tampilkanNama(String nama) {
System.out.println("Nama siswa : " + nama);
}

static void tampilkanData(String nama, String kelas, int umur) {
System.out.println("\nData Siswa");
System.out.println("Nama : " + nama);
System.out.println("Kelas : " + kelas);
System.out.println("Umur : " + umur + " tahun");
}

static void hitungLuasPersegiPanjang(int panjang, int lebar) {
int luas = panjang * lebar;

System.out.println("\nPerhitungan Luas");
System.out.println("Panjang : " + panjang);
System.out.println("Lebar : " + lebar);
System.out.println("Luas : " + luas);
}

public static void main(String[] args) {

tampilkanJudul();

tampilkanNama("Andi");

tampilkanData("Andi", "XI RPL 1", 17);

hitungLuasPersegiPanjang(10, 5);
}
}
