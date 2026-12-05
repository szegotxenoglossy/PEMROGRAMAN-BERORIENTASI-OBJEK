public class SniperRifle extends SenjataPUBG {
    private int jarakEfektifMeter;

    public SniperRifle(String namaSenjata, int damageDasar, int kapasitasPeluru, String tipePeluru, int jarakEfektifMeter) {
        super(namaSenjata, damageDasar, kapasitasPeluru, tipePeluru);
        this.jarakEfektifMeter = jarakEfektifMeter;
    }

    public int getJarakEfektifMeter() {
        return jarakEfektifMeter;
    }

    public void setJarakEfektifMeter(int jarakEfektifMeter) {
        this.jarakEfektifMeter = jarakEfektifMeter;
    }

    @Override
    protected void infoSenjata() {
        super.infoSenjata();
        System.out.println("Kategori         : Sniper Rifle (SR)");
        System.out.println("Jarak Efektif    : " + getJarakEfektifMeter() + " meter");
    }

    @Override
    public void tembak() {
        System.out.println("Aksi Tembak      : Membidik lewat scope dan menembak presisi hingga jarak " + getJarakEfektifMeter() + "m!");
    }
}