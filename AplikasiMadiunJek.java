
import java.util.ArrayList;
import java.util.List;

public class AplikasiMadiunJek {
    public static void main(String[] args) {
        List<LayananTransportasi> layananList = new ArrayList<>();

        layananList.add(new MadiunMotor("Aziz ", 5, 20000));
        layananList.add(new MadiunMobil("Aryoks", 8, 100000));
        layananList.add(new MadiunMotor("Dilla", -3, 5000)); // jarak invalid → default 1 km
        layananList.add(new MadiunMobil("Silpik", 4, 10000)); // saldo tidak cukup

        for (LayananTransportasi layanan : layananList) {
            System.out.println("--------------------------------------------------");
            System.out.println("Tarif Dihitung : Rp " + layanan.hitungTarif());
            if (layanan instanceof MadiunMotor) {
                ((MadiunMotor) layanan).prosesTransaksi();
            } else if (layanan instanceof MadiunMobil) {
                ((MadiunMobil) layanan).prosesTransaksi();
            }
            System.out.println();
        }
    }
}