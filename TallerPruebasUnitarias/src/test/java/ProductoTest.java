import org.example.Producto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {
    Producto producto = new Producto("Mango", 23000, 10);

    @Test
    void precioProducto(){
        assertEquals(2000.0, producto.getPrecio());
    }

    @Test
    void stockMayorACero(){
        assertTrue(producto.estaDisponible());
    }
    @Test
    void stockIgualAcero(){
        assertFalse(producto.estaDisponible());
    }

    @Test
    void reducirStock() {
        IllegalArgumentException ex= assertThrows(
                IllegalArgumentException.class,
                () -> producto.reducirStock(25)
        );
        assertEquals("Stock insuficiente", ex.getMessage());
    }

    @Test
    void productoPrecioNegativo(){
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new Producto("Papas", -2000, 20)
        );
        assertEquals("El precio no puede ser negativo", ex.getMessage());
    }

    @Test
    void stockPrecioNegativo(){
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new Producto("Papas", 2000, -20)
        );
        assertEquals("El stock no puede ser negativo", ex.getMessage());
    }

}
