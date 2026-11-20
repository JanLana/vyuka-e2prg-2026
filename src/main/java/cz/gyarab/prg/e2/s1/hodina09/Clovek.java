package cz.gyarab.prg.e2.s1.hodina09;

import java.util.Arrays;

public class Clovek implements Comparable<Clovek> {
    private String jmeno;
    private String prijmeni;

    public Clovek(String jmeno, String prijmeni) {
        this.jmeno = jmeno;
        this.prijmeni = prijmeni;
    }

    public int getSalary() {
        return 40000;
    }

    @Override
    public String toString() {
        return "Clovek{" +
                "jmeno='" + jmeno + '\'' +
                ", prijmeni='" + prijmeni + '\'' +
                ", vyplata=" + getSalary() +
                '}';
    }

    static void main() {
        Clovek c1 = new Clovek("Alois", "Jirasek");
        Clovek c2 = new Clovek("Adam", "Adam");
        Clovek c3 = new Stazista("Adam", "Cimrman");

        Clovek[] podrizeniCimrmana = { c1, c2, c3 };

        Clovek c4 = new Manager("Jara", "Cimrman", podrizeniCimrmana);
        Clovek c5 = new Stazista("Pepicek", "Novak");

        Clovek[] podrizeniPepy = { c5 };
        Clovek c6 = new Manager("Pepa", "Zdepa", podrizeniPepy);

        Clovek[] lide = { c1, c2, c3, c4, c5, c6 };

        Arrays.sort(lide);

        for (int i = 0; i < lide.length; i++) {
            System.out.println(lide[i]);
        }
    }

    @Override
    public int compareTo(Clovek o) {
        int vysledekPorovnani = prijmeni.compareTo(o.prijmeni);

        if (vysledekPorovnani == 0) {
            vysledekPorovnani = jmeno.compareTo(o.jmeno);
        }

        return vysledekPorovnani;
    }
}
