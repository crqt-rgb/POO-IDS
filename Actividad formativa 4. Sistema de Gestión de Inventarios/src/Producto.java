/**
 * ARCHIVO: Producto.java
 * PROPÓSITO: Clase abstracta base que modela las propiedades comunes de cualquier
 * mercancía e implementa los métodos operativos de la interfaz Inventariable.
 */
public abstract class Producto implements Inventariable {
    protected String codigo;
    protected String nombre;
    protected double precioBase;
    protected int stock;

    public Producto(String codigo, String nombre, double precioBase, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.stock = stock;
        }
    @Override
    public void registrarEntrada(int cantidad) {
        if (cantidad > 0) {
            this.stock += cantidad;
            System.out.println("   [+] Entrada registrada: +" + cantidad + " uds. de " + this.nombre);
        }
    }

    @Override
    public boolean registrarSalida(int cantidad) {
        if (cantidad > 0 && this.stock >= cantidad) {
            this.stock -= cantidad;
            System.out.println("   [-] Salida registrada: -" + cantidad + " uds. de " + this.nombre);
            return true;
        }
        System.out.println("   [!] Error: Stock insuficiente para " + this.nombre);
        return false;
    }

    @Override
    public boolean necesitaReabastecimiento() {
        return this.stock < 5; // Umbral crítico estándar
    }

    // Método concreto que invoca polimórficamente a calcularPrecioFinal()
    public double getValorTotalInventario() {
        return Math.round((calcularPrecioFinal() * this.stock) * 100.0) / 100.0;
    }

    // Métodos abstractos que obligan a la especialización en subclases
    public abstract double calcularPrecioFinal();
    public abstract void mostrarDetalleProducto();
}
