public class Manusia {
  public String Nama;
  private String Alamat;

  public String getAlamat() {
    return Alamat;
  }

  public void setAlamat(String Alamat) {
    this.Alamat = Alamat;
  }

  public void TampilNama() {
    System.out.println("Manusia dengan nama " + Nama);

  }

  public void TampilAlamat() {
    System.out.println("Manusia dengan nama " + Nama + " alamat di " + Alamat);

  }

}

class Dosen4 extends Manusia {
  public String NIDN, keahlian;
  private String gender;

  public Dosen4(String Nama, String Alamat, String NIDN, String keahlian, String gender) {
    super.Nama = Nama;
    this.NIDN = NIDN;
    this.keahlian = keahlian;
    this.gender = gender;
    setAlamat(Alamat);

  }

  public void DetailDosen() {
    System.out.println(this.Nama + " Dosen " + this.gender + " dengan NIDN " + this.NIDN +
        " adalah seorang Dosen dengan keahlian " + this.keahlian);
  }
}
