package cz.gyarab.prg.e2.s2.hodina06;

public class Zverinec {
    static void main() {
        Pejsek z = new Pejsek();
        z.jmeno = "Alik";
        System.out.println(z.info());

        Fenix f = new Fenix();
        f.jmeno = "Fox";
        System.out.println(f.info());
    }
}
