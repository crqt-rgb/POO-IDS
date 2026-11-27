/**
 * ARCHIVO: Electronico.java
 * PROPÓSITO: Subclase derivada de Producto que incorpora reglas fiscales (16% IVA)
 * y cargos adicionales por cobertura de garantía extendida.
 */
public class Electronico extends Producto {
    private String marca;
    private int garantiaMeses;

    public Electronico(String codigo, String nombre, double precioBase, int stock, String marca, int garantiaMeses) {
        super(codigo, nombre, precioBase, stock); // Reutilización del constructor base
        this.marca = marca;
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public double calcularPrecioFinal() {
        double precioConIva = this.precioBase * 1.16;
        if (this.garantiaMeses > 12) {
            precioConIva += 250.0; // Cargo por garantía extendida mayor a un año
        }
        return Math.round(precioConIva * 100.0) / 100.0;
    }

    @Override
    public void mostrarDetalleProducto() {
        System.out.println("[ELECTRÓNICO] SKU: " + codigo + " | " + nombre + " (" + marca + ")");
        System.out.println("   Garantía: " + garantiaMeses + " meses | Precio Final (c/IVA): $" + calcularPrecioFinal());
        System.out.println("   Existencias: " + stock + " uds. | Valor Total: $" + getValorTotalInventario());
    }
}
