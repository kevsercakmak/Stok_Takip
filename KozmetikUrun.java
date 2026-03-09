public class KozmetikUrun extends Urun {
    private String ciltTipi;

    public KozmetikUrun(String ad, double fiyat, int stokMiktar, String ciltTipi, String olcuBirimi){
        super(ad,fiyat,stokMiktar,olcuBirimi);
        this.ciltTipi=ciltTipi;
    }

    public String getCiltTipi(){
        return ciltTipi;
    }
    public void setCiltTipi(String ciltTipi){
        this.ciltTipi=ciltTipi;
    }
    @Override
    public String getKategori(){return "Kozmetik";}

    @Override
    public String toString(){
        return super.toString()+ " | Cilt tipi: "+ciltTipi;
    }
    
}
