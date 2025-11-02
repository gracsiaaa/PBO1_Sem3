public class MainDosen {
    public static void main(String[] args) {
        Dosen dsn1 = new Dosen();
        dsn1.nama = "Bu Dani";
        dsn1.prodi = "Informatika";
        Dosen dsn2 = new Dosen();
        dsn2.nama = "Pak Yoga";
        dsn2.prodi = "Informatika";

        System.out.println("Object Dosen 1");
        System.out.println("Nama Dosen : " + dsn1.nama);
        System.out.println("Prodi Dosen : " + dsn1.prodi);

        System.out.println("---------------");

        System.out.println("Object Dosen 2");
        System.out.println("Nama Dosen : " + dsn2.nama);    
        System.out.println("Prodi Dosen : " + dsn2.prodi);
        System.out.println("---------------");

    }
}
