import java.util.Scanner; // HATA 1: Noktalı virgül eklendi.

public class HesapMakinesi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Birinci sayıyı giriniz: ");
        double sayi1 = scanner.nextDouble();

        System.out.print("İkinci sayıyı giriniz: ");
        double sayi2 = scanner.nextDouble();

        System.out.println("Toplama: " + (sayi1 + sayi2));
        System.out.println("Çıkarma: " + (sayi1 - sayi2));
        System.out.println("Çarpma: " + (sayi1 * sayi2));

        if (sayi2 != 0) {
            System.out.println("Bölme: " + (sayi1 / sayi2));
        } else {
            System.out.println("Bölme işlemi için ikinci sayı 0 olamaz.");
        }

        scanner.close();
    }
}