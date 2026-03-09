public class KirtasiyeUrunu extends Urun {
    private String malzemeTuru;

    public KirtasiyeUrunu(String ad,double fiyat,int stokMiktar,String malzemeTuru,String olcuBirimi){
        super(ad, fiyat, stokMiktar,olcuBirimi);
        this.malzemeTuru=malzemeTuru;
    }
    public String getMalzemeTuru(){
        return malzemeTuru;
    }
    public void setMalzemeTuru(String malzemeTuru){
        this.malzemeTuru=malzemeTuru;
    }
        @Override
    public String getKategori(){return "Kırtasiye";}
    @Override
    public String toString(){
        return super.toString()+" | Malzeme Türü: "+malzemeTuru;
    }
}
