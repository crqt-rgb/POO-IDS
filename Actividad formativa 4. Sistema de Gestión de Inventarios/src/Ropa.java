/**
 * ARCHIVO: Ropa.java
 * PROPÓSITO: Subclase derivada de Producto para artículos textiles gravados con IVA estándar.
 */
public class Ropa extends Producto {
    private String talla;
    private String material;

    public Ropa(String codigo, String nombre, double precioBase, int stock, String talla, String material) {
        super(codigo, nombre, precioBase, stock);
        this.talla = talla;
        this.material = material;
    }

    @Override
    public double calcularPrecioFinal() {
        return Math.round((this.precioBase * 1.16) * 100.0) / 100.0;
    }

    @Override
    public void mostrarDetalleProducto() {
        System.out.println("[ROPA]        SKU: " + codigo + " | " + nombre + " | Talla: " + talla + " (" + material + ")");
        System.out.println("   Precio Final (c/IVA): $" + calcularPrecioFinal());
        System.out.println("   Existencias: " + stock + " uds. | Valor Total: $" + getValorTotalInventario());
    }
}
