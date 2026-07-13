module com.anushka.snakegame {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.anushka.snakegame to javafx.fxml;
    exports com.anushka.snakegame;
    exports com.anushka.snakegame.game;
    opens com.anushka.snakegame.game to javafx.fxml;
}