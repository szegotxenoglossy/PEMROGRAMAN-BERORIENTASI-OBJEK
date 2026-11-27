import java.util.Scanner;

class buku {
    String judul;
    String penulis;
    int tahunTerbit;

    public buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    public void tampilkanInfo() {
        System.out.println("=== DATA BUKU ===");
        System.out.println("Judul        :" + this.judul);
        System.out.println("Penulis      :" + this.penulis);
        System.out.println("Tahun Terbit :" + this.tahunTerbit);
        System.out.println();
    }
}

public class soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("--- Input Data Buku 1 ---");
        System.out.print("Masukkan Judul: ");
        String judul1 = input.nextLine();
        System.out.print("Masukkan Penulis: ");
        String penulis1 = input.nextLine();
        System.out.print("Masukkan Tahun Terbit: ");
        int tahunTerbit1 = input.nextInt();
        input.nextLine();

        System.out.println("--- Input Data Buku  ---");
        System.out.print("Masukkan Judul: ");
        String judul2 = input.nextLine();
        System.out.print("Masukkan Penulis: ");
        String penulis2 = input.nextLine();
        System.out.print("Masukkan Tahun Terbit: ");
        int tahunTerbit2 = input.nextInt();
        input.nextLine();

        System.out.println("===========================");

        buku buku1 = new buku(judul1, penulis1, tahunTerbit1);
        buku buku2 = new buku(judul2, penulis2, tahunTerbit2);
    
        buku1.tampilkanInfo();
        buku2.tampilkanInfo();

        input.close();

    }
}