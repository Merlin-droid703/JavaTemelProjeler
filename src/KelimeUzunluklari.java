public class KelimeUzunluklari {
    public static void main(String[] args) {
        String cumle = "Her kelimenin uzunluğu hesaplanacak";
        String[] kelimeler = cumle.split("\\s+");

        for (String kelime : kelimeler) {
            System.out.println(kelime + ": " + kelime.length());
        }
    }
}