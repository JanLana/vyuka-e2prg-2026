package cz.gyarab.prg.e2.s1.hodina08;

public class Kruh extends Obly implements Comparable<Tvar> {
    private double prumer;

    public Kruh(double prumer) {
        this.prumer = prumer;
    }

    @Override
    public double obvod() {
        return Math.PI * 2 * prumer;
    }

    @Override
    public String toString() {
        return "druh: kruh" + super.toString();
    }

    @Override
    public int compareTo(Tvar o) {
        double mujObvod = obvod();
        double obvodTvaru = o.obvod();

        if (mujObvod < obvodTvaru) {
            return -1;
        }

        if (mujObvod > obvodTvaru) {
            return 1;
        }

        return 0;
    }
}
