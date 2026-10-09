package cz.gyarab.prg.e2.s1.hodina03;

public class Sachy {
    static void main() {
        Vez[] veze = new Vez[2];

        veze[0] = new Vez();
        veze[1] = new Vez();

        veze[0].rada = 1;
        veze[0].sloupec = 'a';

        veze[1].rada = 1;
        veze[1].sloupec = 'h';

        Kun[] kone = new Kun[2];
        kone[0] = new Kun(1, 'b');
        kone[1] = new Kun(1, 'g');

        Kun[] kone2 = { new Kun(1, 'b'), new Kun(1, 'g'), };


        for (int i = 0; i < 2; i++) {
            System.out.println(veze[i]);
        }

    }
}
