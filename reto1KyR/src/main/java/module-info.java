module ni.edu.uam.reto1kyr {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.reto1kyr to javafx.fxml;
    exports ni.edu.uam.reto1kyr;
}