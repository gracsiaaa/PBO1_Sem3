public class SiswaP2 {
    public String nama, kelas;
    public SiswaP2(String nama, String kelas) {
        this.nama = nama;
        this.kelas = kelas;
    }

    public void BiayaTrip(Integer Biaya){
        Integer BiayaTrip = 300000;
          if(Biaya >= 300000){
            System.out.println("Biaya Trip Lunas");
        } else{
            System.out.println("Biaya Trip Maksmimal "+Biaya+" Rupiah");   
          }
    }
}