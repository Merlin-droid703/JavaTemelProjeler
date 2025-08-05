public class IlkHarfleriBuyut {
    public static void main(String[] args) {
        String cumle = "her kelimenin ilk harfi büyük olacak.";
        String[] kelimeler = cumle.split("\\s+");
        StringBuilder sonuc = new StringBuilder();

        for (String kelime : kelimeler) {
            sonuc.append(Character.toUpperCase(kelime.charAt(0)))
                    .append(kelime.substring(1))
                    .append(" ");
        }

        System.out.println(sonuc.toString().trim());
    }
}