Automation Framework - Parabank
Este proyecto es una suite de pruebas automatizadas para validar el flujo de Registro e Inicio de Sesión en el sitio web de demostración Parabank. Está construido utilizando Java, Selenium WebDriver y Cucumber.

-Arquitectura: Page Object Model (POM)
El proyecto sigue el patrón de diseño Page Object Model (POM). ¿Por qué usamos POM?

Mantenibilidad: Separamos la lógica de la prueba (los tests) de la interfaz de usuario (el HTML). Si un botón cambia de ID en la web, solo arreglamos una clase (Page), no cientos de pruebas.

Reusabilidad: Los métodos creados para las páginas se pueden reutilizar en múltiples escenarios.

Lectura: El código se lee como acciones humanas ("Ingresar usuario", "Dar click"), no como código técnico.


----------------->Estructura del Proyecto<-----------------

A continuación se explica la responsabilidad de cada paquete clave:

1.  src/test/resources/feature
Aquí viven los archivos .feature escritos en Gherkin.

Función: Describir el comportamiento del software en lenguaje natural (Given, When, Then).

Ventaja: Sirve como documentación viva que tanto desarrolladores como analistas de negocio pueden entender.

2. org.encora.base
Contiene la infraestructura del framework.

Clases: Hooks, DriverFactory, Constants.

Función: Se encarga de abrir el navegador antes de cada prueba y cerrarlo al finalizar (Setup & Teardown). Maneja la instancia del WebDriver.

3. org.encora.paths
Es el repositorio de Localizadores.

Función: Aquí almacenamos las variables estáticas (By.id, By.xpath) que identifican los elementos web.

Ventaja: Si un selector cambia, solo modificamos este archivo y no tocamos la lógica del negocio.

4. org.encora.page
Son los Robots que interactúan con la web.

Función: Contiene métodos para realizar acciones (click, sendKeys). Implementa manejo de errores (try-catch) y esperas explícitas (WebDriverWait).

Clave: Estos métodos no hacen aserciones, solo retornan true o false indicando si la acción fue posible.

5. org.encora.step
Es el Juez o Gestor lógico.

Función: Llama a los métodos de la Page y verifica los resultados usando Assert.

Ventaja: Aquí aplicamos Lazy Loading (carga perezosa) para asegurar que el navegador esté listo antes de intentar interactuar con él.

6. org.encora.stepDefinition
Es el Pegamento (Glue Code).

Función: Conecta las frases en inglés del archivo Gherkin con el código Java en los Steps. Usa anotaciones como @Given, @When, @Then.



---------------Puntos Clave de la Implementación---------------

-Lazy Loading: Se implementó un patrón de carga perezosa en los Steps para evitar el error NullPointerException. El driver se inyecta en las páginas justo en el momento en que se necesita, no antes.

-Manejo Seguro de Errores: Las clases Page utilizan bloques try-catch y retornan booleanos. Esto evita que una falla de Selenium detenga abruptamente la ejecución, permitiendo reportes de error más claros y controlados.

-Hooks Centralizados: El control del ciclo de vida del navegador (abrir/cerrar) está centralizado en la clase Hooks, garantizando un ambiente limpio para cada escenario.


---------------------------> 🛠️ Ejecución <---------------------------

Para correr las pruebas, utiliza el archivo "src/test/java/org/encora/runner/RunnerTest.java" (ya tiene asignado el tag correspondiente al escenario a ejecutar) o ejecuta mediante Maven:

mvn test




