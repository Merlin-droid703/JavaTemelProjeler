import java.util.Scanner;

public class KelimeSayaci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Cümleyi giriniz: ");
        String cumle = scanner.nextLine().toLowerCase();

        System.out.print("Aranacak kelimeyi giriniz: ");
        String arananKelime = scanner.nextLine().toLowerCase();

        int sayac = 0;
        String[] kelimeler = cumle.split("\\s+"); // Boşluklara göre ayır

        for (String kelime : kelimeler) {
            if (kelime.equals(arananKelime)) {
                sayac++;
            }
        }

        System.out.println("'" + arananKelime + "' kelimesi cümlede " + sayac + " kez geçiyor.");
        scanner.close();
    }
}
