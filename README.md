<div align="center">

<img src="https://www.cdcuauhtemoc.tecnm.mx/wp-content/uploads/2021/08/LOGO-VERTICAL-TECNM.png" alt="Tecnológico Nacional de México" width="70" align="left">
<img src="https://upload.wikimedia.org/wikipedia/commons/thumb/8/85/Instituto_Tecnologico_de_Oaxaca_-_original.svg/1280px-Instituto_Tecnologico_de_Oaxaca_-_original.svg.png" alt="Instituto Tecnologico de Oaxaca" width="70" align="right">

# Instituto Tecnológico de Oaxaca

### Act1. Introducción a Spring Boot

Cruz Bautista Mauricio Raciel  
Ingenieria en Sistemas Computacionales  
Programación Web, Verano 2026

</div>

#### A) ¿Qué es un `@Controller` o `@RestController` en Spring Boot, y qué diferencia hay entre ambos?

Los dos son anotaciones de Spring, estas le indican al framework que una clase se encargará de interceptar y procesar las peticiones HTTP que realicen los clientes (como un navegador web o Postman).

- **`@Controller`**: Es la anotación tradicional de Spring MVC. Cuando un método dentro de un `@Controller` procesa una petición, este devuelve una cadena de texto (`String`) que el framework interpreta como el nombre de una vista (un archivo HTML por ejemplo, usando un motor de plantillas como Thymeleaf). El servidor busca esa vista, la renderiza y le responde HTML al cliente.
- **`@RestController`**: Es una anotación que combina `@Controller` y `@ResponseBody`. Cuando un método devuelve un objeto, una lista o un texto, Spring convierte esa información al formato del cuerpo de la respuesta HTTP (por lo regular formato JSON o texto plano). Está diseñado específicamente para la creación de APIs REST.
#### B) ¿Qué anotación se usa para mapear una petición GET a un método, y cómo se le indica la ruta (endpoint)?

Se usa **`@GetMapping`**. Básicamente es una anotación compuesta que actúa como un acceso directo para `@RequestMapping(method = RequestMethod.GET)`.

Para indicarle la ruta o endpoint, se le pasa un parámetro de tipo `String` entre paréntesis inmediatamente después de la anotación (por ejemplo, `@GetMapping("/info")`). Cuando el servidor web embebido (Tomcat) recibe una petición HTTP utilizando el método `GET` dirigida a esa URL exacta, Spring busca la anotación coincidente y ejecuta el método Java que tiene asociado justo abajo.

#### C) ¿Qué puerto usaste en tu VPS y por qué tuviste que definirlo manualmente en vez de dejar el que viene por defecto?

En mi caso, configuré el puerto **8081** en mi servidor Azure.
Por defecto, el servidor embebido Apache Tomcat de Spring Boot intenta levantarse en el puerto **8080**. En el VPS el puerto 8080 suele estar ocupado por otros servicios del sistema. Si dos aplicaciones intentan escuchar peticiones en el mismo puerto al mismo tiempo, el sistema operativo muestra un error de conflicto de red y la segunda aplicación fallará sin poder iniciar.z323