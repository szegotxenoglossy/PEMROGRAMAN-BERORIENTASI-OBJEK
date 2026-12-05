import java.util.Scanner;

public class kubus {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        // Input panjang sisi dari pengguna
        System.out.print("Sisi: ");
        double sisi = s.nextDouble();

        // Perhitungan volume dan luas permukaan
        double volume = Math.pow(sisi, 3);
        double luasPermukaan = 6 * (sisi * sisi);

        // Menampilkan hasil
        System.out.println("Volume = " + volume);
        System.out.println("Luas Permukaan = " + luasPermukaan);
    }
}