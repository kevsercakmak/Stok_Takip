
import java.util.ArrayList;

public class Sepet{
    private final ArrayList<SepetUrunu> sepetUrunleri=new ArrayList<>();
    private String odemeYontemi;

    public String getOdemeYontemi(){
        return odemeYontemi;
    }
    public void setOdemeYontemi(String odemeYontemi){this.odemeYontemi=odemeYontemi;}

    public void urunEkle(Urun urun, int miktar) {
        if (miktar <= 0) {
            System.out.println("Miktar 0'dan büyük olmalıdır.");
            return;
        }
        int mevcutStok = urun.getStokMiktar();
        int kalanStok = mevcutStok - miktar;
        
        if (kalanStok >= 0) {
            sepetUrunleri.add(new SepetUrunu(urun, miktar));
            
            System.out.println(miktar + " " + urun.getOlcuBirimi() + " " + urun.getAd() + " sepete eklendi.");
            System.out.println("Kalan Stok: " + kalanStok + " " + urun.getOlcuBirimi());
            
        } else {
            System.out.println("Yetersiz stok! Stokta sadece " + mevcutStok + " " + urun.getOlcuBirimi() + " var.");
        }
    }
    public double toplamFiyatHesapla() {
        double toplam = 0;
        for (SepetUrunu item : sepetUrunleri) {
            toplam += item.urun.getFiyat() * item.miktar;
        }
        return toplam;
    }
    public void sepetiListele(){
        if (sepetUrunleri.isEmpty()) {
            System.out.println("Sepetinizde ürün bulunmamaktadır.");
        } else {
            System.out.println("\n--- Sepet İçeriği ---");
            for (SepetUrunu item : sepetUrunleri) {
                System.out.println(" > " + item.urun.getAd() + 
                " (" + item.miktar + " " + item.urun.getOlcuBirimi() + ") - " + 
                 (item.urun.getFiyat() * item.miktar) + " TL"); 
            }
            System.out.println("Toplam Tutar: " + toplamFiyatHesapla() + " TL");
        }
    }
    public void odemeYap(String yontem){
        if(sepetUrunleri.isEmpty()){
            System.out.println("Ödeme yapmak için sepette ürün olmalıdır!");
            return;
        }

        this.odemeYontemi=yontem;
        double toplam=toplamFiyatHesapla();
        System.out.println("\n** SATIŞ TAMAMLANDI **");
        System.out.println("Toplam tutar: "+toplam+ "TL");
        System.out.println("Ödeme yöntemi: "+yontem);

        stoklariAzalt();
        sepetiBosalt();
    }
    private void stoklariAzalt(){
        for(SepetUrunu item : sepetUrunleri){
            item.urun.stokAzalt(item.miktar);
        }
    }
    void sepetiBosalt(){
        sepetUrunleri.clear();
        this.odemeYontemi=null;
        System.out.println("\nSepet boşaltıldı. İşlem başarılı.");
    }
    public void sonUrunuSil() {
        if (!sepetUrunleri.isEmpty()) {
            SepetUrunu sonUrun = sepetUrunleri.remove(sepetUrunleri.size() - 1);
            System.out.println(sonUrun.miktar + " " + sonUrun.urun.getOlcuBirimi() + " " + sonUrun.urun.getAd() + " sepetten silindi.");
        } else {
            System.out.println("Sepet zaten boş.");
        }
    }
}
