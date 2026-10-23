package cz.gyarab.prg.e2.s2.hodina06;

public class Zviratko {
    String jmeno;

    public String jakyJsemDruh() {
        return "...";
    }

    public String jakyJsemPodDruh() {
        return "...";
    }

    public String dejDalsiInfo() {
        return "";
    }

    public String info() {
        String radek0 = "Jmeno: " + jmeno + "\n";
        String radek1 = "Druh: " + jakyJsemDruh() + "\n";
        String radek2 = "PodDruh: " + jakyJsemPodDruh() +"\n";

        return radek0 + radek1 + radek2 + dejDalsiInfo();
    }
}
