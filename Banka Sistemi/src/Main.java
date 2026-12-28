import java.util.Scanner;
import java.util.ArrayList;

// Grupların ilki
// Enes ve Alaz beraber yaptık

public class Main {
    public static void main(String[] args) {
        ArrayList<BankaAccount> hesaplar = new ArrayList<>();
        ArrayList<String> gecmis = new ArrayList<>();

        Scanner giris = new Scanner(System.in);
        int secim = 8;

        while (secim != 0) { // secimleri anlayacak ifleri sürekli sorsun diye while var
            System.out.println("\n======= BANKA SİSTEMİ =========");
            System.out.println("1 - Hesap Oluştur");
            System.out.println("2 - Hesapları Listele");
            System.out.println("3 - Para Yatır");
            System.out.println("4 - Para Çek");
            System.out.println("5 - Para Transferi");
            System.out.println("6 - Hesap Ara");
            System.out.println("7 - İşlem Geçmişi");
            System.out.println("0 - Çıkış");
            System.out.print("Seçiminiz: "); //klasik çıktı
            secim = giris.nextInt();
            giris.nextLine(); // secimi input gibi alıyoruz

            if (secim == 1) { //hesap ekleme
                System.out.print("Ad ve Soyad: ");
                String adSoyad2 = giris.nextLine();

                System.out.print("Hesap No: ");
                int hesap_no2 = giris.nextInt();

                System.out.print("Başlangıç Bakiyeniz: ");
                double bakiye2 = giris.nextDouble();
                giris.nextLine();

                boolean varMi = false;
                for (int i = 0; i < hesaplar.size(); i++) {
                    if (hesaplar.get(i).hesap_no == hesap_no2) {
                        varMi = true;
                        break;
                    }
                }

                if (varMi) {
                    System.out.println("Bu hesap numarası kullanılıyor! Değiştirin ve tekrar deneyin!");
                } else if (bakiye2 <= 0) {
                    System.out.println("Başlangıç bakiyesi 0 veya daha düşük olamaz!");
                } else {
                    hesaplar.add(new BankaAccount(adSoyad2, hesap_no2, bakiye2, true));
                    System.out.println("Hesap başarıyla oluşturuldu.");
                }
            } else if (secim == 2) { //hesap listeleme
                if (hesaplar.size() == 0) {
                    System.out.println("Sistemde kayitli hesap yok.");
                } else {
                    for (int sira = 0; sira < hesaplar.size(); sira++) {
                        BankaAccount h = hesaplar.get(sira);
                        System.out.println(h.hesap_no + " | " + h.adSoyad + " | " + h.bakiye + " TL | " + (h.aktiflik ? "Aktif" : "Pasif"));
                    }
                }
            } else if (secim == 3) { //para yatırma
                System.out.print("Hesap Numarasi girin: ");
                int hesap_no = giris.nextInt();
                giris.nextLine();

                BankaAccount bulunan = null; // bu null ları ilk başta yapamadık sonra baktık ki böyle bir yöntem varmış kalanlarında özellikle çok kullandık boş mu boşsa için çok kısaltıyor be basit bir şey diye ekledik
                for (int sira = 0; sira < hesaplar.size(); sira++) {
                    if (hesaplar.get(sira).hesap_no == hesap_no) {
                        bulunan = hesaplar.get(sira);
                        break;
                    }
                }

                if (bulunan == null) {
                    System.out.println("Hesap bulunamadi!");
                } else if (bulunan.aktiflik == false) {
                    System.out.println("Hesap aktif degil!");
                } else {
                    System.out.print("Yatirilacak Tutar: ");
                    double tutar = giris.nextDouble();
                    giris.nextLine();

                    if (tutar <= 0) {
                        System.out.println("Tutar sifirdan buyuk olmali!");
                    } else {
                        bulunan.bakiye = bulunan.bakiye + tutar;
                        System.out.println("Para yatirma basarili. Yeni Bakiye: " + bulunan.bakiye + " TL");

                        String kayit = "Para Yatirma | Hesap: " + bulunan.hesap_no + " | Tutar: " + tutar + " TL | Yeni Bakiye: " + bulunan.bakiye + " TL";
                        gecmis.add(kayit);
                    }
                }
            } else if (secim == 4) { // para çekme
                System.out.print("Hesap Numarasi girin: ");
                int no = giris.nextInt();
                giris.nextLine();

                BankaAccount hesap = null;
                for (int i = 0; i < hesaplar.size(); i++) {
                    if (hesaplar.get(i).hesap_no == no) {
                        hesap = hesaplar.get(i);
                        break;
                    }
                }

                if (hesap == null) {
                    System.out.println("Hesap bulunamadi!");
                } else if (!hesap.aktiflik) {
                    System.out.println("Hesap aktif degil!");
                } else {
                    System.out.print("Cekilecek tutar: ");
                    double istenen = giris.nextDouble();
                    giris.nextLine();

                    if (istenen <= 0) {
                        System.out.println("0 veya alti cekilmez!");
                    } else if (istenen > hesap.bakiye) {
                        System.out.println("Bakiye yetersiz!");
                    } else {
                        hesap.bakiye -= istenen;
                        System.out.println(istenen + " kadar para basariyla cekildi.\nKalan para: " + hesap.bakiye);
                        gecmis.add("Para Cekme | Hesap: " + hesap.hesap_no + " | Tutar: " + istenen + " TL | Yeni Bakiye: " + hesap.bakiye + " TL");
                    }}
            } else if (secim == 5) { //para tranferi
                System.out.print("Gonderen Hesap No: ");
                int paragonderenNo = giris.nextInt(); //değişken isimleri çok uzun oldu ama karışmasın diye çok değişken var çünkü

                System.out.print("Alan Hesap No: ");
                int paraalanNo = giris.nextInt();

                System.out.print("Gonderilecek Miktar: ");
                double gonderilenMiktar = giris.nextDouble();
                giris.nextLine();

                BankaAccount gonderen = null;
                BankaAccount alici = null;

                for (int i = 0; i < hesaplar.size(); i++) { // burada listeden hangisi olduğunu buluyoruz. AI başka şekilde garip kodlar yazdı ben gittim forla yaptım onu nalamaıdm zaten
                    if (hesaplar.get(i).hesap_no == paragonderenNo) {
                        gonderen = hesaplar.get(i);
                    } // buralarda da hesapları eşleştrirnce değişkenlere atıyoruz hangisi olduğunu bulalım diye
                    if (hesaplar.get(i).hesap_no == paraalanNo) {
                        alici = hesaplar.get(i);
                    }
                }

                if (gonderen == null || alici == null) {
                    System.out.println("Gonderen veya alan hesap bulunamadi!");
                } else if (paragonderenNo == paraalanNo) {
                    System.out.println("Ayni hesaba transfer yapilamaz!");
                } else if (!gonderen.aktiflik || !alici.aktiflik) {
                    System.out.println("Hesaplardan biri aktif degil!");
                } else if (gonderilenMiktar <= 0) {
                    System.out.println("Miktar 0 veya alti olamaz!");
                } else if (gonderen.bakiye < gonderilenMiktar) {
                    System.out.println("Bakiye yetersiz!");
                } else {
                    gonderen.bakiye = gonderen.bakiye - gonderilenMiktar;
                    alici.bakiye = alici.bakiye + gonderilenMiktar;

                    System.out.println("Transfer basarili!");
                    System.out.println("Gonderen (" + gonderen.hesap_no + ") Yeni Bakiye: " + gonderen.bakiye + " TL");
                    System.out.println("Alan (" + alici.hesap_no + ") Yeni Bakiye: " + alici.bakiye + " TL");

                    gecmis.add("Transfer | " + gonderen.hesap_no + " -> " + alici.hesap_no + " | Tutar: " + gonderilenMiktar + " TL");
                }
            } else if (secim == 6) { //hesap ara
                System.out.print("Aranacak Hesap Numarasi: ");
                int hesap_no = giris.nextInt();
                giris.nextLine();

                BankaAccount bulunan = null;
                for (int sira = 0; sira < hesaplar.size(); sira++) {
                    if (hesaplar.get(sira).hesap_no == hesap_no) {
                        bulunan = hesaplar.get(sira);
                    }
                }

                if (bulunan == null) {
                    System.out.println("Boyle bir hesap bulunamadi.");
                } else {
                    System.out.println("Hesap No: " + bulunan.hesap_no);
                    System.out.println("Ad Soyad: " + bulunan.adSoyad);
                    System.out.println("Bakiye: " + bulunan.bakiye + " TL");
                    System.out.println("Durum: " + (bulunan.aktiflik ? "Aktif" : "Pasif"));

                }
            } else if (secim == 7) { //geçmiş --> zaten önceden her kod sonu kaydediyorduk sadece yazdırdık.
                if (gecmis.size() == 0) { // detay olarak da geçmiş yoksa uyarı verecek
                    System.out.println("Henuz hic islem yapilmadi.");
                } else {
                    for (int sira = 0; sira < gecmis.size(); sira++) {
                        System.out.println(gecmis.get(sira));
                    }
                }
            } else if (secim == 0) {
                System.out.println("Çıkış yapılıyor...");
            } else {
                System.out.println("Geçersiz seçim!");
            }
        }
    }
}
