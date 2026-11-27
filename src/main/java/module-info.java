module cz.gyarab.prg.e2.s1.hodina05 {
        requires javafx.controls;
        requires javafx.fxml;
    requires static lombok;

    opens cz.gyarab.prg.e2.s1.hodina05 to javafx.fxml;
        opens cz.gyarab.prg.e2.s2.hodina05 to javafx.fxml;
        exports cz.gyarab.prg.e2.s1.hodina05;
        exports cz.gyarab.prg.e2.s2.hodina05;
}