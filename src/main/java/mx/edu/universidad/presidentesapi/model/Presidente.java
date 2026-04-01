package mx.edu.universidad.presidentesapi.model;

/**
 * Clase modelo que representa a un Presidente de México.
 * Contiene los atributos principales de cada mandatario.
 */
public class Presidente {

    private int id;
    private String nombre;
    private String apellidos;
    private int periodoInicio;
    private int periodoFin;
    private String partido;
    private String lugarNacimiento;
    private String curiosidad;

    // ─── Constructor vacío ───────────────────────────────────────────────────
    public Presidente() {}

    // ─── Constructor completo ────────────────────────────────────────────────
    public Presidente(int id, String nombre, String apellidos,
                    int periodoInicio, int periodoFin,
                    String partido, String lugarNacimiento, String curiosidad) {
        this.id             = id;
        this.nombre         = nombre;
        this.apellidos      = apellidos;
        this.periodoInicio  = periodoInicio;
        this.periodoFin     = periodoFin;
        this.partido        = partido;
        this.lugarNacimiento = lugarNacimiento;
        this.curiosidad     = curiosidad;
    }

    // ─── Getters y Setters ───────────────────────────────────────────────────
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public int getPeriodoInicio() { return periodoInicio; }
    public void setPeriodoInicio(int periodoInicio) { this.periodoInicio = periodoInicio; }

    public int getPeriodoFin() { return periodoFin; }
    public void setPeriodoFin(int periodoFin) { this.periodoFin = periodoFin; }

    public String getPartido() { return partido; }
    public void setPartido(String partido) { this.partido = partido; }

    public String getLugarNacimiento() { return lugarNacimiento; }
    public void setLugarNacimiento(String lugarNacimiento) { this.lugarNacimiento = lugarNacimiento; }

    public String getCuriosidad() { return curiosidad; }
    public void setCuriosidad(String curiosidad) { this.curiosidad = curiosidad; }

    @Override
    public String toString() {
        return "Presidente{id=" + id + ", nombre='" + nombre + " " + apellidos +
            "', periodo=" + periodoInicio + "-" + periodoFin + "}";
    }
}