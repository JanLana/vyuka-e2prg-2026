package cz.gyarab.prg.e2.s2.hodina04;

public class Kniha {
    private String jmeno;
    private String autor;
    protected int pocetStran;
    private boolean jeVypujcena;
    private String kdoSiMePujcil;

    public Kniha(String jmeno, String autorA, int pocetStran) {
        this.jmeno = jmeno;
        this.autor = autorA;
        this.pocetStran = pocetStran;
        jeVypujcena = false;
        kdoSiMePujcil = null;
    }

    public void vypujcit(String ctenar) {
        if (jeVypujcena) {
            System.out.println("!! jsem vypujcena !!");
        } else {
            jeVypujcena = true;
            kdoSiMePujcil = ctenar;
        }
    }

    public void vratit() {
        jeVypujcena = false;
    }

    @Override
    public String toString() {
        return "Kniha{" +
                "jmeno='" + jmeno + '\'' +
                ", autor='" + autor + '\'' +
                ", pocetStran=" + pocetStran +
                ", jeVypujcena=" + jeVypujcena +
                ", kdoSiMePujcil='" + kdoSiMePujcil + '\'' +
                '}';
    }
}
