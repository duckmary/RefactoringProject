import java.util.ArrayList;

public class Pedido {

    // --- Variables de clase ---
    private static final double TASA_IVA = 0.21;

    // --- Atributos ---
    private Cliente cliente;
    private ArrayList<Producto> productos;

    // --- Constructor ---
    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.productos = new ArrayList<>();
    }

    // --- Métodos públicos ---
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public double calcularTotalNeto() {
        double total = 0;

        for (Producto p : productos) {
            total += p.getPrecio();
        }

        if (total > 3000) {
            total *= 0.95; // Descuento del 5%
        }

        return total;
    }

    public double calcularTotalConIVA() {
        double neto = calcularTotalNeto();
        return neto + (neto * TASA_IVA);
    }

    public Cliente getCliente() {
        return cliente;
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

}
