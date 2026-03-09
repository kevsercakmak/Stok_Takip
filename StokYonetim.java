
import java.util.ArrayList;

public class StokYonetim {
    private final ArrayList<Urun>UrunListesi=new ArrayList<>();

    public void urunEkle(Urun urun){
        try{
            UrunListesi.add(urun);
            System.out.println(urun.getAd()+ " stoğa eklendi.");
        } catch (IllegalArgumentException e) {
            System.out.println("Hata: Ürün eklenemedi. " + e.getMessage());
        }
    }
    public void urunleriListele(){
        if (UrunListesi.isEmpty()) {
            System.out.println("Stokta ürün yok.");
        } else {
            System.out.println("\n--- Stoktaki Ürünler ---");
            for (Urun u : UrunListesi) {
                System.out.println(u); 
            }
        }
    }

    public Urun urunAra(String isim){
        for (Urun u : UrunListesi) {
            if (u.getAd().equalsIgnoreCase(isim)) {
                return u;
            }
        }
        return null;
    }

    public void urunSil(String isim){
        Urun urun = urunAra(isim);
        if (urun != null) {
            UrunListesi.remove(urun);
            System.out.println(isim + " stoktan silindi.");
        } else {
            System.out.println(" Ürün bulunamadı.");
        }
    }

    public void stokGuncelle(String isim,int yeniStok){
        Urun urun = urunAra(isim);
        if (urun != null) {
            try {
                urun.setStokMiktar(yeniStok);
                System.out.println(isim + " ürününün stok miktarı güncellendi: Yeni stok: " + yeniStok);
            } catch (IllegalArgumentException e) {
                System.out.println("Hata: Stok güncellenemedi. " + e.getMessage());
            }
        } else {
            System.out.println(" Ürün bulunamadı.");
        }
    }

    public void fiyatGuncelle(String isim,double yeniFiyat){
        Urun urun = urunAra(isim);
        if (urun != null) {
            try {
                urun.setFiyat(yeniFiyat);
                System.out.println(isim + " ürününün yeni fiyatı: " + yeniFiyat + " ₺");
            } catch (IllegalArgumentException e) {
                System.out.println("Hata: Fiyat güncellenemedi. " + e.getMessage());
            }
        } else {
            System.out.println(" Ürün bulunamadı.");
        }
    }
}
