package cz.gyarab.prg.e2.s1.hodina05;

public class Bod2D {
    private int x;
    private int y;

    public Bod2D(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public double vzdalenost(Bod2D soused) {
        int dx = x - soused.x;
        int dy = y - soused.y;
        return Math.sqrt(dx*dx+dy*dy);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public double plocha() {
        return 0.0;
    }


    @Override
    public String toString() {
        return "Bod2D{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}
