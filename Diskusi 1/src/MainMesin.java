public class MainMesin {
    public static void main(String[] args) {
        Mesin mesin = new Mesin();

        mesin.jenisMesin = "a";
        mesin.kondisiMesin = false; // true = hidup, false = mati

        if (mesin.kondisiMesin) {
            System.out.println("Mesin Hidup");
        } else {
            System.out.println("Mesin Mati Dan Siap Dihidupkan");
        }
    }
}
