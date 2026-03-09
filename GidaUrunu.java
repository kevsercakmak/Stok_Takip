public class GidaUrunu extends Urun{
    private String sonKullanmaTarihi;

    public GidaUrunu(String ad, double fiyat, int stokMiktar, String olcuBirimi, String sonKullanmaTarihi) {
        super(ad, fiyat, stokMiktar, olcuBirimi);
        this.sonKullanmaTarihi = sonKullanmaTarihi;
    }

    public String getSonKullanmaTarihi() { return sonKullanmaTarihi; }
    public void setSonKullanmaTarihi(String skt) { this.sonKullanmaTarihi = skt; }

    @Override
    public String getKategori(){ return "Gıda";}
    @Override
    public String toString() {
    return super.toString()+ " | SKT: " + sonKullanmaTarihi;
    }
}