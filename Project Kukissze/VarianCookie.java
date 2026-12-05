// file gabungan subclass (child classes) yang mewarisi superclass cookie

// child class 1: regulercookie (untuk varian klasik seperti original & matcha)
class RegulerCookie extends Cookie {
    private String tingkatKemanisan;

    public RegulerCookie(String nama, double hargaDasar, String tingkatKemanisan) {
        super(nama, hargaDasar); // Memanggil konstruktor Superclass
        this.tingkatKemanisan = tingkatKemanisan;
    }

    public String getTingkatKemanisan() {
        return tingkatKemanisan;
    }

    @Override
    public String getKategori() {
        return "Reguler (" + tingkatKemanisan + ")";
    }
}

// child class 2: premiumcookie (fitur baru: varian spesial dengan topping tambahan)
class PremiumCookie extends Cookie {
    private String toppingSpesial;
    private double biayaTopping;

    public PremiumCookie(String nama, double hargaDasar, String toppingSpesial, double biayaTopping) {
        super(nama, hargaDasar); // Memanggil konstruktor Superclass
        this.toppingSpesial = toppingSpesial;
        this.biayaTopping = biayaTopping;
    }

    public String getToppingSpesial() {
        return toppingSpesial;
    }

    @Override
    public double hitungHargaSatuan() {
        return super.hitungHargaSatuan() + biayaTopping;
    }

    @Override
    public String getKategori() {
        return "Premium + Topping " + toppingSpesial;
    }
}