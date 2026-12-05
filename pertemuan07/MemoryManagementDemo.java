public class MemoryManagementDemo {

    // method utama
    public static void main(String[] args) {
        System.out.println("=== DEMO MEMORY MANAGEMENT JAVA ===\n");

        // b. call frames - simple variables (primitif)
        int idTransaksi = 101;
        double hargaProduk = 25000.0;
        boolean statusMember = true;
    
        // c. call frames - reference variables (objek)
        Pelanggan pembeli = new Pelanggan("Kukissze Customer", "Jakarta");

        // a. a typical calling sequence
        prosesTransaksi(idTransaksi, hargaProduk, pembeli);

        System.out.println("\nProgram selesai. Stack Frame main() dihapus dari memori.");
    }

    // method tingkat 2 dalam calling Sequence
    public static void prosesTransaksi(int id, double harga, Pelanggan pelanggan) {
        double diskon = 0.10; 
        double totalHarga = harga - (harga * diskon);

        Pesanan detailPesanan = new Pesanan("Cookies Matcha", 2);

        cetakStruk(id, totalHarga, pelanggan, detailPesanan);

    }

    // method tingkat 3 dalam calling Sequence
    public static void cetakStruk(int id, double total, Pelanggan p, Pesanan order) {
        System.out.println("---------- STRUK PEMBAYARAN ----------");
        System.out.println("ID Transaksi  : " + id);                         
        System.out.println("Nama Pembeli  : " + p.getNama());                 
        System.out.println("Menu Pesanan  : " + order.getNamaMenu());         
        System.out.println("Total Bayar   : Rp " + total);                     
        System.out.println("--------------------------------------");
    }
}

class Pelanggan {
    private String nama;
    private String kota;

    public Pelanggan(String nama, String kota) {
        this.nama = nama;
        this.kota = kota;
    }

    public String getNama() {
        return nama;
    }
}

class Pesanan {
    private String namaMenu;
    private int jumlah;

    public Pesanan(String namaMenu, int jumlah) {
        this.namaMenu = namaMenu;
        this.jumlah = jumlah;
    }

    public String getNamaMenu() {
        return namaMenu;
    }
}

