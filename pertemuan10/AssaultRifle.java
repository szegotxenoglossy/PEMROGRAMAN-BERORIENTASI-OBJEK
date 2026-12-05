public class AssaultRifle extends SenjataPUBG {
    private String modeTembak;

    public AssaultRifle(String namaSenjata, int damageDasar, int kapasitasPeluru, String tipePeluru, String modeTembak) {
        super(namaSenjata, damageDasar, kapasitasPeluru, tipePeluru);
        this.modeTembak = modeTembak;
    }

    public String getModeTembak() {
        return modeTembak;
    }

    public void setModeTembak(String modeTembak) {
        this.modeTembak = modeTembak;
    }

    @Override
    protected void infoSenjata() {
        super.infoSenjata();
        System.out.println("Kategori         : Assault Rifle (AR)");
        System.out.println("Mode Tembak      : " + getModeTembak());
    }

    @Override
    public void tembak() {
        System.out.println("Aksi Tembak      : Menembak beruntun (" + getModeTembak() + ") dengan peluru " + tipePeluru + " untuk jarak menengah.");
    }
}