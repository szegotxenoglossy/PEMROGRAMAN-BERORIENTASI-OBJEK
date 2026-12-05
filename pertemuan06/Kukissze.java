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

        // pertemuan 2: tipe data & variabel
        String namaPembeli;
        String namaMenu = "";
        String daftarPesanan = "";
        double harga = 0;
        double totalHarga = 0;
        String ulang;

        System.out.print("Masukkan nama pembeli: ");
        namaPembeli = input.nextLine();

        // fitur tambahan (pick up / delivery)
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

        // pertemuan 3: control statement (perulangan)
        do {
            System.out.println("\nMenu Toko Cookies: ");
            System.out.println("1. Original (12.000)");
            System.out.println("2. Matcha (15.000)");
            System.out.print("Pilih menu (1/2): ");
            int pilihan = input.nextInt();

            if (pilihan == 1) {
                namaMenu = "Original";
                harga = 12000;
            } else if (pilihan == 2) {
                namaMenu = "Matcha";
                harga = 15000;
            } else {
                System.out.println("Pilihan salah!");
                namaMenu = "";
            }

            if (!namaMenu.isEmpty()) {
                System.out.print("Jumlah beli: ");
                int jumlah = input.nextInt();

                if (jumlah > 0) {
                    double subtotal = harga * jumlah;
                    daftarPesanan += namaMenu + " (x" + jumlah + ") - Rp " + subtotal + "\n";
                    totalHarga += subtotal;
                    System.out.println("Pesanan berhasil ditambahkan!");
                } else {
                    System.out.println("Jumlah beli harus lebih dari 0!");
                }
            }

            System.out.print("Mau pesan lagi? (y/n) ");
            ulang = input.next();

        } while (ulang.equalsIgnoreCase("y"));

        double diskon = hitungDiskon(totalHarga);
        double totalBayar = totalHarga - diskon;

        // fitur tambahan (pembayaran cashless)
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

        // struk pesanan di update untuk menampilkan metode pembayaran cashless
        System.out.println("=========================================");
        System.out.println("============ Struk Pesanan ==============");
        System.out.println("=========================================");
        System.out.println("Nama Pembeli : " + namaPembeli);
        System.out.println("Tipe Layanan : " + layanan.getTipeLayanan());
        if (layanan.getTipeLayanan().contains("Pick Up")) {
            System.out.println("Lokasi Ambil : " + layanan.getLokasiCabang());
        } else {
            System.out.println("Alamat Tujuan : " + layanan.getAlamatDelivery());
        }
        System.out.println("-----------------------------------------");
        System.out.println("Daftar Pesanan: ");
        System.out.println(daftarPesanan);
        System.out.printf("Total       : Rp %.0f%n", totalHarga);
        System.out.printf("Diskon      : Rp %.0f%n", diskon);
        System.out.printf("Total Bayar : Rp %.0f%n", totalBayar);
        System.out.println("Metode Bayar : " + pembayaran.getMetodePembayaran() + " (Lunas)");
        System.out.println("Terima kasih sudah belanja di Kukissze!");
        System.out.println("=========================================");

        input.close();
    }
}

// class pendukung ditaruh di bawah class kukissze
class OrderService {
    private int tipeLayanan;
    private String lokasiCabang;
    private String alamatDelivery;

    // 1. konstruktor tanpa parameter (default)
    public OrderService() {
        this.tipeLayanan = 1;
        this.lokasiCabang = "Pusat";
        this.alamatDelivery = "-";
    }

    // 2. konstruktor dengan parameter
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

class Payment {
    private double totalTagihan;
    private String metodePembayaran;
    private boolean statusBayar;

    // 1. konstruktor tanpa parameter (default)
    public Payment() {
        this.statusBayar = false;
        this.metodePembayaran = "Belum Dipilih";
    }

    // 2. konstruktor dengan parameter total tagihan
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