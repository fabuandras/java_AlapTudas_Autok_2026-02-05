import java.io.InputStream;
import java.util.*;

public class Program {

    private static List<Auto> autok = new ArrayList<>();

    public static void main(String[] args) {

        fajlBeolvas();

        f1_autoDB();
        f2_bmwDb();
        f3_bmwMaxArTulaj();
        f4_van2000utaniVW();
        f5_mindenAutoAra3Mfeletti();
//        f6_autoTipusokSzama();
//        f7_melyikTipusbolMennyi();
    }

    private static void fajlBeolvas() {
        InputStream is = Program.class.getClassLoader().getResourceAsStream("adatok.csv");

        try (Scanner sc = new Scanner(is)) {

            if (sc.hasNextLine()) sc.nextLine();

            while (sc.hasNextLine()) {
                String sor = sc.nextLine().trim();
                if (sor.isEmpty()) continue;

                String[] ad = sor.split(";");
                if (ad.length < 4) continue;

                autok.add(new Auto(
                        ad[0],
                        ad[1],
                        Integer.parseInt(ad[2]),
                        Integer.parseInt(ad[3])
                ));
            }
        }
    }

    private static void f1_autoDB() {
        System.out.println("1. feladat: \n\tAutók száma: " + autok.size());
    }

    private static void f2_bmwDb() {
        int db = 0;
        for (Auto a : autok) {
            if (a.getMarka().equalsIgnoreCase("BMW")) {
                db++;
            }
        }
        System.out.println("\n2. feladat: \n\tBMW-k száma: " + db);
    }

    private static void f3_bmwMaxArTulaj() {
        Auto maxBmw = null;

        for (int i = 0; i < autok.size(); i++) {
            Auto a = autok.get(i);

            if (a.getMarka().equalsIgnoreCase("BMW")) {
                if (maxBmw == null) {
                    maxBmw = a;
                } else if (a.getAr() > maxBmw.getAr()) {
                    maxBmw = a;
                }
            }
        }

        if (maxBmw == null) {
            System.out.println("\n3. feladat: \n\tNincs BMW az adatok között.");
        } else {
            System.out.println("\n3. feladat: \n\tLegdrágább BMW: " + maxBmw);
        }
    }

    private static void f4_van2000utaniVW() {
        boolean van = false;

        for (int i = 0; i < autok.size(); i++) {
            Auto a = autok.get(i);

            if (a.getMarka().equalsIgnoreCase("VW")
                    && a.getGyartEv() > 2000) {
                van = true;
                break;
            }
        }

        System.out.print("\n4. feladat: \n\tVan-e 2000 utáni VW?");

        if (van) {
            System.out.println(" - Igen");
        } else {
            System.out.println(" - Nem");
        }
    }

    private static void f5_mindenAutoAra3Mfeletti() {
        boolean mind = true;

        for (int i = 0; i < autok.size(); i++) {
            Auto a = autok.get(i);

            if (a.getAr() <= 3000000) {
                mind = false;
                break;
            }
        }

        System.out.print("\n5. feladat: \n\tMinden auto ara 3M felett van?");

        if (mind) {
            System.out.println(" - Igen");
        } else {
            System.out.println(" - Nem");
        }
    }

//    private static void f6_autoTipusokSzama() {
//        Set<String> markak = new HashSet<>();
//
//        for (Auto a : autok) {
//            markak.add(a.getMarka().toUpperCase());
//        }
//
//        System.out.println("6. feladat: Különböző autómárkák száma: "
//                + markak.size());
//    }
//
//    private static void f7_melyikTipusbolMennyi() {
//        Map<String, Integer> dbMap = new HashMap<>();
//
//        for (Auto a : autok) {
//            String marka = a.getMarka().toUpperCase();
//            dbMap.put(marka, dbMap.getOrDefault(marka, 0) + 1);
//        }
//
//        System.out.println("7. feladat: Márkánként darabszám:");
//        for (String m : dbMap.keySet()) {
//            System.out.println(" - " + m + ": " + dbMap.get(m) + " db");
//        }
//    }
}