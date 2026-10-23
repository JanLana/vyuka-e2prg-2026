package cz.gyarab.prg.e2.s2.hodina06;

public class Savec extends Zviratko {
    public String jakyJsemPodDruh() {
        return "savec";
    }

    @Override
    public String dejDalsiInfo() {
        return "Koji dni: " + dejKolikDniKoji() + "\n";
    }

    public int dejKolikDniKoji() {
        return 0;
    }

}
