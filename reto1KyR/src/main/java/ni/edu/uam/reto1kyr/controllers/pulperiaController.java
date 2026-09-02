package ni.edu.uam.reto1kyr.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import ni.edu.uam.reto1kyr.models.Producto;

public class pulperiaController {

    @FXML private TextField txtCodigoGuardar;
    @FXML private TextField txtNombre;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtCantidad;
    @FXML private TextField txtCodigoBuscar;

    @FXML private TableView<Producto> tabla;
    @FXML private TableColumn<Producto, String> colCodigo;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, Double> colPrecio;
    @FXML private TableColumn<Producto, Integer> colCantidad;

    private ObservableList<Producto> listaProductos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Enlazar columnas con las propiedades del modelo
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));

        tabla.setItems(listaProductos);
        tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    }

    // Acción para guardar (ActionEvent)
    @FXML
    private void guardarProducto(ActionEvent event) {
        String codigo = txtCodigoGuardar.getText().trim();

        String nombre = txtNombre.getText().trim();
        String precioStr = txtPrecio.getText().trim();
        String cantidadStr = txtCantidad.getText().trim();

        // Validar vacíos
        if (codigo.isEmpty() || nombre.isEmpty() || precioStr.isEmpty() || cantidadStr.isEmpty()) {
            mostrarAlerta("Campos vacíos", "Por favor complete todos los campos.", Alert.AlertType.WARNING);
            return;
        }

        // Validar tipos numéricos
        try {
            double precio = Double.parseDouble(precioStr);
            int cantidad = Integer.parseInt(cantidadStr);

            if (precio < 0 || cantidad < 0) {
                mostrarAlerta("Error de valor", "Precio y cantidad deben ser positivos.", Alert.AlertType.ERROR);
                return;
            }

            listaProductos.add(new Producto(codigo, nombre, precio, cantidad));

            txtCodigoGuardar.clear();
            txtNombre.clear();
            txtPrecio.clear();
            txtCantidad.clear();

            mostrarAlerta("Éxito", "Producto registrado correctamente.", Alert.AlertType.INFORMATION);

        } catch (NumberFormatException e) {
            mostrarAlerta("Error de formato", "Precio debe ser decimal y cantidad entero.", Alert.AlertType.ERROR);
        }
    }

    // Acción para buscar al presionar ENTER (KeyEvent)
    @FXML
    private void buscarProducto(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            String codigoBuscado = txtCodigoBuscar.getText().trim();

            if (codigoBuscado.isEmpty()) {
                mostrarAlerta("Campo vacío", "Ingrese el código a buscar.", Alert.AlertType.WARNING);
                return;
            }

            for (Producto p : listaProductos) {
                if (p.getCodigo().equalsIgnoreCase(codigoBuscado)) {
                    tabla.getSelectionModel().select(p);
                    tabla.scrollTo(p);
                    mostrarAlerta("Producto Encontrado",
                            "Nombre: " + p.getNombre() + "\nStock: " + p.getCantidad(),
                            Alert.AlertType.INFORMATION);
                    return;
                }
            }
            mostrarAlerta("No encontrado", "Sin resultados para el código: " + codigoBuscado, Alert.AlertType.ERROR);
        }
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}