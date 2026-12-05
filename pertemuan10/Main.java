import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Variabel objek terpisah (TANPA ARRAY)
        SenjataPUBG senjata1 = null;
        SenjataPUBG senjata2 = null;
        SenjataPUBG senjata3 = null;

        int jumlah = 0;

        // Validasi input jumlah minimal 2 (maksimal 3 sesuai jumlah kategori senjata)
        while (jumlah < 2 || jumlah > 3) {
            System.out.print("Masukkan jumlah senjata yang ingin diinput (minimal 2, maksimal 3): ");
            jumlah = input.nextInt();
            input.nextLine(); // Membersihkan sisa enter

            if (jumlah < 2) {
                System.out.println("Jumlah minimal adalah 2 senjata! Silakan ulangi.\n");
            } else if (jumlah > 3) {
                System.out.println("Jumlah maksimal adalah 3 senjata! Silakan ulangi.\n");
            }
        }

        // Loop input sesuai jumlah yang dimasukkan user
        for (int i = 1; i <= jumlah; i++) {
            System.out.println("\n=== INPUT DATA SENJATA KE-" + i + " ===");
            System.out.println("Pilih Jenis Senjata:");
            System.out.println("1. M416 (Assault Rifle)");
            System.out.println("2. AWM (Sniper Rifle)");
            System.out.println("3. S12K (Shotgun)");
            System.out.print("Pilihan (1/2/3): ");
            int pilihan = input.nextInt();
            input.nextLine();

            System.out.print("Nama Senjata     : ");
            String nama = input.nextLine();
            System.out.print("Damage Dasar     : ");
            int damage = input.nextInt();
            System.out.print("Kapasitas Mag    : ");
            int mag = input.nextInt();
            input.nextLine();
            System.out.print("Tipe Peluru      : ");
            String peluru = input.nextLine();

            SenjataPUBG objekSementara = null;

            if (pilihan == 1) {
                System.out.print("Mode Tembak      : ");
                String mode = input.nextLine();
                System.out.print("Attachment Utama : ");
                String attach = input.nextLine();

                // Polymorphism: Referensi SenjataPUBG -> Objek M416
                objekSementara = new M416(nama, damage, mag, peluru, mode, attach);

                // Contoh penggunaan Setter untuk upgrade kapasitas mag
                System.out.print("Upgrade Mag Baru : ");
                int magBaru = input.nextInt();
                input.nextLine();
                objekSementara.setKapasitasPeluru(magBaru);

            } else if (pilihan == 2) {
                System.out.print("Jarak Efektif (m): ");
                int jarak = input.nextInt();
                input.nextLine();
                System.out.print("Jenis Scope      : ");
                String scope = input.nextLine();

                // Polymorphism: Referensi SenjataPUBG -> Objek AWM
                objekSementara = new AWM(nama, damage, mag, peluru, jarak, scope);

            } else {
                System.out.print("Jumlah Pellet    : ");
                int pellet = input.nextInt();
                input.nextLine();
                System.out.print("Muzzle Terpasang : ");
                String muzzle = input.nextLine();

                // Polymorphism: Referensi SenjataPUBG -> Objek S12K
                objekSementara = new S12K(nama, damage, mag, peluru, pellet, muzzle);
            }

            // Simpan ke variabel objek satu per satu (bukan array)
            if (i == 1) {
                senjata1 = objekSementara;
            } else if (i == 2) {
                senjata2 = objekSementara;
            } else if (i == 3) {
                senjata3 = objekSementara;
            }
        }

        // ==========================================
        // MENAMPILKAN HASIL OUTPUT POLYMORPHISM
        // ==========================================
        System.out.println("\n==========================================");
        System.out.println("       HASIL LOADOUT SENJATA PUBG");
        System.out.println("==========================================");

        if (senjata1 != null) {
            System.out.println("\n--- SENJATA 1 ---");
            senjata1.infoSenjata();
            senjata1.tembak();
            senjata1.reload();
        }

        if (senjata2 != null) {
            System.out.println("\n--- SENJATA 2 ---");
            senjata2.infoSenjata();
            senjata2.tembak();
            senjata2.reload();
        }

        if (senjata3 != null) {
            System.out.println("\n--- SENJATA 3 ---");
            senjata3.infoSenjata();
            senjata3.tembak();
            senjata3.reload();
        }

        input.close();
    }
}