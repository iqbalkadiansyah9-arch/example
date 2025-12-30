import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class Latihan4FileWriting {
    public static void main(String[] args) {
        try (FileWriter writer = new FileWriter("log.txt", true)) {
            writer.write(LocalDateTime.now() + " - Program dijalankan\n");
            writer.write(LocalDateTime.now() + " - Proses selesai\n");

            System.out.println("Log berhasil ditulis!");
        } catch (IOException e) {
            System.out.println("Gagal menulis log!");
        }
    }
}
