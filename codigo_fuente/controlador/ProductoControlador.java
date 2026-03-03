package controlador;

import modelo.Producto;
import modelo.estrategia.DescuentoStrategy;
import vista.ProductoVista;

public class ProductoControlador {
    private Producto modelo;
    private ProductoVista vista;

    public ProductoControlador(Producto modelo, ProductoVista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void setEstrategiaDescuento(DescuentoStrategy estrategia) {
        modelo.setEstrategiaDescuento(estrategia);
    }

    public void actualizarVista() {
        vista.mostrarDetallesProducto(modelo.getNombre(), modelo.getPrecioBase(), modelo.calcularPrecioFinal());
    }

    public void mostrarMensaje(String mensaje) {
        vista.mostrarMensaje(mensaje);
    }
}
