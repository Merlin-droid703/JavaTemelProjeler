import java.util.Arrays;
import java.util.Scanner;

public class AnagramKontrolu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Birinci kelimeyi giriniz: ");
        String kelime1 = scanner.nextLine().toLowerCase();

        System.out.print("İkinci kelimeyi giriniz: ");
        String kelime2 = scanner.nextLine().toLowerCase();

        if (kelime1.length() != kelime2.length()) {
            System.out.println("Kelimeler anagram değildir.");
        } else {
            char[] dizi1 = kelime1.toCharArray();
            char[] dizi2 = kelime2.toCharArray();

            Arrays.sort(dizi1);
            Arrays.sort(dizi2);

            if (Arrays.equals(dizi1, dizi2)) {
                System.out.println("Kelimeler anagramdır.");
            } else {
                System.out.println("Kelimeler anagram değildir.");
            }
        }
        scanner.close();
    }
}