package cz.gyarab.prg.e2.s1.hodina05;

public class Main {
    static void main() {
        Bod2D a = new Bod2D(10, 5);
        Bod2D b = new Bod2D(20,25);

        Kruh k = new Kruh(a, a.vzdalenost(b));

        System.out.println(a);
        System.out.println(b);
        System.out.println(k);

        double v = a.vzdalenost(b);
        System.out.println("vzdalenost " +a + "  a " + b + " je " + v);
    }
}
