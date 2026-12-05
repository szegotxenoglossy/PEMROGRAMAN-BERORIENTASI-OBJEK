// superclass untuk semua jenis cookies di toko kukissze
public class Cookie {
    protected String nama;
    protected double hargaDasar;

    public Cookie(String nama, double hargaDasar) {
        this.nama = nama;
        this.hargaDasar = hargaDasar;
    }

    public String getNama() {
        return nama;
    }

    public double getHargaDasar() {
        return hargaDasar;
    }

    // method yang bisa di-override oleh subclass
    public double hitungHargaSatuan() {
        return hargaDasar;
    }

    public String getKategori() {
        return "Standard Cookie";
    }
}