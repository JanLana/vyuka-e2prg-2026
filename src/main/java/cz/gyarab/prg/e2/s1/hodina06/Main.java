package cz.gyarab.prg.e2.s1.hodina06;

public class Main {

    static void main() {
        Pejsek pejsek = new Pejsek();
        pejsek.jmeno = "Alik";
        pejsek.barvaVoditka = "cerna";

        System.out.println(pejsek.info());

        Zelva z = new Zelva();
        z.jmeno = "Matylda";

        System.out.println(z.info());
    }
}
