package cz.gyarab.prg.e2.s1.hodina05;

public class Kruh {
    private Bod2D stred;
    private double polomer;

    public Kruh(Bod2D stred, double polomer) {
        this.stred = stred;
        this.polomer = polomer;
    }

    @Override
    public String toString() {
        return "Kruh{" +
                "x=" + stred.getX() +
                ", y=" + stred.getY() +
                ", polomer=" + polomer +
                '}';
    }

    public double plocha() {
        return Math.PI * polomer * polomer;
    }
}
