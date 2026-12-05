public class AWM extends SniperRifle {
    private String jenisScope;

    public AWM(String namaSenjata, int damageDasar, int kapasitasPeluru, String tipePeluru, int jarakEfektifMeter, String jenisScope) {
        super(namaSenjata, damageDasar, kapasitasPeluru, tipePeluru, jarakEfektifMeter);
        this.jenisScope = jenisScope;
    }

    public String getJenisScope() {
        return jenisScope;
    }

    public void setJenisScope(String jenisScope) {
        this.jenisScope = jenisScope;
    }

    @Override
    public void reload() {
        System.out.println("Reload           : Menarik bolt-action dan memasukkan 5 peluru langka .300 Magnum dari Airdrop.");
    }

    protected void tampilkanLoadout() {
        infoSenjata();
        System.out.println("Scope Terpasang  : " + getJenisScope());
        tembak();
        reload();
    }
}