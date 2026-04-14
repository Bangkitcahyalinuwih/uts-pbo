public class MadiunMobil extends LayananTransportasi {
    private static final double BIAYA_ADMIN = 3000 + (27 * 100);//nim saya 27

    public MadiunMobil(String namaDriver, double jarak, double saldoUser) {
        super(namaDriver, jarak, saldoUser);
    }

    @Override
    public double hitungTarif() {
        return (jarak * 5000) + BIAYA_ADMIN;
    }

     public void prosesTransaksi() {
        System.out.println("=== Transaksi oleh Bangkit Cahya Linuwih - 254311027 ===");
        double totalBayar = hitungTarif();
        if (saldoUser >= totalBayar) {
            saldoUser -= totalBayar;
            System.out.println("Layanan     : Madiun Mobil");
            System.out.println("Nama Driver : " + namaDriver);
            System.out.println("Jarak       : " + jarak + " km");
            System.out.println("Biaya Admin : Rp " + BIAYA_ADMIN);
            System.out.println("Total Bayar : Rp " + totalBayar);
            System.out.println("Sisa Saldo  : Rp " + saldoUser);
        } else {
            System.out.println("Gagal: Saldo tidak mencukupi untuk perjalanan ini!");
        }
    }


    
}
