package RecomendacionAudiovisual;

import java.util.ArrayList;

public class Usuario {
    private String identificador;
    private String nombre;
    private int edad;
    private Preferencias preferencias;
    private ArrayList<RegistroVisualizacion> historial = new ArrayList<>();

    public Usuario(String identificador, String nombre, int edad) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.edad = edad;
    }
    public String getIdentificador() {
        return identificador;
    }
    public String getNombre() {
        return nombre;
    }
    public int getEdad() {
        return edad;
    }
    public Preferencias getPreferencias() {
        return preferencias;
    }
    public void setPreferencias(Preferencias preferencias) {
        this.preferencias = preferencias;
    }
    public boolean tienePreferencias() {
        return preferencias != null;
    }
    public ArrayList<RegistroVisualizacion> listarHistorial() {
        return new ArrayList<>(historial);
    }
    public boolean haVisto(ContenidoAudiovisual contenido) {
        for (RegistroVisualizacion registro : historial) {
            if (registro.getContenido().getIdentificador().equalsIgnoreCase(contenido.getIdentificador())) {
                return true;
            }
        }
        return false;
    }
    public boolean marcarComoVisto(ContenidoAudiovisual contenido) {
        if (contenido == null) {
            return false;
        }
        if (edad < contenido.getEdadMinima()) {
            return false;
        }
        if (haVisto(contenido)) {
            return false;
        }
        // Cada usuario crea sus propios registros; no recibe registros ajenos.
        historial.add(new RegistroVisualizacion(contenido));
        return true;
    }
    public int contarVistos() {
        return historial.size();
    }
    public int contarPorTipo(String tipo) {
        int cantidad = 0;
        for (RegistroVisualizacion registro : historial) {
            if (registro.getContenido().getTipo().equalsIgnoreCase(tipo)) {
                cantidad++;
            }
        }
        return cantidad;
    }
    public long calcularMinutosTotales() {
        long minutos = 0;
        for (RegistroVisualizacion registro : historial) {
            minutos += registro.getContenido().getDuracion();
        }
        return minutos;
    }
    public double calcularPromedioValoracion() {
        if (historial.isEmpty()) {
            return 0;
        }
        double suma = 0;
        for (RegistroVisualizacion registro : historial) {
            suma += registro.getContenido().getValoracion();
        }
        return suma / historial.size();
    }
    private int contarPorGenero(String genero) {
        int cantidad = 0;
        for (RegistroVisualizacion registro : historial) {
            if (registro.getContenido().getGenero().equalsIgnoreCase(genero)) {
                cantidad++;
            }
        }
        return cantidad;
    }
    public ArrayList<String> obtenerGenerosMasVistos() {
        ArrayList<String> resultado = new ArrayList<>();
        int mayorCantidad = 0;
        for (RegistroVisualizacion registro : historial) {
            String genero = registro.getContenido().getGenero();
            int cantidad = contarPorGenero(genero);
            if (cantidad > mayorCantidad) {
                resultado.clear();
                mayorCantidad = cantidad;
            }
            if (cantidad == mayorCantidad) {
                if (!resultado.contains(genero)) {
                    resultado.add(genero);
                }
            }
        }
        return resultado;
    }
}
