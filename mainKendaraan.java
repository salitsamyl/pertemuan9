import com.kendaraan.impl.mobil;
import com.kendaraan.impl.motor;

public class mainKendaraan {
    public static void main(String[] args) {

        mobil mobil = new mobil();
        motor motor = new motor();

        mobil.nyalakanMesin();
        mobil.jalan();
        mobil.matikanMesin();

        System.out.print("\n");

        motor.nyalakanMesin();
        motor.jalan();
        motor.matikanMesin();
    }
}