package cz.gyarab.prg.e2.s2.hodina03;

public class Sachy {
    static void main() {
        Strelec[] strelci = new Strelec[2];

        strelci[0] = new Strelec();
        strelci[0].rada = 1;
        strelci[0].sloupec = 'c';

        strelci[1] = new Strelec();
        strelci[1].rada = 1;
        strelci[1].sloupec = 'f';

        Kun[] kone = new Kun[2];
        kone[0] = new Kun(1, 'b');
        kone[0] = new Kun(1, 'g');


        for (int q = 0; q < 2; q++) {
            System.out.println(strelci[q].toString());
        }
    }
}
