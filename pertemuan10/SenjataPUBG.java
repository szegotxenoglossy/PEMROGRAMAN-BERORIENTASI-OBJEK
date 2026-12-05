public class SenjataPUBG {
    private String namaSenjata;
    private int damageDasar;
    private int kapasitasPeluru;
    protected String tipePeluru;

    // Constructor
    public SenjataPUBG(String namaSenjata, int damageDasar, int kapasitasPeluru, String tipePeluru) {
        this.namaSenjata = namaSenjata;
        this.damageDasar = damageDasar;
        this.kapasitasPeluru = kapasitasPeluru;
        this.tipePeluru = tipePeluru;
    }

    // Getter dan Setter untuk atribut private
    public String getNamaSenjata() {
        return namaSenjata;
    }

    public void setNamaSenjata(String namaSenjata) {
        this.namaSenjata = namaSenjata;
    }

    public int getDamageDasar() {
        return damageDasar;
    }

    public void setDamageDasar(int damageDasar) {
        this.damageDasar = damageDasar;
    }

    public int getKapasitasPeluru() {
        return kapasitasPeluru;
    }

    public void setKapasitasPeluru(int kapasitasPeluru) {
        this.kapasitasPeluru = kapasitasPeluru;
    }

    // Method protected (bisa diakses subclass & satu package)
    protected void infoSenjata() {
        System.out.println("Nama Senjata     : " + getNamaSenjata());
        System.out.println("Tipe Peluru      : " + tipePeluru);
        System.out.println("Damage Dasar     : " + getDamageDasar() + " HP");
        System.out.println("Kapasitas Mag    : " + getKapasitasPeluru() + " peluru");
    }

    // Method yang akan di-override (Polymorphism)
    public void tembak() {
        System.out.println(getNamaSenjata() + " menembakkan peluru standar.");
    }

    public void reload() {
        System.out.println(getNamaSenjata() + " mengisi ulang magasin.");
    }
}