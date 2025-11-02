public class MainKaryawan {
    public static void main(String[] args) {
        Pimpinan p = new Pimpinan("Cinta", "Direktur",
                "07223456", 5000000);

        p.tampilNama();
        p.tampilJabatan();
        p.detailPimpinan();
    }
}