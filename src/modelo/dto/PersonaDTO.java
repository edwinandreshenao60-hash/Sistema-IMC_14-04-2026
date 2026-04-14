package modelo.dto;

public class PersonaDTO {

    private String nombre;
    private int    edad;
    private double peso;
    private double estatura;
    private double imc;
    private String clasificacion;

    public PersonaDTO() {
    }

    public PersonaDTO(String nombre, int edad, double peso, double estatura,
                      double imc, String clasificacion) {
        this.nombre        = nombre;
        this.edad          = edad;
        this.peso          = peso;
        this.estatura      = estatura;
        this.imc           = imc;
        this.clasificacion = clasificacion;
    }

    public String getNombre()        { return nombre; }
    public int    getEdad()          { return edad; }
    public double getPeso()          { return peso; }
    public double getEstatura()      { return estatura; }
    public double getImc()           { return imc; }
    public String getClasificacion() { return clasificacion; }

    public void setNombre(String nombre)               { this.nombre        = nombre; }
    public void setEdad(int edad)                      { this.edad          = edad; }
    public void setPeso(double peso)                   { this.peso          = peso; }
    public void setEstatura(double estatura)           { this.estatura      = estatura; }
    public void setImc(double imc)                     { this.imc           = imc; }
    public void setClasificacion(String clasificacion) { this.clasificacion = clasificacion; }

    @Override
    public String toString() {
        return "PersonaDTO [nombre=" + nombre + ", edad=" + edad
             + ", peso=" + peso + ", estatura=" + estatura
             + ", imc=" + imc + ", clasificacion=" + clasificacion + "]";
    }
}