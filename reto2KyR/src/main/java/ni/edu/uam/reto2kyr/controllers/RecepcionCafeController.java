package ni.edu.uam.reto2kyr.controllers;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import ni.edu.uam.reto2kyr.modelos.LoteCafe;

public class RecepcionCafeController {

    @FXML private TableView<LoteCafe> tblLotes;
    @FXML private TableColumn<LoteCafe, String> colId;
    @FXML private TableColumn<LoteCafe, String> colProductor;
    @FXML private TableColumn<LoteCafe, Double> colQuintales;
    @FXML private TableColumn<LoteCafe, String> colVariedad;

    // Labels para el panel de detalles
    @FXML private Label lblDetalleId;
    @FXML private Label lblDetalleProductor;
    @FXML private Label lblDetalleQuintales;
    @FXML private Label lblDetalleVariedad;
    @FXML private Label lblDetalleFecha;

    private ObservableList<LoteCafe> listaLotes;

    @FXML
    public void initialize() {
        // 1. Configurar las columnas de la tabla
        colId.setCellValueFactory(new PropertyValueFactory<>("idLote"));
        colProductor.setCellValueFactory(new PropertyValueFactory<>("productor"));
        colQuintales.setCellValueFactory(new PropertyValueFactory<>("quintales"));
        colVariedad.setCellValueFactory(new PropertyValueFactory<>("variedad"));

        // 2. Cargar datos de prueba
        cargarLotesSimulados();

        // 3. EVENTO CLAVE: Capturar MouseEvent para mostrar detalles
        tblLotes.setOnMouseClicked((MouseEvent event) -> {
            LoteCafe loteSeleccionado = tblLotes.getSelectionModel().getSelectedItem();

            // Verificamos que se haya seleccionado un objeto válido y no una fila vacía
            if (loteSeleccionado != null) {
                mostrarDetalles(loteSeleccionado);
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
}