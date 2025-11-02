public class Kendaraan {
  public String nama, merek;

  public void punyaRoda() {
    System.err.println("Semua kendaraan punya roda");
  }
}

class Mobil5 extends Kendaraan {
  public Integer roda;

  public Mobil5(String nama, String merek) {
    super.nama = nama;
    super.merek = merek;
  }

  @Override
  public void punyaRoda() {
    System.err.println(this.nama + " Adalah kendaraan mobil yang punya roda 4");
  }
}

class Motor extends Kendaraan {
  public Integer roda;

  public Motor(String nama, String merek) {
    super.nama = nama;
    super.merek = merek;
  }

  @Override
  public void punyaRoda() {
    System.err.println(this.nama + " Adalah kendaraan motor yang punya roda 2");
  }
}
