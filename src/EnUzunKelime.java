public class EnUzunKelime {
    public static void main(String[] args) {
        String cumle = "Bu cümledeki en uzun kelimeyi bulalım";
        String[] kelimeler = cumle.split("\\s+");
        String enUzunKelime = "";

        for (String kelime : kelimeler) {
            if (kelime.length() > enUzunKelime.length()) {
                enUzunKelime = kelime;
            }
        }

        System.out.println("En uzun kelime: " + enUzunKelime);
    }
}