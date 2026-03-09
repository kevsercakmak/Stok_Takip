public class TemizlikUrunu extends Urun {
    private String kullanimAlani;

    public TemizlikUrunu(String ad,double fiyat,int stokMiktar,String olcuBirimi,String kullanimAlani){
        super(ad, fiyat, stokMiktar,olcuBirimi);
        this.kullanimAlani=kullanimAlani;
    }
    public String getKullanimAlani(){
        return kullanimAlani;
    }
    public void setKullanimAlani(String alan){
        this.kullanimAlani=alan;
    }
    @Override
    public String getKategori(){return "Temizlik";}

    @Override
    public String toString() {
        return super.toString()+
        " | Kullanım Alanı: " + kullanimAlani;
    }

}
