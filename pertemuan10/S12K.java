public class S12K extends Shotgun {
    private String muzzleTerpasang;

    public S12K(String namaSenjata, int damageDasar, int kapasitasPeluru, String tipePeluru, int jumlahPellet, String muzzleTerpasang) {
        super(namaSenjata, damageDasar, kapasitasPeluru, tipePeluru, jumlahPellet);
        this.muzzleTerpasang = muzzleTerpasang;
    }

    public String getMuzzleTerpasang() {
        return muzzleTerpasang;
    }

    public void setMuzzleTerpasang(String muzzleTerpasang) {
        this.muzzleTerpasang = muzzleTerpasang;
    }

    @Override
    public void reload() {
        System.out.println("Reload           : Memasang magasin kotak 12 Gauge ke " + getNamaSenjata() + " dengan cepat.");
    }

    protected void tampilkanLoadout() {
        infoSenjata();
        System.out.println("Muzzle           : " + getMuzzleTerpasang());
        tembak();
        reload();
    }
}