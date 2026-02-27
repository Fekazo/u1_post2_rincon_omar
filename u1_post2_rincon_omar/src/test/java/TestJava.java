// TestInventario.java

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import java.util.List;

import com.exercise2.Inventario;

import static org.junit.jupiter.api.Assertions.*;

class TestInventario {

    private Inventario inv;

    @BeforeEach
    void setUp() {
        inv = new Inventario();
    }

    // === PRUEBAS DE FUNCIONALIDAD BÁSICA ===

    @Test
    @DisplayName("Agregar producto y consultar stock")
    void testAgregarProductoBasico() {
        inv.agregarProducto("Laptop", 999.99, 10, "Electronica");
        assertEquals(10, inv.consultarStock("Laptop"));
    }

    @Test
    @DisplayName("Vender reduce el stock correctamente")
    void testVenderReduceStock() {
        inv.agregarProducto("Mouse", 25.00, 20, "Accesorios");
        inv.vender("Mouse", 3);
        assertEquals(17, inv.consultarStock("Mouse"));
    }

    // === PRUEBAS DE CASOS BORDE ===

    @Test
    @DisplayName("Vender exactamente todo el stock")
    void testVenderTodoElStock() {
        inv.agregarProducto("Cable", 5.00, 3, "Accesorios");
        inv.vender("Cable", 3);
        assertEquals(0, inv.consultarStock("Cable"));
    }

    @Test
    @DisplayName("Vender más que stock lanza excepción")
    void testVenderMasQueStockFalla() {
        inv.agregarProducto("Teclado", 50.00, 2, "Accesorios");
        assertThrows(IllegalArgumentException.class,
                () -> inv.vender("Teclado", 5));
    }

    @Test
    @DisplayName("Valor total de inventario vacío es 0")
    void testValorInventarioVacio() {
        assertEquals(0.0, inv.valorTotal(), 0.001);
    }

    @Test
    @DisplayName("Agregar producto duplicado lanza excepción")
    void testAgregarProductoDuplicado() {
        inv.agregarProducto("Mouse", 25.00, 10, "Accesorios");
        assertThrows(IllegalArgumentException.class,
                () -> inv.agregarProducto("Mouse", 30.00, 5, "Accesorios"));
    }

    @Test
    @DisplayName("Descuento del 50% reduce precio a la mitad")
    void testDescuento50Porciento() {
        inv.agregarProducto("TV", 1000.00, 5, "Electronica");
        inv.aplicarDescuento("Electronica", 50.0);
        assertEquals(2500.0, inv.valorTotal(), 0.01);
    }

    // === PRUEBAS ADICIONALES (CASOS BORDE IDENTIFICADOS) ===

    @Test
    @DisplayName("Agregar producto con precio 0 lanza excepción")
    void testPrecioCeroFalla() {
        assertThrows(IllegalArgumentException.class,
                () -> inv.agregarProducto("A", 0.0, 5, "Cat"));
    }

    @Test
    @DisplayName("Agregar producto con precio negativo lanza excepción")
    void testPrecioNegativoFalla() {
        assertThrows(IllegalArgumentException.class,
                () -> inv.agregarProducto("A", -10.0, 5, "Cat"));
    }

    @Test
    @DisplayName("Agregar producto con cantidad negativa lanza excepción")
    void testCantidadNegativaFalla() {
        assertThrows(IllegalArgumentException.class,
                () -> inv.agregarProducto("A", 10.0, -5, "Cat"));
    }

    @Test
    @DisplayName("Vender producto inexistente lanza excepción")
    void testVenderProductoInexistente() {
        assertThrows(IllegalArgumentException.class,
                () -> inv.vender("NoExiste", 1));
    }

    @Test
    @DisplayName("Reponer incrementa correctamente el stock")
    void testReponerIncrementaStock() {
        inv.agregarProducto("Libro", 20.0, 5, "Educacion");
        inv.restock("Libro", 3);
        assertEquals(8, inv.consultarStock("Libro"));
    }

    @Test
    @DisplayName("Reponer con cantidad negativa lanza excepción")
    void testReponerCantidadNegativa() {
        inv.agregarProducto("Libro", 20.0, 5, "Educacion");
        assertThrows(IllegalArgumentException.class,
                () -> inv.restock("Libro", -2));
    }

    @Test
    @DisplayName("Consultar stock de producto inexistente lanza excepción")
    void testConsultarProductoInexistente() {
        assertThrows(IllegalArgumentException.class,
                () -> inv.consultarStock("Fantasma"));
    }

    @Test
    @DisplayName("Obtener productos con stock bajo usando umbral")
    void testStockBajo() {

        inv = new Inventario(5); // definir umbral aquí

        inv.agregarProducto("A", 10, 2, "Cat");
        inv.agregarProducto("B", 10, 10, "Cat");

        List<?> bajos = inv.productosStockBajo();
        assertEquals(1, bajos.size());
    }

    @Test
    @DisplayName("Umbral negativo lanza excepción en constructor")
    void testUmbralNegativo() {
        assertThrows(IllegalArgumentException.class,
        () -> new Inventario(-1));
    }

    @Test
    @DisplayName("Descuento fuera de rango lanza excepción")
    void testDescuentoFueraDeRango() {
        inv.agregarProducto("TV", 1000.00, 5, "Electronica");
        assertThrows(IllegalArgumentException.class,
                () -> inv.aplicarDescuento("Electronica", 60.0));
    }

    @Test
    @DisplayName("Aplicar descuento 0% no cambia valor total")
    void testDescuentoCero() {
        inv.agregarProducto("TV", 100.0, 2, "Electronica");
        inv.aplicarDescuento("Electronica", 0.0);
        assertEquals(200.0, inv.valorTotal(), 0.01);
    }

    @Test
    @DisplayName("Valor total con múltiples productos")
    void testValorTotalMultiple() {
        inv.agregarProducto("A", 10.0, 2, "C1");
        inv.agregarProducto("B", 5.0, 4, "C2");
        assertEquals(40.0, inv.valorTotal(), 0.01);
    }

    @Test
    @DisplayName("Inventario con un solo producto")
    void testInventarioUnProducto() {
        inv.agregarProducto("Unico", 15.0, 1, "Solo");
        assertEquals(15.0, inv.valorTotal(), 0.01);
    }
}