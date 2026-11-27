package cz.gyarab.prg.e2.s2.hodina10;

public class Main {
    static void main() {
        Auto[] garaz = {
                new Auto("Aston Martin DB5", 233, 21),
                new Auto("Skoda 105", 105, 11),
                new Auto("Favorit", 120, 9.5),
                new Auto("Megan", 140, 5.9),
                new Auto("Scenic", 130, 7.5),
        };

        System.out.println("Pred prohozenim:");
        vypis(garaz);

        boolean potrebovalJsemNecoProhodit = true;

        while (potrebovalJsemNecoProhodit) {
            System.out.println("Dalsi Cyklus ...");
            potrebovalJsemNecoProhodit = false;

            for (int i = 0; i < garaz.length -1; i++) {
                Auto a = garaz[i];
                Auto b = garaz[i+1];

                if (a.spotrebaNa100 > b.spotrebaNa100) {
                    prohod(garaz, i, i+1);
                    potrebovalJsemNecoProhodit = true;
                }
            }
        }

        // prohod garaz[0] <-> garaz[1]
        System.out.println("\nPo prohozeni:");

        vypis(garaz);
    }

    private static void prohod(Auto[] garaz, int x, int y) {
        System.out.println("prohazuju " + x + " <-> " + y);
        Auto c = garaz[x];
        garaz[x] = garaz[y];
        garaz[y] = c;
    }


    private static void vypis(Auto[] garaz) {
        for (int i = 0; i < garaz.length; i++) {
            System.out.println(garaz[i]);
        }
    }
}
