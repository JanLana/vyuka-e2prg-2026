package cz.gyarab.prg.e2.s2.hodina04;

public class Main {
    static void main() {
        Kniha a = new Kniha("Dasenka", "Capek", 65);
        Kniha b = new Kniha("Spalicek pohadek", "Erben", 250);

        System.out.println("Krok1: '" + a + "' si pujcuje Jan");
        a.vypujcit("Jan");
        b.vypujcit("Petr");

        System.out.println("Krok2: '" + a + "' si vraci Jan");
        a.vratit();

        System.out.println("Krok3: '" + a + "' si ujcuje Petr a Jan");
        a.vypujcit("Petr");
        a.vratit();   //!!!


    }
}
