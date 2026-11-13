package cz.gyarab.prg.e2.s2.hodina08;

import java.util.Arrays;

public abstract class Tvar {
    public abstract double obvod();

    @Override
    public String toString() {
        return "obvod: " + obvod();
    }

    static void main() {
        Tvar[] arr = {
                new Kruh(2),
                new Kruh(6),
                new Kruh(1),
                new PravouhlyTrojuhelnik(1,2)
        };

        Arrays.sort(arr);

        for(var v: arr) {
            System.out.println(v);
        }
    }
}
