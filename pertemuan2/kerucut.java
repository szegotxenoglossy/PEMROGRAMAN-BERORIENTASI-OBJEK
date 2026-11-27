import java.util.Scanner;

public class kerucut {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        // input jari-jari dan tinggi kerucut
        System.out.print("Jari-jari:");
        double r = s.nextDouble();

        System.out.print("Tinggi: ");
        double t = s.nextDouble();

        // menghitung volume kerucut
        double volume = Math.PI * r * r * t / 3;

        // menampilkan nilai
        System.out.println("Volume kerucut: " + Math.round(volume));
        s.close();
    }
}