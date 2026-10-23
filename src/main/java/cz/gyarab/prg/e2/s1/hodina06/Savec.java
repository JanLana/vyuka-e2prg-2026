package cz.gyarab.prg.e2.s1.hodina06;

public class Savec extends Zviratko {
    public String dejPodDruhZvirete() {
        return "savec";
    }
    public int dejDelkuKojeni() {
        return 0;
    }

    public String info() {
        return super.info() + "Koji dni: " + dejDelkuKojeni() + "\n";
    }
}
