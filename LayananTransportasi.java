// LayananTransportasi.java
public abstract class LayananTransportasi {
    protected String namaDriver;
    protected double jarak;
    protected double saldoUser;

    public LayananTransportasi(String namaDriver, double jarak, double saldoUser) {
        this.namaDriver = namaDriver;
        this.jarak = (jarak <= 0) ? 1 : jarak;
        this.saldoUser = saldoUser;
    }

    public abstract double hitungTarif();
}