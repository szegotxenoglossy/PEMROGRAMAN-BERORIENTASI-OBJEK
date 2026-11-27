import java.util.Scanner;

public class kerucut {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);

        // input tinggi dan jari jari
        System.out.print("Tinggi (t): ");
        double t = s.nextDouble();

        System.out.print("Jari-jari (r): ");
        double r = s.nextDouble();

        // menghitung luas
        double volume = Math.PI * r * r * t / 3;

        // menampilkan nilai
        System.out.println("volume =" + Math.round(volume));
        s.close();
        
    }
}