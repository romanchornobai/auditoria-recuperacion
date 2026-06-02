package examen.chornobai.roman.beans;

public class CentroForense {
    private int id;
    private String nombre;
    private String pais;
    private String nivelSeguridad;

    public CentroForense() {}

    public CentroForense(int id, String nombre, String pais, String nivelSeguridad) {
        this.id = id;
        this.nombre = nombre;
        this.pais = pais;
        this.nivelSeguridad = nivelSeguridad;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }
    public String getNivelSeguridad() { return nivelSeguridad; }
    public void setNivelSeguridad(String nivelSeguridad) { this.nivelSeguridad = nivelSeguridad; }
}
