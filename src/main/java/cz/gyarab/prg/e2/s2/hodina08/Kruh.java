package cz.gyarab.prg.e2.s2.hodina08;

public class Kruh extends Obly implements Comparable<Tvar> {
    double polomer;

    public Kruh(double polomer) {
        this.polomer = polomer;
    }

    @Override
    public double obvod() {
        return Math.PI * polomer * 2;
    }

    @Override
    public String toString() {
        return "druh: kruh, " + super.toString();
    }

    @Override
    public int compareTo(Tvar o) {
        double mujObvod = obvod();
        double obvodTohoDruheho = o.obvod();

        if (mujObvod > obvodTohoDruheho) {
            return 1;
        } else if (mujObvod < obvodTohoDruheho) {
            return -1;
        } else {
            return 0;
        }

    }
}
