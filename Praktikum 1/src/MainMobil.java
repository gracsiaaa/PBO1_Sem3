public class MainMobil {
    public static void main(String[] args) {
        Mobil mobil1 = new Mobil();
        mobil1.warna = "Kuning";
        mobil1.tahun = "2009";
        
        System.out.println("---------------");

        System.out.println("Object Mobil 1");
        System.out.println("Warna Mobil : " + mobil1.warna);
        System.out.println("Tahun Mobil : " + mobil1.tahun);
        
        System.out.println("---------------");

    }

}