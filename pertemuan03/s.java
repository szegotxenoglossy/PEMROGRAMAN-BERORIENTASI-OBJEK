import java.util.Scanner;

public class s           oal4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan kode hari (0-6): ");
        int kodeHari = input.nextInt();

        if (kodeHari == 0) {
            System.out.println("Hari: Minggu");
        } else if (kodeHari == 1) {
            System.out.println("Hari: Senin");
        } else if (kodeHari == 2) {
            System.out.println("Hari: Selasa");
        } else if (kodeHari == 3) {
            System.out.println("Hari: Rabu");
        } else if (kodeHari == 4) {
            System.out.println("Hari: Kamis");
        } else if (kodeHari == 5) {
            System.out.println("Hari: Jumat");
        } else if (kodeHari == 6) {
            System.out.println("Hari: Sabtu");
        } else {
            System.out.println("Kode hari tidak valid! (Gunakan angka 0 - 6)");
        }

        input.close();
    }
}