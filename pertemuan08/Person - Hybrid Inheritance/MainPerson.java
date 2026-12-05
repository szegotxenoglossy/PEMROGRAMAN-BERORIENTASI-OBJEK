public class MainPerson {
    public static void main(String[] args) {
        // Mengisi data Mahasiswa
        Mahasiswa mhs = new Mahasiswa();
        mhs.nama = "Putri Caessa Aulia Sari";
        mhs.jenisKelamin = "Perempuan";
        mhs.nim = "20250801254";
        mhs.jurusan = "Teknik Informatika";
        mhs.semester = 3;

        // Mengisi data Dosen
        Dosen dsn = new Dosen();
        dsn.nama = "Dewi Setiowati, A.Md., S.Pd., M.Tr.Kom.";
        dsn.jenisKelamin = "Perempuan";
        dsn.nidn = "8413";
        dsn.mataKuliah = "Object Oriented Programming";
        dsn.email = "dewi.setiowati@esaunggul.ac.id";

        // Menampilkan Output
        System.out.println("========== DATA MAHASISWA ==========");
        mhs.tampilkanDataMahasiswa();

        System.out.println("\n============ DATA DOSEN ============");
        dsn.tampilkanDataDosen();
    }
}