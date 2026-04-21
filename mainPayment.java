import com.payment.*;

public class mainPayment {
    public static void main(String[] args) {

        payment p1 = new transferbank();
        payment p2 = new eWallet();
        payment p3 = new kartuKredit();

        p1.prosesPembayaran(100000);
        p1.cetakStruk();
        System.out.print("\n");
        

        p2.prosesPembayaran(50000);
        p2.cetakStruk();
        System.out.print("\n");

        p3.prosesPembayaran(200000);
        p3.cetakStruk();
    }
}