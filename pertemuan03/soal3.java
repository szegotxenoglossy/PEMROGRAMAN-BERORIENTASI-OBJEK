import java.util.Scanner;

public class soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan total pembelian (Rp): ");
        double totalBeli = input.nextDouble();
        double diskon = 0;

        // Diskon 10% jika pembelian minimal Rp100.000
        if (totalBeli >= 100000) {
            diskon = 0.10 * totalBeli;
            System.out.println("Selamat, Anda mendapatkan diskon 10%!");
        } else {
            System.out.println("Belum mencapai batas minimum untuk diskon.");
        }

        double totalBayar = totalBeli - diskon;
        System.out.println("Diskon          : Rp " + diskon);
        System.out.println("Total Pembayaran: Rp " + totalBayar);

        input.close();
    }
}