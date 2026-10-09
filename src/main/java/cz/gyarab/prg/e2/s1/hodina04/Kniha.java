package cz.gyarab.prg.e2.s1.hodina04;

public class Kniha {
    private String jmeno;
    private String autor;
    private int pocetStran;

    private boolean jeVypujcena;
    private String jmenoCtenare;

    public Kniha(String jmeno, String autor, int pocetStran) {
        this.jmeno = jmeno;
        this.autor = autor;
        this.pocetStran = pocetStran;

        jeVypujcena = false;
        jmenoCtenare = null;
    }

    public void vypujcit(String kdoSiJiJdePujcit) {
        if (jeVypujcena) {
            System.out.println("!! Chyba, uz je vypujcena, ma ji " + jmenoCtenare + "!!");
        } else {
            jeVypujcena = true;
            this.jmenoCtenare = kdoSiJiJdePujcit;
        }
    }


    public void vratit(String kdoJiVraci) {
        if (jeVypujcena) {
            jeVypujcena = false;
        } else {
            System.out.println("!! nikdo si me nepujcil !!");
        }

    }

    @Override
    public String toString() {
        return "Kniha{" +
                "jmeno='" + jmeno + '\'' +
                ", autor='" + autor + '\'' +
                ", pocetStran=" + pocetStran +
                ", jeVypujcena=" + jeVypujcena +
                '}';
    }


}
