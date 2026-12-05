import java.util.Scanner;

public class Kukissze {

    // pertemuan 4: function & parameter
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
                System.out.print("Jumlah beli:");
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

        System.out.println("=========================================");
        System.out.println("============ Struk Pesanan ==============");
        System.out.println("=========================================");
        System.out.println("Nama Pembeli: " + namaPembeli);
        System.out.println("Daftar Pesanan: ");
        System.out.println(daftarPesanan);
        System.out.printf("Total       : Rp %.0f%n", totalHarga);
        System.out.printf("Diskon      : Rp %.0f%n", diskon);
        System.out.printf("Total Bayar : Rp %.0f%n", totalBayar);
        System.out.println("Terima kasih sudah belanja di Kukissze!");
        System.out.println("=========================================");

        input.close();
    }
}