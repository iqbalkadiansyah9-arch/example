import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Latihan3FileReading {
    public static void main(String[] args) {
        String namaTerbaik = "";
        int nilaiTertinggi = 0;

        try (BufferedReader br = new BufferedReader(new FileReader("nilai.txt"))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                String nama = data[0];
                int nilai = Integer.parseInt(data[1]);

                if (nilai > nilaiTertinggi) {
                    nilaiTertinggi = nilai;
                    namaTerbaik = nama;
                }
            }

            System.out.println("Mahasiswa dengan nilai tertinggi:");
            System.out.println(namaTerbaik + " - " + nilaiTertinggi);

        } catch (IOException e) {
            System.out.println("Gagal membaca file!");
        }
    }
}
