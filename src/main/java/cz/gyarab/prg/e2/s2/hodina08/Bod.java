package cz.gyarab.prg.e2.s2.hodina08;

public class Bod extends Tvar implements Comparable<Tvar> {
    @Override
    public String toString() {
        return "druh: bod, " + super.toString();
    }

    @Override
    public double obvod() {
        return 0;
    }

    @Override
    public int compareTo(Tvar o) {
        //if (0.0 < o.obvod()) {
        //    return -1;
        //} else {
        //    return 0;
        //}

        return 0.0 < o.obvod() ? -1 : 0;
    }
}
