public class MainOperator1 {
    public static void main(String[] args) {
        Operator1 op = new Operator1();

        op.a = 10;
        op.b = 5;
        System.out.println("Nilai a: " + op.a);
        System.out.println("Nilai b: " + op.b);
        op.penjumlahan1();
        op.pengurangan1();
    }
}
