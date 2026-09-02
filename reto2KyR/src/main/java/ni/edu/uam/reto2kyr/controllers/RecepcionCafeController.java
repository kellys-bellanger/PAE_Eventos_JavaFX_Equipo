package ni.edu.uam.reto2kyr.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import ni.edu.uam.reto2kyr.modelos.LoteCafe;

import java.util.Optional;

public class RecepcionCafeController {

    @FXML private TableView<LoteCafe> tblLotes;
    @FXML private TableColumn<LoteCafe, String> colId;
    @FXML private TableColumn<LoteCafe, String> colProductor;
    @FXML private TableColumn<LoteCafe, Double> colQuintales;
    @FXML private TableColumn<LoteCafe, String> colVariedad;

    @FXML private Label lblDetalleId;
    @FXML private Label lblDetalleProductor;
    @FXML private Label lblDetalleQuintales;
    @FXML private Label lblDetalleVariedad;
    @FXML private Label lblDetalleFecha;

    private ObservableList<LoteCafe> listaLotes;

    @FXML
    public void initialize() {
        // 1. Mapeo de columnas
        colId.setCellValueFactory(new PropertyValueFactory<>("idLote"));
        colProductor.setCellValueFactory(new PropertyValueFactory<>("productor"));
        colQuintales.setCellValueFactory(new PropertyValueFactory<>("quintales"));
        colVariedad.setCellValueFactory(new PropertyValueFactory<>("variedad"));

        // Carga de datos iniciales
        cargarLotesSimulados();

        // Crear el ContextMenu con opciones de Editar y Eliminar
        ContextMenu contextMenu = crearContextMenu();

        // Captura de MouseEvent para detalles y despliegue del ContextMenu
        tblLotes.setOnMouseClicked((MouseEvent event) -> {
            LoteCafe loteSeleccionado = tblLotes.getSelectionModel().getSelectedItem();

            if (loteSeleccionado != null) {
                // Mostrar detalles al hacer clic primario
                if (event.getButton() == MouseButton.PRIMARY) {
                    mostrarDetalles(loteSeleccionado);
                }
            }
        });

        // Asignar el ContextMenu a la TableView
        tblLotes.setContextMenu(contextMenu);
    }

    private ContextMenu crearContextMenu() {
        ContextMenu menu = new ContextMenu();

        MenuItem itemEditar = new MenuItem("Editar Lote");
        MenuItem itemEliminar = new MenuItem("Eliminar Lote");

        itemEditar.setOnAction(e -> {
            LoteCafe seleccionado = tblLotes.getSelectionModel().getSelectedItem();
            if (seleccionado != null) {
                editarLote(seleccionado);
            }
        });

        itemEliminar.setOnAction(e -> {
            LoteCafe seleccionado = tblLotes.getSelectionModel().getSelectedItem();
            if (seleccionado != null) {
                confirmarYEliminarLote(seleccionado);
            }
        });

        menu.getItems().addAll(itemEditar, itemEliminar);
        return menu;
    }

    private void confirmarYEliminarLote(LoteCafe lote) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar Eliminación");
        alert.setHeaderText("¿Estás seguro de eliminar el lote " + lote.getIdLote() + "?");
        alert.setContentText("Esta acción no se puede deshacer.");

        Optional<ButtonType> resultado = alert.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            listaLotes.remove(lote);
            limpiarDetalles();
        }
    }

    private void editarLote(LoteCafe lote) {
        // Ejemplo de edición rápida usando TextInputDialog
        TextInputDialog dialog = new TextInputDialog(String.valueOf(lote.getQuintales()));
        dialog.setTitle("Editar Quintales");
        dialog.setHeaderText("Modificar quintales para el lote " + lote.getIdLote());
        dialog.setContentText("Nuevos quintales:");

        Optional<String> resultado = dialog.showAndWait();
        resultado.ifPresent(nuevosQuintales -> {
            try {
                double valor = Double.parseDouble(nuevosQuintales);
                lote.setQuintales(valor);
                tblLotes.refresh(); // Refrescar la tabla para ver el cambio
                mostrarDetalles(lote);
            } catch (NumberFormatException e) {
                mostrarAlertaError("Valor Inválido", "Debe ingresar un número válido.");
            }
        });
    }

    private void cargarLotesSimulados() {
        listaLotes = FXCollections.observableArrayList(
                new LoteCafe("LOT-001", "María López", 45.5, "Bourbon", "20/08/2026"),
                new LoteCafe("LOT-002", "Juan Pérez", 60.0, "Caturra", "22/08/2026"),
                new LoteCafe("LOT-003", "Carlos Gómez", 30.2, "Geisha", "25/08/2026")
        );
        tblLotes.setItems(listaLotes);
    }

    private void mostrarDetalles(LoteCafe lote) {
        lblDetalleId.setText(lote.getIdLote());
        lblDetalleProductor.setText(lote.getProductor());
        lblDetalleQuintales.setText(lote.getQuintales() + " qq");
        lblDetalleVariedad.setText(lote.getVariedad());
        lblDetalleFecha.setText(lote.getFechaRecepcion());
    }

    private void limpiarDetalles() {
        lblDetalleId.setText("-");
        lblDetalleProductor.setText("-");
        lblDetalleQuintales.setText("-");
        lblDetalleVariedad.setText("-");
        lblDetalleFecha.setText("-");
    }

    private void mostrarAlertaError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}