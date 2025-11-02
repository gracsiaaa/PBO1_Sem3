public class MainMobil2 {
    public static void main(String[] args){

        Mobil2 mobil1 = new Mobil2("Kuning", "Sedan Toyota");
        Mobil2 mobil2 = new Mobil2("Kuning", "Minibus Toyota");
        mobil1.Bergerak("Maju");
        mobil2.Bergerak("Mundur");
    }
}