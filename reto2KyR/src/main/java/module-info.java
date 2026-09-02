module ni.edu.uam.reto2kyr {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.reto2kyr to javafx.fxml;
    opens ni.edu.uam.reto2kyr.controllers to javafx.fxml;
    opens ni.edu.uam.reto2kyr.modelos to javafx.base;
    exports ni.edu.uam.reto2kyr;
}