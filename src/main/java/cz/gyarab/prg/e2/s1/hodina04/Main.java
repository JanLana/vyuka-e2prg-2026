package cz.gyarab.prg.e2.s1.hodina04;

public class Main {
    static void main() {
        Kniha a = new Kniha("Temno", "Jirasek", 300);
        Kniha b = new Kniha("R.U.R.", "Capek", 100);

        System.out.println("Jan si jde vypujcit\n\t" + a);
        a.vypujcit("Jan");

        System.out.println("Petr si jde vypujcit\n\t" + a);
        a.vypujcit("Petr");

        System.out.println("Jan jde vratit\n\t" + a);
        a.vratit("Petr");
    }
}
