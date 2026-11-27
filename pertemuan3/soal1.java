import java.util.Scanner;

public class soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan pertama: ");
        int bil1 = input.nextInt();
        System.out.print("Masukkan bilangan kedua: ");
        int bil2 = input.nextInt();

        if (bil1 > bil2) {
            System.out.println("Bilangan terbesar adalah: " + bil1);
        } else if (bil2 > bil1) {
            System.out.println("Bilangan terbesar adalah: " + bil2);
        } else {
            System.out.println("Kedua bilangan bernilai sama.");
        }

        input.close();
    }
}