public class TekrarEdenHarfleriKaldir {
    public static void main(String[] args) {
        String kelime = "programming";
        StringBuilder sonuc = new StringBuilder();

        for (int i = 0; i < kelime.length(); i++) {
            String karakter = String.valueOf(kelime.charAt(i));
            if (sonuc.indexOf(karakter) == -1) { // Karakter daha önce eklenmemişse
                sonuc.append(karakter);
            }
        }

        System.out.println("Orijinal Kelime: " + kelime);
        System.out.println("Tekrarsız Kelime: " + sonuc.toString());
    }
}