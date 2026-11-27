/**
 * ARCHIVO: Inventariable.java
 * PROPÓSITO: Interfaz que establece el contrato estándar de operaciones logísticas
 * que todo artículo del inventario debe soportar de manera uniforme.
 */
public interface Inventariable {
    void registrarEntrada(int cantidad);
    boolean registrarSalida(int cantidad);
    boolean necesitaReabastecimiento();
}
