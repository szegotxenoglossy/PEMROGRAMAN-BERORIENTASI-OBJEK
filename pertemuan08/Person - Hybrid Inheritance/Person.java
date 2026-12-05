public class Person {
    String nama;
    String jenisKelamin;
    String universitas = "Universitas Esa Unggul";

    void tampilkanProfilUmum() {
        System.out.println("Nama          : " + nama);
        System.out.println("Jenis Kelamin : " + jenisKelamin);
        System.out.println("Universitas   : " + universitas);
    }
}