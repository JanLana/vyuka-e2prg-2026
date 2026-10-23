package cz.gyarab.prg.e2.s1.hodina06;

public class Zviratko {
    // FIXME: zmenit na private
    String jmeno;

    public String dejDruhZvirete() {
        return "...";
    }

    public String dejPodDruhZvirete() {
        return "...";
    }


    public String info() {
        String odpoved = "=== " + jmeno + " ===\n";
        odpoved += "Druh: " + dejDruhZvirete() + "\n";
        odpoved += "Podruh: " + dejPodDruhZvirete() + "\n";

        return odpoved;
    }
}
