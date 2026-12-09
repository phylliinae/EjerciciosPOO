# Ejemplos de programación en Java

Repositorio de ejercicios y aplicaciones de consola para enseñar fundamentos de programación y Programación Orientada a Objetos (POO). Está pensado como material de apoyo para estudiantes que comienzan a programar y para demostraciones del docente durante las clases.

Los ejemplos abarcan desde operaciones, condicionales y ciclos hasta sistemas con varias clases, colecciones de objetos y simulaciones por turnos. Cada ejercicio permite observar cómo un problema se divide en datos, responsabilidades y acciones.

## Características compartidas

- Uso de Java y de la consola para ingresar datos y mostrar resultados.
- Nombres de clases, métodos y variables principalmente en español.
- Ejemplos concretos de situaciones cotidianas y problemas de simulación.
- Validaciones de entrada y reglas propias de cada problema.
- Organización por carpetas y paquetes para mantener separados los ejercicios.
- Código explícito y comentarios de apoyo para facilitar su lectura y explicación.
- Datos almacenados en memoria durante la ejecución en las aplicaciones desarrolladas.

El nivel de complejidad varía: los primeros ejercicios concentran la lógica en programas pequeños; los de POO distribuyen responsabilidades entre objetos. Los conceptos siguientes se trabajan a lo largo del repositorio, pero no necesariamente aparecen todos en cada ejercicio.

## Fundamentos de programación

- Variables y constantes.
- Condicionales `if` y `else`.
- Estructura `switch`.
- Ciclos `for` y `for-each`.
- Ciclos `while` y `do-while`.
- Entrada de datos mediante `Scanner`.
- Acumuladores y contadores.
- Operaciones matemáticas.
- Validaciones básicas.
- Métodos con parámetros.
- Métodos con valores de retorno.
- Arreglos y matrices bidimensionales.
- Generación de números aleatorios.

## Programación orientada a objetos

- Clases y objetos.
- Atributos y métodos.
- Encapsulamiento.
- Constructores.
- Métodos de acceso y modificación: getters y setters.
- Clases abstractas.
- Interfaces.
- Herencia.
- Polimorfismo.
- Sobrescritura de métodos.
- Colecciones de objetos mediante `ArrayList`.
- Enumeraciones para representar estados.
- Separación de responsabilidades entre clases.
- Asociación, agregación, composición, generalización, realización y dependencia.

Estas relaciones permiten explicar cómo los objetos colaboran, cuáles forman parte de otros, cuáles pueden existir independientemente y cómo se comparten o especializan comportamientos.

## Ejercicios disponibles

| Carpeta o grupo | Tema principal |
| --- | --- |
| [Practicas](src/Practicas/) y archivos individuales de `src` | Condicionales, ciclos, acumuladores, arreglos, cálculos y otros fundamentos. |
| [Biblioteca](src/Biblioteca/) | Libros, usuarios, préstamos y reportes. |
| [GestorMusica](src/GestorMusica/) | Canciones, artistas y biblioteca musical. |
| [SistemaVentas](src/SistemaVentas/) | Productos y ventas. |
| [CompetenciaAtletismo](src/CompetenciaAtletismo/) | Deportistas, pruebas y resultados de una competencia. |
| [AsistenciaDocente](src/AsistenciaDocente/) | Profesores, asignaturas, sesiones, asistencia y sustituciones. |
| [Restaurante](src/Restaurante/) | Productos, clientes, pedidos y métodos de pago. |
| [RestaurantePractica](src/RestaurantePractica/) | Otra versión del sistema de restaurante para practicar su organización en clases. |
| [PracticaJUnit](src/PracticaJUnit/) | Carrito de compras como ejemplo para enseñar pruebas unitarias. |
| [ClinicaVeterinaria](src/ClinicaVeterinaria/) | Propietarios, mascotas, consultas, procedimientos y pagos. |
| [RecomendacionAudiovisual](src/RecomendacionAudiovisual/) | Contenidos, preferencias y recomendaciones. |
| [UrgenciasMedicas](src/UrgenciasMedicas/) | Pacientes, médicos y selección para la atención de urgencias. |
| [JuegoDeLaVida](src/JuegoDeLaVida/) | Evolución de células en una matriz según las reglas de Conway. |
| [SimuladorEcosistemas](src/SimuladorEcosistemas/) | Plantas, herbívoros y carnívoros que interactúan por turnos. |

Algunos paquetes incluyen su propio `README.md` con reglas, decisiones de diseño y ejemplos de uso.

## Organización del proyecto

```text
Ejemplos/
├── README.md     Descripción general del repositorio.
├── src/          Código fuente organizado por ejercicio.
├── tests/        Pruebas de los ejercicios que incluyen JUnit.
├── maven/        Configuraciones Maven para ejercicios específicos.
├── lib/          Bibliotecas utilizadas por el proyecto.
├── diagramas/    Material complementario de diagramación.
└── out/          Archivos generados al compilar y ejecutar verificaciones.
```

No existe una única aplicación que reúna todos los ejercicios. Cada ejemplo se ejecuta desde su propia clase con un método `main`.

## Cómo ejecutar los ejercicios en IntelliJ IDEA

1. Abre la carpeta del proyecto en IntelliJ IDEA.
2. Configura un JDK compatible; los ejemplos recientes están preparados para Java 17 o posterior.
3. Comprueba que `src` esté marcado como carpeta de código fuente (*Sources Root*).
4. Abre la carpeta del ejercicio que quieras explorar.
5. Localiza su clase de inicio: normalmente `Main.java`, aunque algunos ejemplos usan otro nombre.
6. Presiona **Run** junto al método `main` y sigue las indicaciones de la consola.

Los ejercicios básicos que se encuentran directamente en `src` se ejecutan desde su propia clase. Consulta el README del ejercicio cuando exista para conocer sus opciones y reglas específicas.

## Pruebas unitarias con JUnit 5

Algunos ejercicios incluyen pruebas en `tests`. Se utilizan para comparar resultados esperados con resultados obtenidos y mostrar cómo una modificación del código puede provocar que una prueba falle.

En particular, `PracticaJUnit` permite trabajar con:

- `@Test`, `@BeforeEach` y `@DisplayName`.
- `assertEquals()`, `assertTrue()`, `assertFalse()` y `assertThrows()`.
- La estructura Arrange, Act, Assert: preparar, ejecutar y comprobar.

Para los ejercicios que ya tienen JUnit configurado en IntelliJ, abre la clase de pruebas y utiliza **Run**. También existen configuraciones Maven específicas en `maven/PracticaJUnit` y `maven/RecomendacionAudiovisual`; no corresponden a una configuración global para todos los ejercicios.

## Uso como material de enseñanza

Se puede comenzar identificando las entradas, el procesamiento y las salidas de un programa. En los ejercicios de POO, el siguiente paso es reconocer las responsabilidades de cada clase y seguir la colaboración entre sus objetos.

Durante una demostración, resulta útil modificar un dato, una condición o una regla y observar el resultado. Las simulaciones permiten explorar cambios entre turnos; los ejercicios con JUnit permiten contrastar esos cambios con comportamientos esperados.
