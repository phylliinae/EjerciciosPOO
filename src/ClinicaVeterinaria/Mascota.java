package ClinicaVeterinaria;

public class Mascota {
    private String identificador;
    private String nombre;
    private String especie;
    private int edad;
    private Propietario propietario;

    public Mascota(String identificador, String nombre, String especie, int edad, Propietario propietario) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.propietario = propietario;
    }
    public String getIdentificador() { return identificador; }
    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public int getEdad() { return edad; }
    public Propietario getPropietario() { return propietario; }
    public void setEdad(int edad) {
        if (edad >= 0) { this.edad = edad; }
    }
}
