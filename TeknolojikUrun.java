public class TeknolojikUrun extends Urun  {
    private  int garantiSuresi;

    public TeknolojikUrun(String ad,double fiyat,int stokMiktar,int garantiSuresi,String olcuBirimi){
        super(ad, fiyat, stokMiktar,olcuBirimi);
        this.garantiSuresi=garantiSuresi;
    }

    public int getGarantiSuresi(){
        return garantiSuresi;
    }
    public void setGarantiSuresi(int garantiSuresi){
        this.garantiSuresi=garantiSuresi;
    }
    @Override
    public String getKategori(){return "Teknoloji";}
    
    @Override
    public String toString(){
        return super.toString()+" | Garanti: "+garantiSuresi;
    }
}
