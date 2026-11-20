package cz.gyarab.prg.e2.s1.hodina09;

public class Stazista extends Clovek {

    public Stazista(String jmeno, String prijmeni) {
        super(jmeno, prijmeni);
    }

    @Override
    public int getSalary() {
        return super.getSalary() / 2;
    }
}
