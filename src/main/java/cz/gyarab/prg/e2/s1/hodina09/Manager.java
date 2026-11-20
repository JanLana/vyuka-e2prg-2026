package cz.gyarab.prg.e2.s1.hodina09;

public class Manager extends Clovek {

    private Clovek[] podrizeni;

    public Manager(String jmeno, String prijmeni, Clovek[] podrizeni) {
        super(jmeno, prijmeni);
        this.podrizeni = podrizeni;
    }

    @Override
    public int getSalary() {
        return super.getSalary() + 2000 * podrizeni.length;
    }
}
