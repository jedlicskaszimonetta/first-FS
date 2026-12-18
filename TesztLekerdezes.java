public class TesztLekerdezes {
    public static void main(String[] args) {
        TermekRepository tarolo = new TermekRepository();

        try {
            var termekek = tarolo.osszesTermek();
            System.out.println("Lekért termékek száma: " + termekek.size());
            for (Termek termek : termekek) {
                System.out.println(termek.getId() + " | " + termek.getCikkszam() + " | " + termek.getNev() + " | " + termek.getAr() + " Ft");
            }
        } catch (Exception hiba) {
            System.err.println("Adatbázis hiba: " + hiba.getMessage());
            hiba.printStackTrace();
        }
    }
}
