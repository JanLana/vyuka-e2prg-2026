package cz.gyarab.prg.e2.s1.hodina08;

public class TrojuhelnikPravouhly extends Rohaty {
    double hranaA;
    double hranaB;

    public TrojuhelnikPravouhly(double hranaA, double hranaB) {
        this.hranaA = hranaA;
        this.hranaB = hranaB;
    }

    @Override
    public double obvod() {
        return hranaA + hranaB + Math.sqrt(hranaA*hranaA + hranaB*hranaB);
    }

    @Override
    public String toString() {
        return "druh: trojuhelnik, " + super.toString();
    }
}
