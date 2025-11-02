public class ShapeRuang {

  public void deskripsiShape() {
    System.out.println("All shapes have an area and a perimeter");
  }

  public void MethodLuas() {
  }
}

class Lingkaran extends ShapeRuang {
  public double jari;

  public Lingkaran(double jari) {
    this.jari = jari;
  }

  public double LuasLingkaran() {
    return Math.PI * jari * jari;
  }

  @Override
  public void deskripsiShape() {
    System.out.println("Lingkaran dengan jari-jari " + jari + " Memiliki luas " + LuasLingkaran());
  }
}

class Segitiga extends ShapeRuang {
  public double alas, tinggi;

  public Segitiga(double alas, double tinggi) {
    this.alas = alas;
    this.tinggi = tinggi;
  }

  public double LuasSegitiga() {
    return 0.5 * alas * tinggi;
  }

  @Override
  public void deskripsiShape() {
    System.out.println("Segitiga dengan alas " + alas + " dan tinggi " + tinggi + " Memiliki luas " + LuasSegitiga());
  }
}
