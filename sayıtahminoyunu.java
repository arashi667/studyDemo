import java.util.Random;
import java.util.Scanner;

/**
 * Study Point - Git & GitHub Eğitimi
 * SAYI TAHMİN OYUNU
 * * Bu program, görseldeki isterlere göre Java dilinde yazılmıştır.
 */
public class sayıtahminoyunu {

    public static void main(String[] args) {

        // --- Gerekli Nesnelerin Oluşturulması ---
        
        // KAZANIM: Kullanıcı girişi (Scanner)
        // Kullanıcıdan veri almak için Scanner nesnesi oluşturulur.
        Scanner scanner = new Scanner(System.in);
        
        // Bilgisayarın rastgele sayı üretmesi için Random nesnesi oluşturulur.
        Random random = new Random();

        
        // --- Oyun Değişkenlerinin Hazırlanması ---

        // AMAÇ: Bilgisayar 1-100 arasında rastgele bir sayı tutar.
        // nextInt(100) metodu 0-99 arası sayı üretir. +1 ekleyerek 1-100 aralığını elde ederiz.
        int rastgeleSayi = random.nextInt(100) + 1;
        
        // Kullanıcının tahminini tutacak değişken.
        // Döngüye ilk girişte yanlış bir değer olması için 0 olarak başlatabiliriz.
        int tahmin = 0; 
        
        // BEKLENEN ÇIKTI: Kaç denemede bildiğini söylemek için deneme sayacı.
        int denemeSayisi = 0;

        
        // --- Oyunun Başlangıcı ---
        
        System.out.println("SAYI TAHMİN OYUNU'NA HOŞ GELDİNİZ!");
        System.out.println("1 ile 100 arasında (100 dahil) bir sayı tuttum.");
        System.out.println("----------------------------------------------");

        
        // --- Oyun Döngüsü ---

        // KAZANIM: Döngü (while)
        // Kullanıcının tahmini, bilgisayarın tuttuğu sayıya eşit olmadığı sürece
        // bu döngü çalışmaya devam edecektir.
        while (tahmin != rastgeleSayi) {
            
            // AMAÇ: Kullanıcı tahmin eder.
            System.out.print("Lütfen tahmininizi girin: ");
            tahmin = scanner.nextInt();
            
            // Her tahminde sayaç artırılır.
            denemeSayisi++;

            // KAZANIM: Koşul (if-else)
            // Karar yapısı ile tahmin kontrol edilir.
            if (tahmin < rastgeleSayi) {
                System.out.println("Daha BÜYÜK bir sayı girmelisiniz.");
            } else if (tahmin > rastgeleSayi) {
                System.out.println("Daha KÜÇÜK bir sayı girmelisiniz.");
            } else {
                // BEKLENEN ÇIKTI: Tahmin doğruysa, kaç denemede bildiğini söyler.
                System.out.println("\n*** TEBRİKLER! DOĞRU BİLDİNİZ! ***");
                System.out.println("Tuttuğum sayı " + rastgeleSayi + " idi.");
                System.out.println(denemeSayisi + " denemede buldunuz.");
            }
        }
        
        // Scanner nesnesini kapatarak kaynakları serbest bırakıyoruz.
        scanner.close();
    }
}
