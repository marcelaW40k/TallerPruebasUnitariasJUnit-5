import org.example.Carrito;
import org.example.Producto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CarritoTest {


    @Test
    void carritoVacio(){
        Carrito carrito = new Carrito();
        assertTrue(carrito.estaVacio());
    }

    @Test
    void agregarProdcuto(){
        Carrito carrito = new Carrito();
        Producto producto = new Producto("Banana", 5000, 2);
        carrito.agregar(producto);
        assertEquals(1, carrito.cantidadDeProductos());
    }

    @Test
    void totalCarrito(){
        Carrito carrito = new Carrito();
        Producto producto1 = new Producto("Banana", 5000, 2);
        Producto producto2 = new Producto("Arandanos", 3000, 3);
        carrito.agregar(producto1);
        carrito.agregar(producto2);
        assertEquals(8000, carrito.calcularTotal());
    }

    @Test
    void  alMenosUnProducto(){
        Carrito carrito = new Carrito();
        Producto producto = new Producto("Banana", 5000, 2);
        carrito.agregar(producto);
        assertFalse(carrito.estaVacio());
    }

    @Test
    void totalVacio(){
        Carrito carrito = new Carrito();
        assertEquals(0, carrito.calcularTotal());
    }

}
