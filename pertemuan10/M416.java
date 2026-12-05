public class M416 extends AssaultRifle {
    private String attachmentUtama;

    public M416(String namaSenjata, int damageDasar, int kapasitasPeluru, String tipePeluru, String modeTembak, String attachmentUtama) {
        super(namaSenjata, damageDasar, kapasitasPeluru, tipePeluru, modeTembak);
        this.attachmentUtama = attachmentUtama;
    }

    public String getAttachmentUtama() {
        return attachmentUtama;
    }

    public void setAttachmentUtama(String attachmentUtama) {
        this.attachmentUtama = attachmentUtama;
    }

    @Override
    public void reload() {
        System.out.println("Reload           : Mengganti Quickdraw Extended Mag 5.56mm pada " + getNamaSenjata() + " (2.1 detik).");
    }

    // Method protected khusus untuk mencetak detail lengkap
    protected void tampilkanLoadout() {
        infoSenjata();
        System.out.println("Attachment       : " + getAttachmentUtama());
        tembak();
        reload();
    }
}