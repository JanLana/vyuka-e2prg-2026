package cz.gyarab.prg.e2.s1.hodina04;

public class Pisemka {
    static void main() {

        long a = 2;
        long b = 1;

        for (int i = 2; i < 97; i++) {
            System.out.println(a);
            long c = a +b;
            a = b;
            b = c;
        }
    }
}
