import java.util.Scanner;

public class PalindromKontrolu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Bir kelime giriniz: ");
        String kelime = scanner.nextLine();

        String terskelime = new StringBuilder(kelime).reverse().toString();

        if (kelime.equalsIgnoreCase(terskelime)) {
            System.out.println(kelime + "bir palindromdur.");
        } else {
            System.out.println(kelime + "bir palindrom değildir.");
        }
        scanner.close();

    }
}