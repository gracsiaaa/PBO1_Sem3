public class MainRuang {
  public static void main(String[] args) {
    ShapeRuang shaperuang = new ShapeRuang();
    shaperuang.deskripsiShape();
    ShapeRuang segitiga = new Segitiga(10, 15);
    segitiga.deskripsiShape();
    ShapeRuang lingkaran = new Lingkaran(10);
    lingkaran.deskripsiShape();
  }
}
