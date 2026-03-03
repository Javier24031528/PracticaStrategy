package vista;

import modelo.Producto;

public class ProductoVista {
    public void mostrarDetallesProducto(String nombre, double precioBase, double precioFinal) {
        System.out.println("Producto: " + nombre);
        System.out.println("   Precio base: $" + precioBase);
        System.out.println("   Precio final: $" + precioFinal);
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
