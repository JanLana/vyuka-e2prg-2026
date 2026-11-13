package cz.gyarab.prg.e2.s2.hodina08;

public class Ctverec extends Rohaty {
    double hrana;

    public Ctverec(double hrana) {
        this.hrana = hrana;
    }

    @Override
    public double obvod() {
        return hrana*4;
    }

    @Override
    public String toString() {
        return "druh: ctverec, " + super.toString();
    }
}
