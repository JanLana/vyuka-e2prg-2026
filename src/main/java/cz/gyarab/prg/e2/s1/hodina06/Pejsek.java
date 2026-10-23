package cz.gyarab.prg.e2.s1.hodina06;

public class Pejsek extends Savec {
    String barvaVoditka;

    public String dejDruhZvirete() {
        return "pes";
    }

    public int dejDelkuKojeni() {
        return 8 * 7;
    }

    public String info() {
        return super.info() + "Barva voditka: " + barvaVoditka + "\n";
    }

}
