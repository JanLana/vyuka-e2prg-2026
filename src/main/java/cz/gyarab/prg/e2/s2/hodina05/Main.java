package cz.gyarab.prg.e2.s2.hodina05;

public class Main {
    static void main() {
        Bod2D a = new Bod2D(10,10);
        Bod2D b = new Bod2D(13,3);
        Kruh k1 = new Kruh(a, a.vzdalenost(b));
        Kruh k2 = new Kruh(b, b.vzdalenost(a));

        System.out.println(a.toString());
        System.out.println(b);
        System.out.println(k1);
        System.out.println(k2);
    }
}
