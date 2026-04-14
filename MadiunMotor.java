// MadiunMotor.java
public class MadiunMotor extends LayananTransportasi {

    public MadiunMotor(String namaDriver, double jarak, double saldoUser) {
        super(namaDriver, jarak, saldoUser);
    }


    @Override
    public double hitungTarif() {
        return jarak * 2500;
    }

    public void prosesTransaksi() {
        System.out.println("=== Transaksi oleh Bangkit Cahya Linuwih - 254311027 ===");
        double totalBayar = hitungTarif();
        if (saldoUser >= totalBayar) {
            saldoUser -= totalBayar;
            System.out.println("Layanan     : Madiun Motor");
            System.out.println("Nama Driver : " + namaDriver);
            System.out.println("Jarak       : " + jarak + " km");
            System.out.println("Total Bayar : Rp " + totalBayar);
            System.out.println("Sisa Saldo  : Rp " + saldoUser);
        } else {
            System.out.println("Gagal: Saldo tidak mencukupi untuk perjalanan ini!");
        }
    }
}