public class Mobil2 {
    public String Warna, Merk;

    public Mobil2(String Warna, String Merk) {
        this.Warna = Warna;
        this.Merk = Merk;
    }

    public void Bergerak(String Gerak) {
        String Bergerak = "Maju";
        if (Gerak.equals("Maju")) {
            System.out.println(Merk + " Warna " + Warna + " Bergerak Maju");
        } else {
            System.out.println(Merk + " Warna " + Warna + " Bergerak Mundur");
        }
    }

}