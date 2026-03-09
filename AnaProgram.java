import java.util.Scanner;

public class AnaProgram {
    public static void main(String[]args){
        try (Scanner girdi = new Scanner(System.in)) {
            String dogruKullanici = "admin";
            String dogruSifre = "1234"; 

            System.out.println("=== Market Stok Takip Sistemi Girişi ===");
            System.out.print("Kullanıcı Adı: ");
            String kAd = girdi.nextLine();
            System.out.print("Şifre: ");
            String sifre = girdi.nextLine();

            if (!kAd.equals(dogruKullanici) || !sifre.equals(dogruSifre)) {
                System.out.println("Hatalı kullanıcı adı veya şifre! Program sonlandırılıyor.");
                girdi.close();
                return; 
            }
            System.out.println("\nGiriş başarılı!");

            StokYonetim stok = new StokYonetim();
            Sepet sepet = new Sepet(); 
            int secim;

            do { 
                System.out.println("\n=== Ana Menü ===");
                System.out.println( "1 - Gıda Ürünü Ekle");
                System.out.println("2 - Temizlik Ürünü Ekle");
                System.out.println("3 - Kozmetik Ürünü Ekle");
                System.out.println("4 - Teknoloji Ürünü Ekle");
                System.out.println("5 - Kırtasiye Ürünü Ekle");
                System.out.println("6 - Petshop Ürünü Ekle");
                System.out.println("7 - Ürünleri Listele");
                System.out.println("8 - Ürünü Stoktan Sil");
                System.out.println("9 - Fiyat Güncelle");
                System.out.println("10 - Stok Güncelle ");
                System.out.println("11 - Sepete Ürün Ekle");
                System.out.println("12 - Sepet İşlemleri");
                System.out.println("0 - Çıkış");
                System.out.print("Seçiminiz: ");
                
                if (girdi.hasNextInt()) {
                    secim = girdi.nextInt();
                    girdi.nextLine();
                } else {
                    System.out.println("Geçersiz giriş. Lütfen bir sayı giriniz.");
                    girdi.nextLine(); 
                    secim = -1; 
                    continue;
                }

                try {
                    switch (secim) {
                        case 1 ->{
                            System.out.print("Ürün adı: ");
                            String adGida = girdi.nextLine();
                            System.out.print("Fiyat: ");
                            double fiyatGida = girdi.nextDouble();
                            System.out.print("Stok miktarı: ");
                            int stokGida = girdi.nextInt();
                            girdi.nextLine();
                            System.out.print("Ölçü birimi (adet/kg): ");
                            String olcuGida = girdi.nextLine();
                            System.out.print("Son kullanma tarihi (GG/AA/YYYY): ");
                            String skt = girdi.nextLine();
                            stok.urunEkle(new GidaUrunu(adGida, fiyatGida, stokGida, olcuGida, skt));
                        }

                        case 2 ->{
                            System.out.print("Ürün adı: ");
                            String adTemizlik = girdi.nextLine();
                            System.out.print("Fiyat: ");
                            double fiyatTemizlik = girdi.nextDouble();
                            System.out.print("Stok miktarı: ");
                            int stokTemizlik = girdi.nextInt();
                            girdi.nextLine();
                            System.out.print("Ölçü birimi (adet/lt): ");
                            String olcuTemizlik = girdi.nextLine();
                            System.out.print("Kullanım alanı: ");
                            String alan = girdi.nextLine();
                            stok.urunEkle(new TemizlikUrunu(adTemizlik, fiyatTemizlik, stokTemizlik, olcuTemizlik, alan));
                        }

                        case 3 ->{
                            System.out.print("Ürün adı: ");
                            String adKozmetik=girdi.nextLine();
                            System.out.print("Fiyat: ");
                            double f=girdi.nextDouble();
                            System.out.print("Stok miktarı: ");
                            int s=girdi.nextInt();
                            girdi.nextLine();
                            System.out.print("Ölçü birimi (adet/ml): ");
                            String olcuKozmetik = girdi.nextLine();

                            System.out.println("Cilt tipi seçiniz:");
                            System.out.println("1 - Kuru");
                            System.out.println("2 - Yağlı");
                            System.out.println("3 - Karma");
                            System.out.print("Seçiminiz: ");
                            int tipSecim=girdi.nextInt();
                            girdi.nextLine();

                            String ciltTipi;
                            switch(tipSecim){
                                case 1 -> ciltTipi="Kuru";
                                case 2 -> ciltTipi="Yağlı";
                                case 3 -> ciltTipi="Karma";
                                default -> ciltTipi="Bilinmiyor";
                            }
                            stok.urunEkle(new KozmetikUrun(adKozmetik, f, s,  ciltTipi,olcuKozmetik));
                        }

                        case 4 ->{
                            System.out.print("Ürün adı: ");
                            String adTek=girdi.nextLine();
                            System.out.print("Fiyat: ");
                            double f=girdi.nextDouble();
                            System.out.print("Stok miktarı: ");
                            int s=girdi.nextInt();
                            girdi.nextLine();
                            System.out.print("Ölçü birimi (adet): ");
                            String olcuTek = girdi.nextLine();
                            System.out.print("Garanti süresi (ay): ");
                            int g=girdi.nextInt();
                            girdi.nextLine();
                            stok.urunEkle(new TeknolojikUrun(adTek, f, s, g, olcuTek));
                        }
                        case 5 ->{
                            System.out.print("Ürün adı: " );
                            String adKirt=girdi.nextLine();
                            System.out.print("Fiyat: ");
                            double f=girdi.nextDouble();
                            System.out.print("Stok miktarı: ");
                            int s=girdi.nextInt();
                            girdi.nextLine();
                            System.out.print("Ölçü birimi (adet/kutu): ");
                            String olcuKirt = girdi.nextLine();
                            System.out.print("Malzeme türü: ");
                            String m=girdi.nextLine();
                            stok.urunEkle(new KirtasiyeUrunu(adKirt, f, s, olcuKirt, m));
                        }
                        
                        case 6 -> { 
                            System.out.print("Ürün adı: ");
                            String adPet = girdi.nextLine();
                            System.out.print("Fiyat: ");
                            double f = girdi.nextDouble();
                            System.out.print("Stok miktarı: ");
                            int s = girdi.nextInt();
                            girdi.nextLine();
                            System.out.print("Ölçü birimi (adet/kg): ");
                            String olcuPet = girdi.nextLine();
                            System.out.print("Evcil hayvan türü: ");
                            String tur = girdi.nextLine();
                            stok.urunEkle(new PetShopUrunu(adPet, f, s, olcuPet, tur));
                        }

                        case 7 -> stok.urunleriListele();

                        case 8 -> {
                            System.out.print("Stoktan silinecek ürün adı: ");
                            stok.urunSil(girdi.nextLine());
                        }
                        case 9 ->{
                            System.out.print("Fiyatı güncellenecek ürün adı: " );
                            String ad=girdi.nextLine();
                            System.out.print("Yeni fiyat: ");
                            stok.fiyatGuncelle(ad, girdi.nextDouble());
                            girdi.nextLine();
                        }
                        case 10 ->{
                            System.out.print("Stoğu güncellenecek ürün adı: ");
                            String ad=girdi.nextLine();
                            System.out.print("Yeni stok miktarı: ");
                            stok.stokGuncelle(ad, girdi.nextInt());
                            girdi.nextLine();
                        }
                        
                        case 11 -> { 
                            System.out.print("Sepete eklenecek ürün adı: ");
                            String ad = girdi.nextLine();
                            Urun urun = stok.urunAra(ad);
                            if (urun != null) {
                                System.out.println("Kaç "+urun.getOlcuBirimi()+ " eklemek istersiniz ?");
                                int miktar=girdi.nextInt();
                                girdi.nextLine();
                                sepet.urunEkle(urun,miktar);
                            } else {
                                System.out.println("Ürün stokta bulunamadı.");
                            }
                        }

                        case 12 -> { 
                            sepet.sepetiListele();
                            System.out.println("\n=== Sepet İşlemleri ===");
                            System.out.println("1 - Ödeme Yap");
                            System.out.println("2 - Sepeti Boşalt");
                            System.out.println("3 - Son Eklenen Ürünü Sil");
                            System.out.print("Seçiminiz: ");
                            int sepetSecim = girdi.nextInt();
                            girdi.nextLine();

                            switch (sepetSecim) {
                                case 1 -> { 
                                    System.out.println("Ödeme Yöntemi Seçiniz:");
                                    System.out.println("1 - Kart");
                                    System.out.println("2 - Nakit");
                                    System.out.println("3 - Veresiye");
                                    System.out.print("Seçiminiz: ");
                                    int odemeSecim = girdi.nextInt();
                                    girdi.nextLine();
                                    
                                    String odemeYontemi = switch (odemeSecim) {
                                        case 1 -> "Kart";
                                        case 2 -> "Nakit";
                                        case 3 -> "Veresiye";
                                        default -> "Bilinmeyen/Nakit";
                                    };
                                    sepet.odemeYap(odemeYontemi); 
                                }
                                case 2 -> sepet.sepetiBosalt();
                                case 3 -> sepet.sonUrunuSil(); 
                                default -> System.out.println("Geçersiz sepet işlemi.");
                            }
                        }
                        
                        case 0 -> System.out.println("Çıkış yapılıyor...");
                        default ->  System.out.println("Geçersiz seçim!");
                    }
                } catch (Exception e) {
                    System.out.println("İşlem sırasında bir hata oluştu: " + e.getMessage());
                    if(girdi.hasNextLine()) {
                        girdi.nextLine(); 
                    }
                }
            }while(secim !=0);
            girdi.close();
        }
    }
}