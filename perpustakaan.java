import java.io.*;
import java.util.ArrayList;

public class perpustakaan {
    private ArrayList<Buku> daftarBuku = new ArrayList<>();

    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
    }

    public void simpanKeFile(String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            for (Buku b : daftarBuku) {
                writer.write(b.toFileString() + "\n");
            }
            System.out.println("Data buku disimpan ke file.");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data buku.");
        }
    }

    public void bacaDariFile(String filename) {
        daftarBuku.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                Buku buku = new Buku(
                        data[0],
                        data[1],
                        Integer.parseInt(data[2]),
                        StatusBuku.valueOf(data[3])
                );
                daftarBuku.add(buku);
            }
            System.out.println("Data buku berhasil dibaca.");
        } catch (IOException e) {
            System.out.println("Gagal membaca file buku.");
        }
    }

    public void cariBuku(String judul) {
        for (Buku b : daftarBuku) {
            if (b.getJudul().equalsIgnoreCase(judul)) {
                System.out.println("Buku ditemukan:");
                System.out.println(b);
                return;
            }
        }
        System.out.println("Buku tidak ditemukan.");
    }

    public void tampilkanSemua() {
        for (Buku b : daftarBuku) {
            System.out.println(b);
        }
    }
}
