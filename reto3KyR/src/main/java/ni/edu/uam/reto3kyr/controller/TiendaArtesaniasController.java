package ni.edu.uam.reto3kyr.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import ni.edu.uam.reto3kyr.model.Producto;

import java.io.File;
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
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));

        // Renderizado corregido de la columna de Imagen
        colImagen.setCellValueFactory(new PropertyValueFactory<>("imagenPath"));
        colImagen.setCellFactory(param -> new TableCell<>() {
            private final ImageView imageView = new ImageView();

            {
                // Fijamos el tamaño del ImageView dentro de la celda
                imageView.setFitWidth(40);
                imageView.setFitHeight(40);
                imageView.setPreserveRatio(true);
            }

            @Override
            protected void updateItem(String path, boolean empty) {
                super.updateItem(path, empty);

                if (empty || path == null || path.isBlank()) {
                    setGraphic(null);
                    setText(null);
                } else {
                    try {
                        // Carga segura de la imagen (funciona con file:/ y http://)
                        Image img = new Image(path, true);
                        imageView.setImage(img);
                        setGraphic(imageView);
                        setText(null);
                    } catch (Exception e) {
                        setGraphic(null);
                        setText("Error");
                    }
                }
            }
        });

        listaFiltrada = new FilteredList<>(listaProductos, p -> true);
        tablaProductos.setItems(listaFiltrada);
    }

    private void cargarDatosPrueba() {
        // Imágenes de prueba usando Unsplash (más estables para JavaFX que placeholder)
        listaProductos.addAll(
                new Producto(1, "Jarana de Cerámica", "San Juan de Oriente", 450.00, "https://images.unsplash.com/photo-1578749556568-bc2c40e68b61?w=100"),
                new Producto(2, "Hamaca Matagalpina", "Masaya / Matagalpa", 1200.00, "https://images.unsplash.com/photo-1540555700478-4be289fbecef?w=100"),
                new Producto(3, "Máscara del Güegüense", "Diriamba", 650.00, "https://images.unsplash.com/photo-1566127444979-b3d2b654e3d7?w=100")
        );
    }

    // --- ACCIÓN: NUEVO PRODUCTO CON BUSCADOR DE ARCHIVOS EN PC ---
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
        grid.setPadding(new Insets(15));

        TextField txtNombre = new TextField();
        txtNombre.setPromptText("Ej. Hamaca de Cabuya");
        TextField txtCategoria = new TextField();
        txtCategoria.setPromptText("Ej. Masaya");
        TextField txtPrecio = new TextField();
        txtPrecio.setPromptText("Ej. 350.00");

        // Componentes para la previsualización e inserción de la imagen local
        ImageView previewImageView = new ImageView();
        previewImageView.setFitWidth(80);
        previewImageView.setFitHeight(80);
        previewImageView.setPreserveRatio(true);
        previewImageView.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1;");

        Button btnExaminar = new Button("📁 Buscar en PC...");
        Label lblRuta = new Label("Ninguna imagen seleccionada");
        lblRuta.setStyle("-fx-font-size: 10px; -fx-text-fill: gray;");

        // Guardará la URI compatible con JavaFX
        final String[] rutaImagenSeleccionada = {""};

        btnExaminar.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Seleccionar Imagen del Producto");

            // Filtro para mostrar solo imágenes en el explorador
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Archivos de Imagen", "*.png", "*.jpg", "*.jpeg", "*.gif", "*.bmp")
            );

            File archivoSeleccionado = fileChooser.showOpenDialog(dialog.getDialogPane().getScene().getWindow());

            if (archivoSeleccionado != null) {
                // Convertimos la ruta del archivo local a un formato URI que JavaFX puede leer (file:/C:/...)
                rutaImagenSeleccionada[0] = archivoSeleccionado.toURI().toString();
                previewImageView.setImage(new Image(rutaImagenSeleccionada[0]));
                lblRuta.setText(archivoSeleccionado.getName());
            }
        });

        VBox contenedorImagen = new VBox(5, previewImageView, btnExaminar, lblRuta);
        contenedorImagen.setAlignment(Pos.CENTER_LEFT);

        grid.add(new Label("Nombre:"), 0, 0);
        grid.add(txtNombre, 1, 0);
        grid.add(new Label("Origen/Categoría:"), 0, 1);
        grid.add(txtCategoria, 1, 1);
        grid.add(new Label("Precio (C$):"), 0, 2);
        grid.add(txtPrecio, 1, 2);
        grid.add(new Label("Imagen:"), 0, 3);
        grid.add(contenedorImagen, 1, 3);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == btnAgregarType) {
                try {
                    String nombre = txtNombre.getText().trim();
                    String categoria = txtCategoria.getText().trim();
                    double precio = Double.parseDouble(txtPrecio.getText().trim());

                    if (nombre.isEmpty() || categoria.isEmpty()) {
                        mostrarAlertaError("Campos vacíos", "Por favor llene todos los campos del formulario.");
                        return null;
                    }

                    // Si no seleccionó imagen, asigna una imagen vacía o por defecto
                    String imgPath = rutaImagenSeleccionada[0].isEmpty()
                            ? "https://images.unsplash.com/photo-1578749556568-bc2c40e68b61?w=100"
                            : rutaImagenSeleccionada[0];

                    return new Producto(contadorId++, nombre, categoria, precio, imgPath);
                } catch (NumberFormatException e) {
                    mostrarAlertaError("Precio Inválido", "Ingrese un valor numérico válido en el precio.");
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

    // --- ACCIONES RESTANTES ---
    @FXML
    private void handleGuardar() {
        lblEstado.setText("Catálogo guardado con éxito (" + listaProductos.size() + " artesanías).");
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Guardar Catálogo");
        alert.setHeaderText("Éxito");
        alert.setContentText("Se han guardado los registros correctamente.");
        alert.showAndWait();
    }

    @FXML
    private void handleBuscar() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Buscar Artesanía");
        dialog.setHeaderText("Búsqueda en el Catálogo");
        dialog.setContentText("Ingrese el nombre o categoría:");

        Optional<String> result = dialog.showAndWait();
        result.ifPresent(criterio -> {
            String filtro = criterio.trim().toLowerCase();
            listaFiltrada.setPredicate(producto -> {
                if (filtro.isEmpty()) return true;
                return producto.getNombre().toLowerCase().contains(filtro)
                        || producto.getCategoria().toLowerCase().contains(filtro);
            });
            lblEstado.setText("Filtro: '" + criterio + "' (" + listaFiltrada.size() + " resultados)");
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