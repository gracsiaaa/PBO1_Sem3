public class Lensa {
    public String nama, diagnosa;
    private Integer harga;

    public Integer getHarga() {
        return harga;
    }

    public void setHarga(Integer harga) {
        this.harga = harga;
    }

    protected void tampilHarga() {
        System.err.println(this.nama + " memiliki harga " + getHarga());

    }
}

class Optik extends Lensa {
    public Integer paket;

    public Optik(String nama, String diagnosa, Integer paket, Integer harga) {
        super.nama = nama;
        super.diagnosa = diagnosa;
        this.paket = paket;
        setHarga(harga);
    }

    public void punyaPaket() {
        System.out.println(this.nama + " punya paket " + this.paket);
    }
}
