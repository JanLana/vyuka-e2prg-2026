module cz.gyarab.prg.e2.s1.hodina05 {
        requires javafx.controls;
        requires javafx.fxml;

        opens cz.gyarab.prg.e2.s1.hodina05 to javafx.fxml;
        exports cz.gyarab.prg.e2.s1.hodina05;
}