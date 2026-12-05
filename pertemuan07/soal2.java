class mahasiswa {
    private String nim;
    private String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

    public mahasiswa(String nim, String nama, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        this.nim = nim;
        this.nama = nama;
        setNilaiTugas(nilaiTugas);
        setNilaiUTS(nilaiUTS);
        setNilaiUAS(nilaiUAS);
    }

    public String getNim() {
        return nim;
    }   

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getNama() {
        return nama;
    }

     public void setNama(String nama) {
        this.nama = nama;
    }

    public double getnilaiTugas() {
        return nilaiTugas;
    }

    public void setNilaiTugas(double nilaiTugas) {
        if (nilaiTugas < 0 || nilaiTugas > 100) {
            throw new IllegalArgumentException("Nilai tugas harus antara 0 dan 100");
        }
        this.nilaiTugas = nilaiTugas;
    }
    
    public double getnilaiUTS() {
        return nilaiUTS;
    }

     public void setNilaiUTS(double nilaiUTS) {
        if (nilaiUTS < 0 || nilaiUTS > 100) {
            throw new IllegalArgumentException("Nilai UTS harus antara 0 dan 100");
        }
        this.nilaiUTS = nilaiUTS;
    }

    public double getnilaiUAS() {
        return nilaiUAS;
    }

    public void setNilaiUAS(double nilaiUAS) {
        if (nilaiUAS < 0 || nilaiUAS > 100) {
            throw new IllegalArgumentException("Nilai UAS harus antara 0 dan 100");
        }
        this.nilaiUAS = nilaiUAS;
    }

    public void tampilkanData() {
        System.out.println("=== Hasil Penilaian Mahasiswa ===");
        System.out.println("NIM  :" + this.nim);
        System.out.println("Nama :" + this.nama);
        
    }
}

public class soal2 {
    public static void main(String[] args){

    }
}
