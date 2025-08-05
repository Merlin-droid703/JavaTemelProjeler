import java.util.Scanner;

public class SesliSessizSayaci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Bir kelime giriniz: ");
        String kelime = scanner.nextLine().toLowerCase();

        int sesliSayisi = 0;
        int sessizSayisi = 0;

        for (int i = 0; i < kelime.length(); i++) {
            char harf = kelime.charAt(i);
            if (Character.isLetter(harf)) {
                if (harf == 'a' || harf == 'e' || harf == 'ı' || harf == 'i' ||
                        harf == 'o' || harf == 'ö' || harf == 'u' || harf == 'ü') {
                    sesliSayisi++;
                } else {
                    sessizSayisi++;
                }
            }
        }
        System.out.println("Kelime: " + kelime);
        System.out.println("Sesli Harf Sayısı: " + sesliSayisi);
        System.out.println("Sessiz Harf Sayısı: " + sessizSayisi);
        scanner.close();
    }
}