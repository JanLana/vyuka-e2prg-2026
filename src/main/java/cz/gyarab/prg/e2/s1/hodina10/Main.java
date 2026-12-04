package cz.gyarab.prg.e2.s1.hodina10;

public class Main {
    static void main() {
        Clovek[] arr = {
                new Clovek("jan", "lana", 50),
                new Clovek("eva", "prvni", 29),
                new Clovek("adam", "prvni", 30),
                new Clovek("Kain", "druhy", 5),
                new Clovek("Abel", "druhy", 2),
        };
        //Zamestnanec z = new Zamestnanec("pepa", "zdepa", 19, 21000);

        System.out.println("Vstup:");
        vypis(arr);

        boolean potrebovalJsemProhazovat = true;

        while(potrebovalJsemProhazovat == true) {
            potrebovalJsemProhazovat = false;
            for (int i = 0; i < arr.length - 1; i++) {
                if (arr[i].vek > arr[i + 1].vek) {
                    prohod(arr, i, i + 1);
                    potrebovalJsemProhazovat = true;
                }
            }
        }


        System.out.println("\nPo prohazovani:");
        //prohod(arr, 0, 2);
        vypis(arr);
    }

    private static void vypis(Clovek[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    private static void prohod(Clovek[] arr, int x, int y) {
        Clovek tmp;

        tmp = arr[x];
        arr[x] = arr[y];
        arr[y] = tmp;
    }
}