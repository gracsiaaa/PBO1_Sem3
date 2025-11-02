import java.util.Scanner;

// Main Class
public class MainTanaman {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Data tanaman (menggunakan konsep OOP)
        BuahSayur[] daftarTanaman = {
                new BuahSayur("Tomat", "Buah"),
                new BuahSayur("Sawi", "Sayur"),
                new BuahSayur("Bayam", "Sayur"),
                new BuahSayur("Kentang", "Umbi"),
                new BuahSayur("Jeruk Nipis", "Buah"),
                new BuahSayur("Ketela", "Umbi")
        };

        System.out.print("Masukkan nama buah/sayur: ");
        String input = scanner.nextLine();

        boolean ditemukan = false;

        for (BuahSayur t : daftarTanaman) {
            if (t.getNama().equalsIgnoreCase(input)) {
                System.out.println("Jenis: " + t.getJenis());
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Data tidak ditemukan.");
        }

        scanner.close();
    }
}