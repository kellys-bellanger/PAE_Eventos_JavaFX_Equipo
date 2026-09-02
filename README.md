# Proyecto de Retos JavaFX - Módulo de Eventos e Interfaces

Este repositorio contiene la solución a los tres retos prácticos de interfaces gráficas y control de eventos desarrollados en JavaFX y FXML.

---

## Integrantes
* Kellys Bellanger
* Raúl Valverde

---

## Descripción de los Retos

### Reto 1: Inventario de Pulpería
Sistema para el registro y consulta rápida de existencias de productos.
* **Características:**
  * Captura de código, nombre, precio y cantidad.
  * Manejo de `ActionEvent` para guardar productos.
  * Captura de `KeyEvent` para ejecutar búsquedas al presionar **ENTER**.
  * Validaciones de campos vacíos y datos numéricos con alertas informativas.

### Reto 2: Recepción de Café
Módulo para la recepción y control de lotes de café de una cooperativa.
* **Características:**
  * Visualización de lotes mediante un `TableView`.
  * Captura de `MouseEvent` para mostrar los detalles del lote en el panel lateral.
  * Menú contextual (`ContextMenu`) para las opciones de editar y eliminar.
  * Confirmación de eliminación de datos con `Alert.AlertType.CONFIRMATION`.

### Reto 3: Tienda de Artesanías
Barra de navegación y catálogo para tienda de artesanías nicaragüenses.
* **Características:**
  * Estructura de navegación con `MenuBar` (Catálogo, Ventas y Ayuda).
  * `ToolBar` con accesos rápidos a **Nuevo**, **Guardar** y **Buscar**.
  * Controladores de eventos vinculados para la interacción entre opciones del menú y la vista principal.

---

## 🛠️ Requisitos del Sistema
* **JDK:** Versión 17 o superior.
* **Gestor de proyectos:** Maven.
* **Módulos JavaFX:** `javafx-controls` y `javafx-fxml`.
* **IDE Recomendado:** IntelliJ IDEA.

---

## Instrucciones de Ejecución

1. **Clonar el repositorio:**
  ```bash
   git clone <URL_DE_TU_REPOSITTORIO>
Abrir en IntelliJ IDEA:
Importar como proyecto Maven.
Verificar que la versión del SDK en el proyecto sea Java 17+.
Ejecutar las clases principales:
Reto 1: HelloApplication.java
Reto 2: CafeApplication.java (ni.edu.uam.reto2kyr)
Reto 3: ArtesaniasApplication.java (ni.edu.uam.reto3kyr)
