import java.util.Scanner;

public class TokoCookiesMini {

    // pertemuan 4: function dan parameter
    public static double hitungDiskon(double total) {
        // diskon 10% jika total belanja di atas Rp50.000
        if (total > 50000) {
            return total * 0.10;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // pertemuan 2: data type & variable
        String namaPembeli;
        String namaMenu = "";
        String daftarPesanan = "";
        double harga = 0;
        double totalHarga = 0;
        String ulang;

        // input nama pembeli
        System.out.print("Masukkan nama pembeli: ");
        namaPembeli = input.nextLine();

        // pertemuan 3: control statement (perulangan)
        do {
            System.out.println("\n=== Menu Toko Cookies Mini ===");
            System.out.println("1. Original (Rp12.000)");
            System.out.println("2. Matcha (Rp15.000)");
            System.out.print("Pilih menu (1/2): ");
            int pilihan = input.nextInt();

            // pertemuan 3: control statement (percabangan)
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

            // input jumlah dan menghitung pesanan
            if (!namaMenu.isEmpty()) {
                System.out.print("Jumlah beli: ");
                int jumlah = input.nextInt();

                if (jumlah > 0) {
                    double subtotal = harga * jumlah;

                    // menyimpan daftar pesanan
                    daftarPesanan += namaMenu + " (x" + jumlah
                            + ") - Rp " + subtotal + "\n";

                    // mengakumulasi total belanja
                    totalHarga += subtotal;

                    System.out.println("Pesanan berhasil ditambahkan!");
                } else {
                    System.out.println("Jumlah beli harus lebih dari 0!");
                }
            }

            // menanyakan apakah ingin memesan lagi
            System.out.print("Mau pesan lagi? (y/n): ");
            ulang = input.next();

        } while (ulang.equalsIgnoreCase("y"));

        // memanggil function hitungDiskon()
        double diskon = hitungDiskon(totalHarga);
        double totalBayar = totalHarga - diskon;

        // mencetak struk akhir
        System.out.println("\n========== STRUK PEMBELIAN ==========");
        System.out.println("Nama Pembeli : " + namaPembeli);
        System.out.println("-------------------------------------");
        System.out.println("Daftar Pesanan:");
        System.out.print(daftarPesanan);
        System.out.println("-------------------------------------");
        System.out.printf("Total        : Rp %.0f%n", totalHarga);
        System.out.printf("Diskon       : Rp %.0f%n", diskon);
        System.out.printf("Total Bayar  : Rp %.0f%n", totalBayar);
        System.out.println("=====================================");
        System.out.println("Terima kasih sudah berbelanja!");

        input.close();
    }
}