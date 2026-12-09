package RecomendacionAudiovisual;

import java.util.ArrayList;

public class Plataforma {
    private Catalogo catalogo;
    private ArrayList<Usuario> usuarios = new ArrayList<>();

    public Plataforma(Catalogo catalogo) {
        this.catalogo = catalogo;
    }
    public Catalogo getCatalogo() {
        return catalogo;
    }
    public Usuario buscarUsuario(String identificador) {
        for (Usuario usuario : usuarios) {
            if (usuario.getIdentificador().equalsIgnoreCase(identificador)) {
                return usuario;
            }
        }
        return null;
    }
    public boolean registrarUsuario(String identificador, String nombre, int edad) {
        if (identificador == null || nombre == null) {
            return false;
        }
        if (identificador.isBlank() || nombre.isBlank()) {
            return false;
        }
        if (edad < 0 || edad > 120) {
            return false;
        }
        identificador = identificador.trim();
        if (buscarUsuario(identificador) != null) {
            return false;
        }
        usuarios.add(new Usuario(identificador, nombre.trim(), edad));
        return true;
    }
    public boolean configurarPreferencias(String identificador, String genero, String tipo, int tiempo, double valoracion) {
        Usuario usuario = buscarUsuario(identificador);
        if (usuario == null) {
            return false;
        }
        if (!catalogo.listarGeneros().contains(genero)) {
            return false;
        }
        if (!catalogo.listarTipos().contains(tipo)) {
            return false;
        }
        if (tiempo <= 0) {
            return false;
        }
        if (!(valoracion >= 1 && valoracion <= 5)) {
            return false;
        }
        usuario.setPreferencias(new Preferencias(genero, tipo, tiempo, valoracion));
        return true;
    }
}
