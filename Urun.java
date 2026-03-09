public abstract class Urun implements IStokBildirimi{
    private String ad;
    private double fiyat;
    private int stokMiktar;
    private String olcuBirimi;

    public Urun(String ad,double fiyat,int stokMiktar,String olcuBirimi){
        this.ad=ad;
        setFiyat(fiyat);
        setStokMiktar(stokMiktar);
        this.olcuBirimi=olcuBirimi;
    }

    public String getAd(){
        return ad;
    }
    public void setAd(String ad){
        if(ad.isEmpty()){
            System.out.println("Ürün ismi boş geçilemez!");
        }else{
            this.ad=ad;
        }
    }
    public double getFiyat(){
        return fiyat;
    }
    public final void setFiyat(double fiyat){
        if(fiyat<=0){
            System.out.println("Ürün fiyatı 0'dan küçük veya eşit olamaz!");
        }else{
            this.fiyat=fiyat;
        }
    }
    public int getStokMiktar(){
        return stokMiktar;
    }
    public final void setStokMiktar(int stokMiktar){
        if(stokMiktar<0){
            System.out.println("Stok miktarı negatif değer alamaz!");
        }else{
            this.stokMiktar=stokMiktar;
        }
    }
    public String getOlcuBirimi() { return olcuBirimi; }
    public void setOlcuBirimi(String olcuBirimi) { this.olcuBirimi = olcuBirimi; }

    public void stokEkle(int miktar){
        stokMiktar +=miktar;
        System.out.println(miktar+" "+olcuBirimi+" stok eklendi. Yeni stok: "+stokMiktar+" "+olcuBirimi);
        stokSeviyesiKontrolEt(10);
    }
    public void stokAzalt(int miktar){
    if(miktar<=stokMiktar){
        setStokMiktar(this.stokMiktar - miktar);
    }else{
        System.out.println("Yetersiz ürün miktarı! Stokta: "+stokMiktar+" "+olcuBirimi+" var.");
        }
    }

    public abstract String getKategori();

    @Override
    public void stokSeviyesiKontrolEt(int esikDeger) {
        if (stokMiktar <= esikDeger) {
            bildirimYap(getAd() + " ürününde stok kritik seviyeye düştü! (Kalan: " + stokMiktar + " "+olcuBirimi+")");
        }
    }
    @Override
    public void bildirimYap(String mesaj) {
        System.out.println("!!! STOK UYARISI !!!: " + mesaj);
    }
    @Override
    public String toString(){
        return "Ürün adı: "+ad+
        " | Fiyat: "+fiyat+
        " | Stok: "+stokMiktar+
        " | Olcu Birimi: "+olcuBirimi+
        " | Kategori: "+getKategori();
    }

}
