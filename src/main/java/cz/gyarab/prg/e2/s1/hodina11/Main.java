package cz.gyarab.prg.e2.s1.hodina11;

import cz.gyarab.prg.e2.s1.hodina10.Clovek;

public class Main {
    static void main() {
        Auto[] garaz = {
                new Auto("Aston Martin DB5", 233, 21),
                new Auto("Skoda 105", 105, 11),
                new Auto("Favorit", 120, 9.5),
                new Auto("Megan", 140, 5.9),
                new Auto("Scenic", 130, 7.5),
        };

        System.out.println("Pred:");
        vypisAuta(garaz);

        for (int i = 0; i < garaz.length-1; i++) {
            int indexNejmesiho = najdiNejmensiho(garaz, i);
            prohod(garaz, i, indexNejmesiho);
        }


        System.out.println("Po:");
        vypisAuta(garaz);
    }

    static int najdiNejmensiho(Auto[] garaz, int kdeZacit) {
        int poziceNejmensiho = kdeZacit;

        for (int i = kdeZacit+1; i < garaz.length; i++) {
            Auto nejmensiAutoZatim = garaz[poziceNejmensiho];
            Auto kandidatNaNejmensioh = garaz[i];

            if (kandidatNaNejmensioh.maximalniRychlost < nejmensiAutoZatim.maximalniRychlost) {
                poziceNejmensiho = i;
            }
        }

        return poziceNejmensiho;

        /*
        for (int i = kdeZacit+1; i < garaz.length; i++) {
            if (garaz[i].maximalniRychlost < garaz[kdeZacit].maximalniRychlost) {
                kdeZacit = i;
            }
        }
        return kdeZacit;
         */
    }


    private static void prohod(Auto[] arr, int x, int y) {
        Auto tmp;

        tmp = arr[x];
        arr[x] = arr[y];
        arr[y] = tmp;
    }

    private static void vypisAuta(Auto[] garaz) {
        for (Auto jednoAuto : garaz) {
            System.out.println(jednoAuto);
        }
          /*
        for (int i = 0; i < garaz.length; i++) {
            System.out.println(garaz[i]);
        }
         */
    }
}
