package visuales_fx_taller;

public class Propietario {
    private String nombreCompleto;
    private String telefono;
    private String direccion;

    public Propietario(String nombreCompleto, String telefono, String direccion) {
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "Propietario: " + nombreCompleto + " - Tel: " + telefono + " - Dir: " + direccion;
    }

    // Getters y Setters
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
}
