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

        // b. Call Frames - Simple Variables (tipe data primitif disimpan di Stack Frame main)
        int idTransaksi = 101;
        double harga = 0;
        double totalHarga = 0;

        // c. Call Frames - Reference Variables (referensi di Stack, data asli objek di Heap)
        String namaPembeli;
        String namaMenu = "";
        String daftarPesanan = "";
        String ulang;

        System.out.print("Masukkan nama pembeli: ");
        namaPembeli = input.nextLine();

        // Input status member (true jika 'y', false jika selain 'y')
        System.out.print("Apakah pembeli memiliki member? (y/n): ");
        String inputMember = input.nextLine();
        boolean statusMember = inputMember.equalsIgnoreCase("y");

        // Membuat objek Pelanggan (disimpan di Heap)
        Pelanggan pembeli = new Pelanggan(namaPembeli, "Jakarta");

        // Membuat objek OrderService (disimpan di Heap)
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

        // Perulangan menu pesanan
        do {
            System.out.println("\nMenu Toko Cookies: ");
            System.out.println("1. Original (12.000) [Reguler]");
            System.out.println("2. Matcha (15.000) [Reguler]");
            System.out.println("3. Red Velvet + Cream Cheese (18.000 + 3.000 topping) [Premium]");
            System.out.println("4. Double Choco + Lava Melts (17.000 + 3.000 topping) [Premium]");
            System.out.print("Pilih menu (1-4): ");
            int pilihan = input.nextInt();

            // Reference variable Superclass Cookie untuk menampung objek Subclass (Inheritance)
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

        // a. A Typical Calling Sequence (Tingkat 1: main() memanggil prosesTransaksi())
        prosesTransaksi(idTransaksi, totalHarga, statusMember, pembeli, layanan, daftarPesanan, input);

        System.out.println("\nProgram selesai. Stack Frame main() dihapus dari memori.");
        input.close();
    }

    // Method Tingkat 2 dalam Calling Sequence
    public static void prosesTransaksi(int id, double totalHarga, boolean member, Pelanggan pembeli, OrderService layanan, String daftarPesanan, Scanner input) {
        // Simple variables lokal di dalam Stack Frame prosesTransaksi()
        double diskon = hitungDiskon(totalHarga);
        double totalBayar = totalHarga - diskon;

        // Reference variable lokal (objek Payment disimpan di Heap)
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

        // Melanjutkan Calling Sequence (Tingkat 2 memanggil Tingkat 3: cetakStruk())
        cetakStruk(id, totalHarga, diskon, totalBayar, member, pembeli, layanan, pembayaran, daftarPesanan);
    }

    // Method Tingkat 3 dalam Calling Sequence
    public static void cetakStruk(int id, double totalHarga, double diskon, double totalBayar, boolean member, Pelanggan p, OrderService layanan, Payment pembayaran, String daftarPesanan) {
        System.out.println("\n==================================================");
        System.out.println("===============    Struk Pesanan    ==============");
        System.out.println("==================================================");
        System.out.println("ID Transaksi   : " + id);
        System.out.println("Nama Pembeli   : " + p.getNama() + " (" + p.getKota() + ")");
        System.out.println("Status Member  : " + (member ? "Aktif" : "Non-Member"));
        System.out.println("Tipe Layanan   : " + layanan.getTipeLayanan());
        if (layanan.getTipeLayanan().contains("Pick Up")) {
            System.out.println("Lokasi Ambil   : " + layanan.getLokasiCabang());
        } else {
            System.out.println("Alamat Tujuan  : " + layanan.getAlamatDelivery());
        }
        System.out.println("--------------------------------------------------");
        System.out.println("Daftar Pesanan: ");
        System.out.println(daftarPesanan);
        System.out.printf("Total          : Rp %.0f%n", totalHarga);
        System.out.printf("Diskon         : Rp %.0f%n", diskon);
        System.out.printf("Total Bayar    : Rp %.0f%n", totalBayar);
        System.out.println("Metode Bayar   : " + pembayaran.getMetodePembayaran() + " (Lunas)");
        System.out.println("Terima kasih sudah belanja di Kukissze!");
        System.out.println("==================================================");

        // Visualisasi ringkasan Memory Management yang terjadi selama program berjalan
        System.out.println("\n=== RINGKASAN MEMORY MANAGEMENT JAVA ===");
        System.out.println("1. Calling Sequence : main() -> prosesTransaksi() -> cetakStruk()");
        System.out.println("2. Stack (Primitif) : id=" + id + ", totalBayar=" + totalBayar + ", member=" + member);
        System.out.println("3. Heap (Objek)     : Pelanggan(" + p.getNama() + "), OrderService, Payment, Subclass Cookie");
        System.out.println("========================================");
    }
}

// Class Pendukung 1: Pelanggan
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

// Class Pendukung 2: OrderService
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

// Class Pendukung 3: Payment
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