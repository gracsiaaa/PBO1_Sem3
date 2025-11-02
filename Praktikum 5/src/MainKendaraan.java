public class MainKendaraan {
  public static void main(String[] args) {
    Kendaraan kendaraan1 = new Kendaraan();
    kendaraan1.punyaRoda();

    kendaraan1 = new Mobil5("Avanza", "Toyota");
    kendaraan1.punyaRoda();

    kendaraan1 = new Motor("Revo", "Honda");
    kendaraan1.punyaRoda();
  }
}
