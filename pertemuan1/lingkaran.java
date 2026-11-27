import java.util.Scanner;

public class lingkaran {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Jari-jari: ");
        double r = s.nextDouble();

        System.out.println("Keliling = " + (2 * Math.PI * r));
    }
}