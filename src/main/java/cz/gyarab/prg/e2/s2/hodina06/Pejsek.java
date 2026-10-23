package cz.gyarab.prg.e2.s2.hodina06;

public class Pejsek extends Savec {
    String barvaVoditka;

    @Override
    public String jakyJsemDruh() {
        return "pes";
    }

    @Override
    public int dejKolikDniKoji() {
        return 5 * 7;
    }

    public String dejDalsiInfo() {
        return super.dejDalsiInfo() +
           "Barva voditka: " + barvaVoditka;
    }
}
