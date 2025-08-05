public class KelimeleriTerstenYazdir {
    public static void main(String[] args) {
        String cumle = "Java programlama dili çok güçlüdür";
        String[] kelimeler = cumle.split("\\s+");

        System.out.println("Cümlenin tersi:");
        for (int i = kelimeler.length - 1; i >= 0; i--) {
            System.out.print(kelimeler[i] + " ");
        }
        System.out.println();
    }
}