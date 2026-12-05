import java.util.Scanner;

public class Kukissze {

    // konstruktor
    public Kukissze() {
    }

    public static double hitungDiskon(double total) {
        if (total >= 50000) {
            return total * 0.10;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // b. call frames - simple variables (tipe data primitif disimpan di stack frame main)
        int idTransaksi = 101;
        double harga = 0;
        double totalHarga = 0;

        // c. call frames - reference variables (referensi di stack, data asli objek di heap)
        String namaPembeli;
        String namaMenu = "";
        String daftarPesanan = "";
        String ulang;

        System.out.print("Masukkan nama pembeli: ");
        namaPembeli = input.nextLine();

        // input status member (true jika 'y', false jika selain 'y')
        System.out.print("Apakah pembeli memiliki member? (y/n): ");
        String inputMember = input.nextLine();
        boolean statusMember = inputMember.equalsIgnoreCase("y");

        // membuat objek pelanggan (disimpan di Heap)
        Pelanggan pembeli = new Pelanggan(namaPembeli, "Jakarta");

        // membuat objek orderservice (disimpan di heap)
        OrderService layanan = new OrderService();
        System.out.println("\nPilih Metode Pengambilan Pesanan:");
        System.out.println("1. Pick Up (Ambil Sendiri di Toko)");
        System.out.println("2. Delivery (Kirim ke Alamat)");
        System.out.print("Pilih layanan (1/2): ");
        int pilihLayanan = input.nextInt();
        layanan.setTipeLayanan(pilihLayanan);

        if (pilihLayanan == 1) {
            layanan.setLokasiCabang("Kukissze Store - Cabang Terdekat");
        } else {
            input.nextLine(); // clear buffer
            System.out.print("Masukkan alamat pengiriman: ");
            String alamat = input.nextLine();
            layanan.setAlamatDelivery(alamat);
        }

        do {
            System.out.println("\nMenu Toko Cookies: ");
            System.out.println("1. Original (12.000) [Reguler]");
            System.out.println("2. Matcha (15.000) [Reguler]");
            System.out.println("3. Red Velvet + Cream Cheese (18.000 + 3.000 topping) [Premium]");
            System.out.println("4. Double Choco + Lava Melts (17.000 + 3.000 topping) [Premium]");
            System.out.print("Pilih menu (1-4): ");
            int pilihan = input.nextInt();

            // reference variable superclass cookie untuk menampung objek subclass (inheritance)
            Cookie cookieDipilih = null;

            if (pilihan == 1) {
                cookieDipilih = new RegulerCookie("Original", 12000, "Normal Sweet");
                namaMenu = cookieDipilih.getNama();
                harga = cookieDipilih.hitungHargaSatuan();
            } else if (pilihan == 2) {
                cookieDipilih = new RegulerCookie("Matcha", 15000, "Less Sweet");
                namaMenu = cookieDipilih.getNama();
                harga = cookieDipilih.hitungHargaSatuan();
            } else if (pilihan == 3) {
                cookieDipilih = new PremiumCookie("Red Velvet", 18000, "Cream Cheese", 3000);
                namaMenu = cookieDipilih.getNama();
                harga = cookieDipilih.hitungHargaSatuan();
            } else if (pilihan == 4) {
                cookieDipilih = new PremiumCookie("Double Choco", 17000, "Lava Melts", 3000);
                namaMenu = cookieDipilih.getNama();
                harga = cookieDipilih.hitungHargaSatuan();
            } else {
                System.out.println("Pilihan salah!");
                namaMenu = "";
            }

            if (!namaMenu.isEmpty() && cookieDipilih != null) {
                System.out.print("Jumlah beli: ");
                int jumlah = input.nextInt();

                if (jumlah > 0) {
                    double subtotal = harga * jumlah;
                    daftarPesanan += namaMenu + " [" + cookieDipilih.getKategori() + "] (x" + jumlah + ") - Rp " + subtotal + "\n";
                    totalHarga += subtotal;
                    System.out.println("Pesanan berhasil ditambahkan!");
                } else {
                    System.out.println("Jumlah beli harus lebih dari 0!");
                }
            }

            System.out.print("Mau pesan lagi? (y/n) ");
            ulang = input.next();

        } while (ulang.equalsIgnoreCase("y"));

        // typical calling sequence (tingkat 1: main() memanggil prosesTransaksi())
        prosesTransaksi(idTransaksi, totalHarga, statusMember, pembeli, layanan, daftarPesanan, input);

        System.out.println("\nProgram selesai. Stack Frame main() dihapus dari memori.");
        input.close();
    }

    // method tingkat 2 dalam calling sequence
    public static void prosesTransaksi(int id, double totalHarga, boolean statusMember, Pelanggan pembeli, OrderService layanan, String daftarPesanan, Scanner input) {
        // simple variables lokal di dalam stack frame prosesTransaksi()
        double diskon = hitungDiskon(totalHarga);
        double totalBayar = totalHarga - diskon;

        // reference variable lokal (objek Payment disimpan di Heap)
        Payment pembayaran = new Payment();
        pembayaran.setTotalTagihan(totalBayar);

        input.nextLine();
        boolean pembayaranValid = false;

        do {
            System.out.println("\n--- Pilih Metode Pembayaran (Cashless Only) ---");
            System.out.println("- QRIS");
            System.out.println("- Debit");
            System.out.println("- E-Wallet");
            System.out.print("Masukkan pilihan pembayaran: ");
            String metodeInput = input.nextLine();

            pembayaran.setMetodePembayaran(metodeInput);
            pembayaranValid = pembayaran.isStatusBayar();

        } while (!pembayaranValid);

        // memanggil method tingkat 3 dalam calling sequence
        cetakStruk(id, totalHarga, diskon, totalBayar, statusMember, pembeli, layanan, pembayaran, daftarPesanan);
    }

    // method tingkat 3 dalam calling sequence
    public static void cetakStruk(int id, double totalHarga, double diskon, double totalBayar, boolean statusMember, Pelanggan p, OrderService layanan, Payment pembayaran, String daftarPesanan) {
        System.out.println("\n=========================================");
        System.out.println("============ Struk Pesanan ==============");
        System.out.println("=========================================");
        System.out.println("ID Transaksi  : " + id);
        System.out.println("Nama Pembeli  : " + p.getNama() + " (" + p.getKota() + ")");
        System.out.println("Status Member : " + (statusMember ? "Aktif" : "Non-Member"));
        System.out.println("Tipe Layanan  : " + layanan.getTipeLayanan());
        if (layanan.getTipeLayanan().contains("Pick Up")) {
            System.out.println("Lokasi Ambil  : " + layanan.getLokasiCabang());
        } else {
            System.out.println("Alamat Tujuan : " + layanan.getAlamatDelivery());
        }
        System.out.println("-----------------------------------------");
        System.out.println("Daftar Pesanan: ");
        System.out.println(daftarPesanan);
        System.out.printf("Total         : Rp %.0f%n", totalHarga);
        System.out.printf("Diskon        : Rp %.0f%n", diskon);
        System.out.printf("Total Bayar   : Rp %.0f%n", totalBayar);
        System.out.println("Metode Bayar  : " + pembayaran.getMetodePembayaran() + " (Lunas)");
        System.out.println("Terima kasih sudah belanja di Kukissze!");
        System.out.println("=========================================");

        // visualisasi ringkasan memory management yang terjadi selama program berjalan
        System.out.println("\n=== RINGKASAN MEMORY MANAGEMENT JAVA ===");
        System.out.println("1. Calling Sequence : main() -> prosesTransaksi() -> cetakStruk()");
        System.out.println("2. Stack (Primitif) : id=" + id + ", totalBayar=" + totalBayar + ", member=" + statusMember);
        System.out.println("3. Heap (Objek)     : Pelanggan(" + p.getNama() + "), OrderService, Payment, Subclass Cookie");
    }
}

// class pendukung 1: pelanggan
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

    public String getKota() {
        return kota;
    }
}

// class pendukung 2: orderservice
class OrderService {
    private int tipeLayanan;
    private String lokasiCabang;
    private String alamatDelivery;

    public OrderService() {
        this.tipeLayanan = 1;
        this.lokasiCabang = "Pusat";
        this.alamatDelivery = "-";
    }

    public OrderService(int tipeLayanan, String lokasiCabang, String alamatDelivery) {
        this.tipeLayanan = tipeLayanan;
        this.lokasiCabang = lokasiCabang;
        this.alamatDelivery = alamatDelivery;
    }

    public void setTipeLayanan(int tipeLayanan) {
        this.tipeLayanan = tipeLayanan;
    }

    public void setLokasiCabang(String lokasiCabang) {
        this.lokasiCabang = lokasiCabang;
    }

    public void setAlamatDelivery(String alamatDelivery) {
        this.alamatDelivery = alamatDelivery;
    }

    public String getTipeLayanan() {
        if (tipeLayanan == 1) {
            return "Pick Up (Ambil Sendiri di Toko)";
        } else if (tipeLayanan == 2) {
            return "Delivery (Kirim ke Alamat)";
        }
        return "Unknown";
    }

    public String getLokasiCabang() {
        return lokasiCabang;
    }

    public String getAlamatDelivery() {
        return alamatDelivery;
    }
}

// class pendukung 3: payment
class Payment {
    private double totalTagihan;
    private String metodePembayaran;
    private boolean statusBayar;

    public Payment() {
        this.statusBayar = false;
        this.metodePembayaran = "Belum Dipilih";
    }

    public Payment(double totalTagihan) {
        this.totalTagihan = totalTagihan;
        this.statusBayar = false;
        this.metodePembayaran = "Belum Dipilih";
    }

    public void setTotalTagihan(double totalTagihan) {
        this.totalTagihan = totalTagihan;
    }

    public void setMetodePembayaran(String metodePembayaran) {
        String metode = metodePembayaran.trim();

        if (metode.equalsIgnoreCase("QRIS") ||
            metode.equalsIgnoreCase("Debit") ||
            metode.equalsIgnoreCase("E-Wallet")) {
            this.metodePembayaran = metode.toUpperCase();
            this.statusBayar = true;
        } else {
            System.out.println("Maaf, pembayaran tunai tidak diterima! Harap pilih QRIS, Debit, atau E-Wallet.");
            this.statusBayar = false;
        }
    }

    public boolean isStatusBayar() {
        return statusBayar;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }
}

// superclass untuk semua jenis cookies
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

    // method yang akan di-override oleh subclass
    public double hitungHargaSatuan() {
        return hargaDasar;
    }

    public String getKategori() {
        return "Standard Cookie";
    }
}

// file gabungan subclass (child classes) yang mewarisi superclass cookie

// child class 1: regulercookie (untuk varian klasik seperti original & matcha)
class RegulerCookie extends Cookie {
    private String tingkatKemanisan;

    public RegulerCookie(String nama, double hargaDasar, String tingkatKemanisan) {
        super(nama, hargaDasar); // Memanggil konstruktor Superclass
        this.tingkatKemanisan = tingkatKemanisan;
    }

    public String getTingkatKemanisan() {
        return tingkatKemanisan;
    }

    @Override
    public String getKategori() {
        return "Reguler (" + tingkatKemanisan + ")";
    }
}

// child class 2: premiumcookie (fitur baru: varian spesial dengan topping tambahan)
class PremiumCookie extends Cookie {
    private String toppingSpesial;
    private double biayaTopping;

    public PremiumCookie(String nama, double hargaDasar, String toppingSpesial, double biayaTopping) {
        super(nama, hargaDasar); // Memanggil konstruktor Superclass
        this.toppingSpesial = toppingSpesial;
        this.biayaTopping = biayaTopping;
    }

    public String getToppingSpesial() {
        return toppingSpesial;
    }

    @Override
    public double hitungHargaSatuan() {
        return super.hitungHargaSatuan() + biayaTopping;
    }

    @Override
    public String getKategori() {
        return "Premium + Topping " + toppingSpesial;
    }
}