package cz.gyarab.prg.e2.s2.hodina05;

public class Bod2D {
    private double x;
    private double y;

    public Bod2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public String toString() {
        return "Bod[" + x + "," + y + "]";
    }

    public double vzdalenost(Bod2D soused) {
        double dx = x - soused.x;
        double dy = y - soused.y;

        return Math.sqrt(dx*dx+dy*dy);
    }
}
