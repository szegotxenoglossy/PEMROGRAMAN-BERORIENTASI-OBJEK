public class Dosen extends Employee {
    String nidn;
    String mataKuliah;
    String email;

    void tampilkanDataDosen() {
        tampilkanProfilUmum();
        tampilkanStatusPegawai();
        System.out.println("NIDN          : " + nidn);
        System.out.println("Mata Kuliah   : " + mataKuliah);
        System.out.println("Email         : " + email);
    }
}