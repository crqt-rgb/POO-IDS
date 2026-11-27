/**
 * ARCHIVO: Alimento.java
 * PROPÓSITO: Subclase derivada de Producto para bienes de consumo exentos de IVA,
 * con descuento por caducidad próxima y umbral de reabastecimiento elevado.
 */
public class Alimento extends Producto {
    private String fechaCaducidad;
    private boolean esPerecedero;

    public Alimento(String codigo, String nombre, double precioBase, int stock, String fechaCaducidad, boolean esPerecedero) {
        super(codigo, nombre, precioBase, stock);
        this.fechaCaducidad = fechaCaducidad;
        this.esPerecedero = esPerecedero;
    }

    @Override
    public double calcularPrecioFinal() {
        double precio = this.esPerecedero ? (this.precioBase * 0.90) : this.precioBase;
        return Math.round(precio * 100.0) / 100.0;
    }

    @Override
    public boolean necesitaReabastecimiento() {
        return this.stock < 15; // Los alimentos requieren mayor margen de seguridad en almacén
    }

    @Override
    public void mostrarDetalleProducto() {
        System.out.println("[ALIMENTO]    SKU: " + codigo + " | " + nombre + " | Caduca: " + fechaCaducidad);
        System.out.println("   Perecedero: " + (esPerecedero ? "Sí (-10% desc.)" : "No") + " | Precio Final: $" + calcularPrecioFinal());
        System.out.println("   Existencias: " + stock + " uds. | Valor Total: $" + getValorTotalInventario());
    }
}
