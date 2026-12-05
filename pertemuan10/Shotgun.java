public class Shotgun extends SenjataPUBG {
    private int jumlahPellet;

    public Shotgun(String namaSenjata, int damageDasar, int kapasitasPeluru, String tipePeluru, int jumlahPellet) {
        super(namaSenjata, damageDasar, kapasitasPeluru, tipePeluru);
        this.jumlahPellet = jumlahPellet;
    }

    public int getJumlahPellet() {
        return jumlahPellet;
    }

    public void setJumlahPellet(int jumlahPellet) {
        this.jumlahPellet = jumlahPellet;
    }

    @Override
    protected void infoSenjata() {
        super.infoSenjata();
        System.out.println("Kategori         : Shotgun (SG)");
        System.out.println("Sebaran Peluru   : " + getJumlahPellet() + " pellet per tembakan");
    }

    @Override
    public void tembak() {
        System.out.println("Aksi Tembak      : Menembakkan " + getJumlahPellet() + " butir timah menyebar untuk pertarungan jarak dekat!");
    }
}