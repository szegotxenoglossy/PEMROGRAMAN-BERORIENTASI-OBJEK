import java.util.Scanner;

public class segitiga {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Alas: ");
        double a = s.nextDouble();

        System.out.print("Tinggi: ");
        double t = s.nextDouble();

        System.out.println("Luas = " + (a * t / 2));
    }
}