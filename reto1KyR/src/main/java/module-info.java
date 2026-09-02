module ni.edu.uam.reto1kyr {
    requires javafx.controls;
    requires javafx.fxml;

    // Permitir a JavaFX acceder a los controladores
    opens ni.edu.uam.reto1kyr.controllers to javafx.fxml;
    exports ni.edu.uam.reto1kyr.controllers to javafx.fxml;

    // Permitir a JavaFX acceder al modelo Producto para llenar la TableView
    opens ni.edu.uam.reto1kyr.models to javafx.base;

    // Exportar el paquete principal donde están Launcher / HelloApplication
    exports ni.edu.uam.reto1kyr;
}