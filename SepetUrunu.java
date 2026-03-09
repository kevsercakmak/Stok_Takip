public class SepetUrunu {
    Urun urun;
    int miktar;

    public Urun getUrun() {
        return urun;
    }

    public void setUrun(Urun urun) {
        this.urun = urun;
    }

    public int getMiktar() {
        return miktar;
    }

    public void setMiktar(int miktar) {
        this.miktar = miktar;
    }

    public SepetUrunu(Urun urun,int miktar){ 
        this.urun=urun;
        this.miktar=miktar;
    }
}
