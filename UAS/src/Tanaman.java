public class Tanaman {
    private String nama; // Encapsulation
    private String jenis;

    // Constructor
    public Tanaman(String nama, String jenis) {
        this.nama = nama;
        this.jenis = jenis;
    }

    public String getNama() {
        return nama;
    }

    public String getJenis() {
        return jenis;
    }
}

// Inheritance
class BuahSayur extends Tanaman {
    public BuahSayur(String nama, String jenis) {
        super(nama, jenis);
    }

// Polymorphism
    @Override
    public String getJenis() {
        return super.getJenis();
    }
}
