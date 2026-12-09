package RecomendacionAudiovisual;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class RecomendacionTest {
    private Usuario crearUsuario() {
        Usuario usuario = new Usuario("U1", "Ana", 20);
        usuario.setPreferencias(new Preferencias("Ciencia ficción", "Película", 100, 4.0));
        return usuario;
    }
    @Test
    void todosLosCriteriosSumanCien() {
        // Arrange
        ContenidoAudiovisual contenido = new Pelicula("1", "Planeta", "Ciencia ficción", 14, 4.2, 90);
        // Act
        int puntaje = new EstrategiaPersonalizada().calcularPuntaje(contenido, crearUsuario().getPreferencias());
        // Assert
        assertEquals(100, puntaje);
    }
    @Test
    void soloGeneroSumaCuarenta() {
        // Arrange
        ContenidoAudiovisual contenido = new Documental("1", "Espacio", "Ciencia ficción", 7, 3.0, 150, "Estrellas");
        // Act
        int puntaje = new EstrategiaPersonalizada().calcularPuntaje(contenido, crearUsuario().getPreferencias());
        // Assert
        assertEquals(40, puntaje);
    }
    @Test
    void soloTiempoSumaCincuenta() {
        ContenidoAudiovisual contenido = new Documental("1", "Mar", "Naturaleza", 7, 3.0, 50, "Peces");
        int puntaje = new EstrategiaTiempo().calcularPuntaje(contenido, crearUsuario().getPreferencias());
        assertEquals(50, puntaje);
    }
    @Test
    void excluyePorEdad() {
        Usuario usuario = new Usuario("U1", "Ana", 7);
        usuario.setPreferencias(crearUsuario().getPreferencias());
        ArrayList<Recomendacion> resultado = new Recomendador().generarRecomendaciones(
                usuario, DatosIniciales.crearCatalogo(), new EstrategiaPersonalizada());
        assertEquals(2, resultado.size());
        for (Recomendacion recomendacion : resultado) {
            assertTrue(recomendacion.getContenido().getEdadMinima() <= 7);
        }
        assertFalse(usuario.marcarComoVisto(new Pelicula("P", "Adultos", "Drama", 18, 4, 60)));
    }
    @Test
    void excluyeContenidoVisto() {
        Usuario usuario = crearUsuario();
        Catalogo catalogo = DatosIniciales.crearCatalogo();
        usuario.marcarComoVisto(catalogo.buscarContenido("04"));
        ArrayList<Recomendacion> resultado = new Recomendador().generarRecomendaciones(usuario, catalogo, new EstrategiaPersonalizada());
        assertEquals(5, resultado.size());
        for (Recomendacion recomendacion : resultado) {
            assertFalse(recomendacion.getContenido().getIdentificador().equals("04"));
        }
    }
    @Test
    void desempataPorValoracion() {
        Catalogo catalogo = new Catalogo();
        catalogo.agregarContenido(new Pelicula("1", "Primera", "Drama", 7, 4.1, 90));
        catalogo.agregarContenido(new Pelicula("2", "Segunda", "Drama", 7, 4.9, 90));
        ArrayList<Recomendacion> resultado = new Recomendador().generarRecomendaciones(crearUsuario(), catalogo, new EstrategiaPersonalizada());
        assertEquals("2", resultado.get(0).getContenido().getIdentificador());
        assertEquals("1", resultado.get(1).getContenido().getIdentificador());
    }
    @Test
    void empateCompletoConservaOrdenOriginal() {
        Catalogo catalogo = new Catalogo();
        catalogo.agregarContenido(new Pelicula("1", "Primera", "Drama", 7, 4.5, 90));
        catalogo.agregarContenido(new Pelicula("2", "Segunda", "Drama", 7, 4.5, 90));
        catalogo.agregarContenido(new Pelicula("3", "Tercera", "Ciencia ficción", 7, 4.5, 90));
        ArrayList<Recomendacion> resultado = new Recomendador().generarRecomendaciones(crearUsuario(), catalogo, new EstrategiaPersonalizada());
        assertEquals("3", resultado.get(0).getContenido().getIdentificador());
        assertEquals("1", resultado.get(1).getContenido().getIdentificador());
        assertEquals("2", resultado.get(2).getContenido().getIdentificador());
    }
    @Test
    void historialVacioTieneCeros() {
        Usuario usuario = crearUsuario();
        assertEquals(0, usuario.calcularMinutosTotales());
        assertEquals(0.0, usuario.calcularPromedioValoracion());
        assertEquals(0, usuario.contarVistos());
        assertEquals(0, usuario.contarPorTipo("Película"));
        assertEquals(0, usuario.contarPorTipo("Serie"));
        assertEquals(0, usuario.contarPorTipo("Documental"));
        assertTrue(usuario.obtenerGenerosMasVistos().isEmpty());
    }
    @Test
    void sumaCientoCincuentaMinutos() {
        Usuario usuario = crearUsuario();
        Catalogo catalogo = DatosIniciales.crearCatalogo();
        usuario.marcarComoVisto(catalogo.buscarContenido("04"));
        usuario.marcarComoVisto(catalogo.buscarContenido("03"));
        assertEquals(150, usuario.calcularMinutosTotales());
        assertEquals(4.45, usuario.calcularPromedioValoracion(), 0.001);
        assertEquals(1, usuario.contarPorTipo("Película"));
        assertEquals(1, usuario.contarPorTipo("Documental"));
    }
    @Test
    void rechazaVisualizacionDuplicada() {
        Usuario usuario = crearUsuario();
        ContenidoAudiovisual contenido = DatosIniciales.crearCatalogo().buscarContenido("04");
        assertTrue(usuario.marcarComoVisto(contenido));
        assertFalse(usuario.marcarComoVisto(contenido));
        assertEquals(1, usuario.contarVistos());
    }
    @Test
    void coincideConEjemploCompleto() {
        ArrayList<Recomendacion> resultado = new Recomendador().generarRecomendaciones(
                crearUsuario(), DatosIniciales.crearCatalogo(), new EstrategiaPersonalizada());
        assertEquals(6, resultado.size());
        assertEquals("04", resultado.get(0).getContenido().getIdentificador());
        assertEquals(100, resultado.get(0).getPuntaje());
        assertEquals("01", resultado.get(1).getContenido().getIdentificador());
        assertEquals(80, resultado.get(1).getPuntaje());
        assertEquals("06", resultado.get(2).getContenido().getIdentificador());
        assertEquals(75, resultado.get(2).getPuntaje());
        assertEquals("03", resultado.get(3).getContenido().getIdentificador());
        assertEquals(35, resultado.get(3).getPuntaje());
        assertEquals("05", resultado.get(4).getContenido().getIdentificador());
        assertEquals(35, resultado.get(4).getPuntaje());
        assertEquals("02", resultado.get(5).getContenido().getIdentificador());
        assertEquals(35, resultado.get(5).getPuntaje());
    }
    @Test
    void tiempoYValoracionNoExcluyenContenido() {
        Usuario usuario = crearUsuario();
        usuario.setPreferencias(new Preferencias("Drama", "Serie", 1, 5));
        ArrayList<Recomendacion> resultado = new Recomendador().generarRecomendaciones(
                usuario, DatosIniciales.crearCatalogo(), new EstrategiaTiempo());
        assertEquals(6, resultado.size());
        assertEquals(0, resultado.get(5).getPuntaje());
    }
    @Test
    void sinPreferenciasOCatalogoVacioNoRecomienda() {
        Recomendador recomendador = new Recomendador();
        assertTrue(recomendador.generarRecomendaciones(new Usuario("1", "Ana", 20),
                DatosIniciales.crearCatalogo(), new EstrategiaPersonalizada()).isEmpty());
        assertTrue(recomendador.generarRecomendaciones(crearUsuario(), new Catalogo(), new EstrategiaTiempo()).isEmpty());
    }
    @Test
    void registraUsuariosYValidaPreferencias() {
        Plataforma plataforma = new Plataforma(DatosIniciales.crearCatalogo());
        assertFalse(plataforma.registrarUsuario("U1", "Ana", -1));
        assertFalse(plataforma.registrarUsuario("U1", "Ana", 121));
        assertFalse(plataforma.registrarUsuario(" ", "Ana", 20));
        assertTrue(plataforma.registrarUsuario("U1", "Ana", 20));
        assertFalse(plataforma.registrarUsuario("u1", "Otra", 20));
        assertFalse(plataforma.configurarPreferencias("no existe", "Drama", "Serie", 100, 4));
        assertFalse(plataforma.configurarPreferencias("U1", "Inventado", "Serie", 100, 4));
        assertFalse(plataforma.configurarPreferencias("U1", "Drama", "Inventado", 100, 4));
        assertFalse(plataforma.configurarPreferencias("U1", "Drama", "Serie", 0, 4));
        assertFalse(plataforma.configurarPreferencias("U1", "Drama", "Serie", -1, 4));
        assertFalse(plataforma.configurarPreferencias("U1", "Drama", "Serie", 100, 0));
        assertFalse(plataforma.configurarPreferencias("U1", "Drama", "Serie", 100, 6));
        assertFalse(plataforma.configurarPreferencias("U1", "Drama", "Serie", 100, Double.NaN));
        assertTrue(plataforma.configurarPreferencias("U1", "Drama", "Serie", 100, 4));
        assertTrue(plataforma.configurarPreferencias("U1", "Naturaleza", "Documental", 60, 5));
        assertEquals("Naturaleza", plataforma.buscarUsuario("U1").getPreferencias().getGeneroFavorito());
    }
    @Test
    void muestraTodosLosGenerosEmpatados() {
        Usuario usuario = crearUsuario();
        Catalogo catalogo = DatosIniciales.crearCatalogo();
        usuario.marcarComoVisto(catalogo.buscarContenido("04"));
        usuario.marcarComoVisto(catalogo.buscarContenido("03"));
        assertEquals(2, usuario.obtenerGenerosMasVistos().size());
        assertTrue(usuario.obtenerGenerosMasVistos().contains("Ciencia ficción"));
        assertTrue(usuario.obtenerGenerosMasVistos().contains("Naturaleza"));
        usuario.marcarComoVisto(catalogo.buscarContenido("06"));
        assertEquals(1, usuario.obtenerGenerosMasVistos().size());
        assertEquals("Ciencia ficción", usuario.obtenerGenerosMasVistos().get(0));
    }
    @Test
    void serieCuentaUnEpisodioYRegistrosSonPropios() {
        Usuario primero = crearUsuario();
        Usuario segundo = crearUsuario();
        ContenidoAudiovisual serie = DatosIniciales.crearCatalogo().buscarContenido("02");
        primero.marcarComoVisto(serie);
        segundo.marcarComoVisto(serie);
        assertEquals(45, primero.calcularMinutosTotales());
        assertEquals(1, primero.contarPorTipo("Serie"));
        assertFalse(primero.listarHistorial().get(0) == segundo.listarHistorial().get(0));
        primero.listarHistorial().clear();
        assertEquals(1, primero.contarVistos());
    }
}
