public class PetShopUrunu extends Urun {
    private String evcilHayvanTuru;

    public PetShopUrunu(String ad, double fiyat, int stokMiktar, String olcuBirimi, String evcilHayvanTuru) {
        super(ad, fiyat, stokMiktar, olcuBirimi);
        this.evcilHayvanTuru = evcilHayvanTuru;
    }

    public String getEvcilHayvanTuru() { return evcilHayvanTuru; }
    public void setEvcilHayvanTuru(String evcilHayvanTuru) { this.evcilHayvanTuru = evcilHayvanTuru; }

    @Override
    public String getKategori() { return "Petshop"; }

    @Override
    public String toString() {
        return super.toString() + " | Hayvan Türü: " + evcilHayvanTuru;
    }
}