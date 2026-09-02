package ni.edu.uam.reto3kyr.dao;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import ni.edu.uam.reto3kyr.model.Producto;

import java.util.List;

public class PorductoDAO {
    private final ObservableList<Producto> productosDB = FXCollections.observableArrayList();
    private int contadorId = 1;

    public PorductoDAO() {
        // Cargar datos iniciales de prueba
        guardar(new Producto(0, "Jicara original", "San Juan de Oriente", 450.00, "https://via.placeholder.com/50/8B4513/FFFFFF?text=Vasija"));
        guardar(new Producto(0, "Hamaca Minimalista", "Masaya / Matagalpa", 1200.00, "https://via.placeholder.com/50/008080/FFFFFF?text=Hamaca"));
        guardar(new Producto(0, "Máscara del MACHO RATON", "Diriamba", 650.00, "https://via.placeholder.com/50/FF4500/FFFFFF?text=Mascara"));
    }

    /**
     * Obtiene todos los productos registrados.
     */
    public ObservableList<Producto> obtenerTodos() {
        return productosDB;
    }

    /**
     * Registra un nuevo producto asignándole un ID autoincrementable.
     */
    public void guardar(Producto producto) {
        producto.setId(contadorId++);
        productosDB.add(producto);
    }

    /**
     * Simula la persistencia o guardado del catálogo completo.
     */
    public boolean guardarTodo(List<Producto> productos) {
        // Aquí iría la lógica para escribir a una base de datos o archivo JSON/XML
        return true;
    }
}