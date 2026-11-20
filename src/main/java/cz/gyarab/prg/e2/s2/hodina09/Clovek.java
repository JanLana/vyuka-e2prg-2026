package cz.gyarab.prg.e2.s2.hodina09;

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
                ", plat=" + getSalary() +
                '}';
    }

    static void main() {
        Clovek[] lide = {
                new Clovek("Alojs", "Jirasek"),
                new Clovek("Jara", "Cimrman"),
                new Intern("Adam", "Cimrman"),
                new Clovek("Milos", "Novak"),
        };

        Arrays.sort(lide);

        for (int i = 0; i < lide.length; i++) {
            System.out.println(lide[i]);
        }
    }

    @Override
    public int compareTo(Clovek o) {
        int porovnani = prijmeni.compareTo(o.prijmeni);

        if (porovnani == 0) {
            porovnani = jmeno.compareTo(o.jmeno);
        }

        return porovnani;
    }
}
