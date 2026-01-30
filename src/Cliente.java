public class Cliente {

    // --- Atributos ---
    private String nombre;
    private String id;
    private String direccion;

    // --- Constructor ---
    public Cliente(String nombre, String id, String direccion) {
        this.nombre = nombre;
        this.id = id;
        this.direccion = direccion;
    }

    // --- Métodos públicos (getters) ---
    public String getNombre() {
        return nombre;
    }

    public String getId() {
        return id;
    }

    public String getDireccion() {
        return direccion;
    }
}
