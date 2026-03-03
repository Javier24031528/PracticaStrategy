import modelo.*;
import modelo.estrategia.*;
import vista.ProductoVista;
import controlador.ProductoControlador;

public class Tienda {
    public static void main(String[] args) {
        // Inicializar Vista
        ProductoVista vista = new ProductoVista();

        // 1. Producto Laptop Gamer
        Producto laptopModelo = new Producto("Laptop Gamer", 1500.00);
        ProductoControlador laptopControlador = new ProductoControlador(laptopModelo, vista);

        laptopControlador.mostrarMensaje("1. Detalles del Producto:");
        
        // Sin descuento inicial
        laptopControlador.actualizarVista();

        // Descuento del 20%
        laptopControlador.mostrarMensaje("   Aplicando descuento del 20%...");
        laptopControlador.setEstrategiaDescuento(new DescuentoPorcentaje(20));
        laptopControlador.actualizarVista();

        // Descuento fijo de $200
        laptopControlador.mostrarMensaje("   Aplicando descuento fijo de $200...");
        laptopControlador.setEstrategiaDescuento(new DescuentoFijo(200));
        laptopControlador.actualizarVista();

        // 2. Producto Camisa
        Producto camisaModelo = new Producto("Camisa de Algodón", 50.00);
        ProductoControlador camisaControlador = new ProductoControlador(camisaModelo, vista);

        laptopControlador.mostrarMensaje("\n2. Detalles del Producto:");
        
        // Descuento por temporada
        camisaControlador.mostrarMensaje("   Aplicando descuento de temporada...");
        camisaControlador.setEstrategiaDescuento(new DescuentoTemporada());
        camisaControlador.actualizarVista();
    }
}