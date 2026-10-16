package cz.gyarab.prg.e2.s2.hodina05;

public class Kruh {
    private Bod2D stred;
    private double polomer;

    public Kruh(Bod2D stred, double polomer) {
        this.stred = stred;
        this.polomer = polomer;
    }

    public String toString() {
        return "Kruh[" + stred.getX() + ","
                + stred.getY() + "," +polomer + "]";
    }
}
