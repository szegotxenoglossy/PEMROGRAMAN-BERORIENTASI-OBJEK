import java.util.Scanner;

public class persegipanjang {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Panjang: ");
        double p = s.nextDouble();

        System.out.print("Lebar: ");
        double l = s.nextDouble();

        System.out.println("Luas = " + (p * l));
    }
}