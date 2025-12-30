public class mainperpustakaan {
    public static void main(String[] args) {
        Perpustakaan perpus = new Perpustakaan();

        Buku b1 = new Buku("Java Dasar", "Andi", 2022, StatusBuku.TERSEDIA);
        Buku b2 = new Buku("OOP Java", "Budi", 2023, StatusBuku.DIPINJAM);

        perpus.tambahBuku(b1);
        perpus.tambahBuku(b2);

        perpus.simpanKeFile("buku.txt");

        perpus.bacaDariFile("buku.txt");
        perpus.tampilkanSemua();

        System.out.println("\nCari buku:");
        perpus.cariBuku("Java Dasar");
    }
}
