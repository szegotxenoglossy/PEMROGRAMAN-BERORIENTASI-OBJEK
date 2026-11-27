public class Mahasiswa extends Person {
    String nim;
    String jurusan;
    int semester;

    void tampilkanDataMahasiswa() {
        tampilkanProfilUmum();
        System.out.println("NIM           : " + nim);
        System.out.println("Jurusan       : " + jurusan);
        System.out.println("Semester      : " + semester);
    }
}