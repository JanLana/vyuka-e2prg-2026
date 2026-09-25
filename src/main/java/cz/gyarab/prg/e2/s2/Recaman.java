package cz.gyarab.prg.e2.s2;

public class Recaman {
    static void main() {
        int[] prvnky = new int[1000];

        int posledniPrvek = 1;
        int pozicePoslednihoPrvku = 1;
        System.out.println(posledniPrvek);


        int poziceNovehoPrvku = posledniPrvek + 1;
        int novyPrvek;

        novyPrvek = posledniPrvek - poziceNovehoPrvku;
        System.out.println(novyPrvek);
    }
}
