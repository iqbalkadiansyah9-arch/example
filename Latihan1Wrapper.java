    import java.util.ArrayList;

public class Latihan1Wrapper {
    public static void main(String[] args) {
        ArrayList<String> dataString = new ArrayList<>();
        dataString.add("10");
        dataString.add("20");
        dataString.add("30");

        ArrayList<Integer> dataInteger = new ArrayList<>();

        for (String s : dataString) {
            dataInteger.add(Integer.valueOf(s)); // Wrapper Class
        }

        System.out.println("Hasil konversi: " + dataInteger);
    }
}

}
