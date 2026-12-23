package PromedioEstudiantesSinArreglos;

public class Estudiante {
    private String nombre;
    private String matricula;
    private double nota1;
    private double nota2;
    private double nota3;
    private double promedio;

    public Estudiante(String nombre, String matricula) {
        this.nombre = nombre;
        this.matricula = matricula;
        // El cero indica que todavía no se ingresaron las notas.
        nota1 = 0;
        nota2 = 0;
        nota3 = 0;
        promedio = 0;
    }

    public String getNombre() { return nombre; }
    public String getMatricula() { return matricula; }
    public double getNota1() { return nota1; }
    public double getNota2() { return nota2; }
    public double getNota3() { return nota3; }
    public double getPromedio() { return promedio; }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre.trim();
        }
    }

    public void setMatricula(String matricula) {
        if (matricula != null && !matricula.trim().isEmpty()) {
            this.matricula = matricula.trim();
        }
    }

    public void setNota1(double nota1) {
        if (nota1 >= 1 && nota1 <= 7) {
            this.nota1 = nota1;
            calcProm();
        }
    }

    public void setNota2(double nota2) {
        if (nota2 >= 1 && nota2 <= 7) {
            this.nota2 = nota2;
            calcProm();
        }
    }

    public void setNota3(double nota3) {
        if (nota3 >= 1 && nota3 <= 7) {
            this.nota3 = nota3;
            calcProm();
        }
    }

    public boolean tieneNotas() {
        return nota1 > 0 && nota2 > 0 && nota3 > 0;
    }

    public void actInfoPers(String nombre, String matricula) {
        setNombre(nombre);
        setMatricula(matricula);
    }

    public double calcProm() {
        if (tieneNotas()) {
            promedio = (nota1 + nota2 + nota3) / 3;
        } else {
            promedio = 0;
        }
        return promedio;
    }

    // No hay setPromedio: el promedio depende de las tres notas.
}
