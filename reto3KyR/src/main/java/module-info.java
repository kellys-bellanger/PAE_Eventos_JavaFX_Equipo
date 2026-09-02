module ni.edu.uam.reto3kyr {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.reto3kyr to javafx.fxml;
    opens ni.edu.uam.reto3kyr.controller to javafx.fxml;
    exports ni.edu.uam.reto3kyr;
}