// Superclass untuk semua jenis cookies di toko Kukissze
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

    // Method yang bisa di-override oleh subclass
    public double hitungHargaSatuan() {
        return hargaDasar;
    }

    public String getKategori() {
        return "Standard Cookie";
    }
}