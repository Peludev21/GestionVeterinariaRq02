package co.edu.uniquindio.poo.model;

public class Mascota {
    private String nombreMascota;
    private String TipoDeAnimal;
    private String raza;
    private String numeroDeIdentificacion;
    private int edad;
    private Propietario propietario;

    public Mascota(String nombreMascota, String tipoDeAnimal, String raza, String numeroDeIdentificacion, int edad, Propietario propietario) {
        this.nombreMascota = nombreMascota;
        this.TipoDeAnimal = tipoDeAnimal;
        this.raza = raza;
        this.numeroDeIdentificacion = numeroDeIdentificacion;
        this.edad = edad;
        this.propietario = propietario;
    }

    public String getNombreMascota() {
        return nombreMascota;
    }

    public String getTipoDeAnimal() {
        return TipoDeAnimal;
    }

    public String getRaza() {
        return raza;
    }

    public String getNumeroDeIdentificacion() {
        return numeroDeIdentificacion;
    }

    public int getEdad() {
        return edad;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setNombreMascota(String nombreMascota) {
        this.nombreMascota = nombreMascota;
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
    }

    @Override
    public String toString() {
        return "Mascota{" +
                "nombreMascota='" + nombreMascota + '\'' +
                ", TipoDeAnimal='" + TipoDeAnimal + '\'' +
                ", raza='" + raza + '\'' +
                ", numeroDeIdentificacion='" + numeroDeIdentificacion + '\'' +
                ", edad=" + edad +
                ", propietario=" + propietario +
                '}';
    }
}