package cz.gyarab.prg.e2.s2.hodina11;

public class Main {
    static void main() {
        Auto[] garaz = {
                new Auto("Skoda 105", 105, 11),
                new Auto("Favorit", 120, 9.5),
                new Auto("Aston Martin DB5", 233, 21),
                new Auto("Megan", 140, 5.9),
                new Auto("Scenic", 130, 7.5),
        };

        System.out.println("Pred:");
        vypis(garaz);

        for (int i = 0; i < garaz.length - 1; i++) {
            int x = najdiPoziciNejmensihoPodleJmena(garaz, i);
            prohod(garaz, i, x);
        }

        //System.out.println("Nejmensi je na pozici " + x + " = " + garaz[x]);

        System.out.println("Po:");
        vypis(garaz);

    }

    private static int najdiPoziciNejmensihoPodleJmena(Auto[] garaz, int zacniZ) {
        int poziceNejmensiho = zacniZ;
        for (int i = zacniZ; i < garaz.length; i++) {
            if (garaz[i].jmeno.compareTo(garaz[poziceNejmensiho].jmeno) < 0) {
                poziceNejmensiho = i;
            }
        }
        return poziceNejmensiho;
    }

    private static void prohod(Auto[] garaz, int x, int y) {
        System.out.println("prohazuju " + x + " <-> " + y);
        Auto c = garaz[x];
        garaz[x] = garaz[y];
        garaz[y] = c;
    }


    private static void vypis(Auto[] garaz) {
        /*for (int i = 0; i < garaz.length; i++) {
            System.out.println(garaz[i]);
        }*/
        for(Auto jednoAuto : garaz) {
            System.out.println(jednoAuto);
        }
    }
}
