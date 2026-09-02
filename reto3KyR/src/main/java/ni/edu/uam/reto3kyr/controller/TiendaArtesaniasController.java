package ni.edu.uam.reto3kyr.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;

public class TiendaArtesaniasController {

    @FXML private Label lblEstado;

    @FXML
    public void initialize() {
        lblEstado.setText("Sistema listo. Seleccione una opción del menú o barra de herramientas.");
    }

    //acciones del toolbar y menu

    @FXML
    private void handleNuevo() {
        lblEstado.setText("Acción: Crear nuevo registro");
        mostrarInfo("Nuevo Registro", "Se habilitó el formulario para crear un nuevo ítem.");
    }

    @FXML
    private void handleGuardar() {
        lblEstado.setText("Acción: Guardando cambios...");
        mostrarInfo("Guardar", "Los datos de artesanías se han guardado correctamente.");
    }

    @FXML
    private void handleBuscar() {
        lblEstado.setText("Acción: Buscando en catálogo...");
        mostrarInfo("Buscar", "Abriendo panel de búsqueda de productos.");
    }

    // opciones de menu adicionales

    @FXML
    private void handleVerCatalogo() {
        lblEstado.setText("Categoría seleccionada: Catálogo");
    }

    @FXML
    private void handleRegistrarVenta() {
        lblEstado.setText("Categoría seleccionada: Registro de Venta");
    }

    @FXML
    private void handleVerHistorial() {
        lblEstado.setText("Categoría seleccionada: Historial de Ventas");
    }

    @FXML
    private void handleAcercaDe() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Acerca de");
        alert.setHeaderText("Tienda de Artesanías Nicaragüenses");
        alert.setContentText("Módulo de gestión de catálogo y ventas v1.0");
        alert.showAndWait();
    }

    private void mostrarInfo(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Gestión de Artesanías");
        alert.setHeaderText(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
