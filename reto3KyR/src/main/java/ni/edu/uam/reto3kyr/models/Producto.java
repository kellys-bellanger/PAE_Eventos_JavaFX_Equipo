package ni.edu.uam.reto3kyr.model;

import javafx.beans.property.*;

public class Producto {
    private final SimpleIntegerProperty id;
    private final SimpleStringProperty nombre;
    private final SimpleStringProperty categoria;
    private final SimpleDoubleProperty precio;
    private final SimpleStringProperty imagenPath;

    public Producto(int id, String nombre, String categoria, double precio, String imagenPath) {
        this.id = new SimpleIntegerProperty(id);
        this.nombre = new SimpleStringProperty(nombre);
        this.categoria = new SimpleStringProperty(categoria);
        this.precio = new SimpleDoubleProperty(precio);
        this.imagenPath = new SimpleStringProperty(imagenPath);
    }

    // Getters indispensables para PropertyValueFactory
    public int getId() { return id.get(); }
    public String getNombre() { return nombre.get(); }
    public String getCategoria() { return categoria.get(); }
    public double getPrecio() { return precio.get(); }
    public String getImagenPath() { return imagenPath.get(); }

    // Setters
    public void setId(int id) { this.id.set(id); }
    public void setNombre(String nombre) { this.nombre.set(nombre); }
    public void setCategoria(String categoria) { this.categoria.set(categoria); }
    public void setPrecio(double precio) { this.precio.set(precio); }
    public void setImagenPath(String imagenPath) { this.imagenPath.set(imagenPath); }

    // Properties
    public IntegerProperty idProperty() { return id; }
    public StringProperty nombreProperty() { return nombre; }
    public StringProperty categoriaProperty() { return categoria; }
    public DoubleProperty precioProperty() { return precio; }
    public StringProperty imagenPathProperty() { return imagenPath; }
}