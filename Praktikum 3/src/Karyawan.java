public class Karyawan {
    String nama;
    String jabatan;

    Karyawan(String nama, String jabatan) {
        this.nama = nama;
        this.jabatan = jabatan;
    }

    void tampilNama() {
        System.out.println("Karyawan dengan nama " + nama);
    }

    void tampilJabatan() {
        System.out.println("Karyawan dengan jabatan " + jabatan);
    }
}

class Pimpinan extends Karyawan {
    String NIK;
    double tunjangan;

    Pimpinan(String nama, String jabatan, String NIK, double tunjangan) {
        super(nama, jabatan);
        this.NIK = NIK;
        this.tunjangan = tunjangan;
    }

    void detailPimpinan() {
        System.out.println(nama + " adalah pimpinan personalia");
        System.out.println(nama + " memiliki NIK " + NIK);
    }
}
