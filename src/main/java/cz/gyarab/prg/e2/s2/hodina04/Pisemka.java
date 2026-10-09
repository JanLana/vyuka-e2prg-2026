package cz.gyarab.prg.e2.s2.hodina04;

public class Pisemka {
    static void main() {
        int a = 3;
        int b = 0;
        int c = 2;

        for (int i = 3; i < 97; i++) {
            int d = a + b;
            System.out.println(d);
            a = b;
            b = c;
            c = d;
        }
    }
}
