import java.util.ArrayList;
import java.util.List;

/**
 * ARCHIVO: SistemaInventario.java
 * PROPÓSITO: Clase ejecutable principal que demuestra el polimorfismo dinámico
 * iterando una lista tipada con la superclase abstracta Producto.
 */
public class SistemaInventario {
    public static void main(String[] args) {
        System.out.println("=====================================================================");
        System.out.println("       SISTEMA DE GESTIÓN DE INVENTARIOS - DEMOSTRACIÓN POO          ");
        System.out.println("=====================================================================");

        // Colección polimórfica que almacena distintas subclases de Producto
        List<Producto> catalogo = new ArrayList<>();
        catalogo.add(new Electronico("ELEC-001", "Laptop Pro 15", 18000.00, 4, "Dell", 24));
        catalogo.add(new Alimento("ALIM-010", "Leche Entera 1L", 28.50, 12, "2026-12-10", true));
        catalogo.add(new Ropa("ROPA-105", "Chamarra Térmica", 1200.00, 8, "L", "Poliéster Impermeable"));

        double valorTotalAlmacen = 0.0;

        // Invocación polimórfica uniforme
        for (Producto item : catalogo) {
            item.mostrarDetalleProducto();
            if (item.necesitaReabastecimiento()) {
                System.out.println("   >>> ALERTA DE STOCK: Nivel inferior al mínimo permitido.");
            }
            System.out.println("---------------------------------------------------------------------");
            valorTotalAlmacen += item.getValorTotalInventario();
        }

        System.out.printf("VALUACIÓN GLOBAL DEL INVENTARIO: $%.2f MXN", valorTotalAlmacen);

        // Prueba de contratos de la interfaz Inventariable
        System.out.println("--- Registro de Movimientos en Almacén ---");
        catalogo.get(0).registrarEntrada(3);
        catalogo.get(2).registrarSalida(5);
    }
}
