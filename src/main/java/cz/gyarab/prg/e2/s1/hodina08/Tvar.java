package cz.gyarab.prg.e2.s1.hodina08;


import java.util.Arrays;

public abstract class Tvar {
    abstract public double obvod();

    @Override
    public String toString() {
        return "obvod: " + obvod();
    }


    static void main() {
        Tvar[] arr = {
                new Kruh(2),
                //new TrojuhelnikPravouhly(1,1),
                new Kruh(1),
                new Kruh(3),
        };

        Arrays.sort(arr);

        for (var v : arr) {
            System.out.println(v);
        }
    }
}

