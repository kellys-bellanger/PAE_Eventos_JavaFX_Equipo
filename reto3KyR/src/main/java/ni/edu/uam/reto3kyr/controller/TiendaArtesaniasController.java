package ni.edu.uam.reto3kyr.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import ni.edu.uam.reto3kyr.model.Producto;

import java.util.Optional;

public class TiendaArtesaniasController {

    @FXML private Label lblEstado;
    @FXML private TableView<Producto> tablaProductos;
    @FXML private TableColumn<Producto, String> colImagen;
    @FXML private TableColumn<Producto, Integer> colId;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, String> colCategoria;
    @FXML private TableColumn<Producto, Double> colPrecio;

    private final ObservableList<Producto> listaProductos = FXCollections.observableArrayList();
    private FilteredList<Producto> listaFiltrada;
    private int contadorId = 4;

    @FXML
    public void initialize() {
        lblEstado.setText("Sistema listo. Seleccione una opción del menú o barra de herramientas.");
        configurarTabla();
        cargarDatosPrueba();
    }

    private void configurarTabla() {
        // Enlazar columnas con las propiedades del modelo Producto
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colImagen.setCellValueFactory(new PropertyValueFactory<>("imagenPath"));

        // Renderizado seguro de la celda de imagen
        colImagen.setCellFactory(param -> new TableCell<>() {
            private final ImageView imageView = new ImageView();

            @Override
            protected void updateItem(String urlImagen, boolean empty) {
                super.updateItem(urlImagen, empty);

                if (empty || urlImagen == null || urlImagen.isBlank()) {
                    setGraphic(null);
                    setText(null);
                } else {
                    try {
                        // Carga asíncrona (background) para evitar congelar la interfaz
                        Image img = new Image(urlImagen, 45, 45, true, true, true);

                        img.errorProperty().addListener((obs, oldVal, newVal) -> {
                            if (newVal) {
                                setGraphic(null);
                                setText("[Sin Img]");
                            }
                        });

                        imageView.setImage(img);
                        setGraphic(imageView);
                        setText(null);
                    } catch (Exception e) {
                        setGraphic(null);
                        setText("[Error]");
                    }
                }
            }
        });

        // Inicializar la lista filtrada y enlazar a la TableView
        listaFiltrada = new FilteredList<>(listaProductos, p -> true);
        tablaProductos.setItems(listaFiltrada);
    }

    private void cargarDatosPrueba() {
        listaProductos.clear(); // Limpiar previa carga
        listaProductos.addAll(
                new Producto(1, "Jarana de Cerámica", "San Juan de Oriente", 450.00, "https://picsum.photos/id/10/50/50"),
                new Producto(2, "Hamaca Matagalpina", "Masaya / Matagalpa", 1200.00, "https://picsum.photos/id/20/50/50"),
                new Producto(3, "Máscara del Güegüense", "Diriamba", 650.00, "https://picsum.photos/id/30/50/50")
        );
    }

    @FXML
    private void handleNuevo() {
        Dialog<Producto> dialog = new Dialog<>();
        dialog.setTitle("Nuevo Producto Artesanal");
        dialog.setHeaderText("Ingrese los datos de la nueva artesanía");

        ButtonType btnAgregarType = new ButtonType("Agregar", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnAgregarType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        TextField txtNombre = new TextField();
        txtNombre.setPromptText("Ej. Hamaca de Cabuya");
        TextField txtCategoria = new TextField();
        txtCategoria.setPromptText("Ej. Masaya");
        TextField txtPrecio = new TextField();
        txtPrecio.setPromptText("Ej. 350.00");
        TextField txtImagen = new TextField();
        txtImagen.setPromptText("URL de la imagen");

        grid.add(new Label("Nombre:"), 0, 0);
        grid.add(txtNombre, 1, 0);
        grid.add(new Label("Origen/Categoría:"), 0, 1);
        grid.add(txtCategoria, 1, 1);
        grid.add(new Label("Precio (C$):"), 0, 2);
        grid.add(txtPrecio, 1, 2);
        grid.add(new Label("URL Imagen:"), 0, 3);
        grid.add(txtImagen, 1, 3);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == btnAgregarType) {
                try {
                    double precio = Double.parseDouble(txtPrecio.getText().trim());
                    String img = txtImagen.getText().trim().isEmpty()
                            ? "https://picsum.photos/id/40/50/50"
                            : txtImagen.getText().trim();

                    return new Producto(contadorId++, txtNombre.getText(), txtCategoria.getText(), precio, img);
                } catch (NumberFormatException e) {
                    mostrarAlertaError("Precio Inválido", "Por favor ingrese un monto numérico válido.");
                }
            }
            return null;
        });

        Optional<Producto> result = dialog.showAndWait();
        result.ifPresent(nuevoProducto -> {
            listaProductos.add(nuevoProducto);
            lblEstado.setText("Producto agregado: " + nuevoProducto.getNombre());
        });
    }

    @FXML
    private void handleGuardar() {
        lblEstado.setText("Catálogo guardado con éxito (" + listaProductos.size() + " artesanías).");
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Guardar Catálogo");
        alert.setHeaderText("Éxito");
        alert.setContentText("Se han guardado los registros del catálogo correctamente.");
        alert.showAndWait();
    }

    @FXML
    private void handleBuscar() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Buscar Artesanía");
        dialog.setHeaderText("Búsqueda en el Catálogo");
        dialog.setContentText("Ingrese el nombre o categoría a buscar:");

        Optional<String> result = dialog.showAndWait();
        result.ifPresent(criterio -> {
            String filtro = criterio.trim().toLowerCase();
            listaFiltrada.setPredicate(producto -> {
                if (filtro.isEmpty()) return true;
                return producto.getNombre().toLowerCase().contains(filtro)
                        || producto.getCategoria().toLowerCase().contains(filtro);
            });
            lblEstado.setText("Filtro aplicado: '" + criterio + "' (" + listaFiltrada.size() + " resultados)");
        });
    }

    @FXML
    private void handleVerCatalogo() {
        listaFiltrada.setPredicate(p -> true);
        lblEstado.setText("Mostrando catálogo completo (" + listaProductos.size() + " productos)");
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

    private void mostrarAlertaError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}