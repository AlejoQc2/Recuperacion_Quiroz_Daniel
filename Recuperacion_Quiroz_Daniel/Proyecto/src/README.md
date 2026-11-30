# Parte 1. Investigación
## Responde cada pregunta en 3 a 6 líneas. Al final de cada respuesta escribe
### Fuente: 
### y el enlace que usaste.
#### 1. ¿Qué es un paquete (package) en Java y por qué los programadores agrupan sus clases en paquetes? Menciona tres razones.
Un paquete en Java es una forma de agrupar clases e interfaces relacionadas para mantener el código organizado. Los programadores los utilizan por tres razones: facilitar la organización del 
código, reutilizar clases y evitar conflictos entre nombres de clases iguales.
1. Organización: permite mantener las clases ordenadas según su función y facilita encontrar el código.
2. Reutilización: permite utilizar clases de otros paquetes sin tener que volver a escribir su código.
3. Evitar conflictos de nombres: permite tener clases con el mismo nombre en paquetes diferentes sin que exista confusión.
https://devschool.es/java/paquetes/

#### 2. ¿Cuál es la diferencia entre una biblioteca estándar (API de Java) y un paquete propio? Da un ejemplo de cada uno tomado del código base.
La biblioteca estándar de Java (API) contiene clases y métodos que vienen incluidos en Java y que podemos utilizar sin crearlos nosotros mismos. 
Por ejemplo, Math.max(a, b) permite obtener el número mayor. En cambio, un paquete propio es creado por el programador para organizar sus clases, como matematicas.Estadistica, donde podemos crear nuestros propios métodos
https://aprenderaprogramar.com/index.php?Itemid=188&catid=68&id=562%3Aorganizacion-del-api-java-principales-clases-o-librerias-y-nombres-diferencias-java-y-javax-cu00646b&option=com_content&view=article&utm

#### 3. ¿Por qué Math y String no necesitan import, pero Arrays, Random y LocalDate sí lo necesitan?
Porque Math y String pertenecen al paquete java.lang, que Java importa automáticamente en todos los programas. En cambio, Arrays y Random pertenecen al paquete java.util, y LocalDate pertenece a java.time. Por eso necesitamos utilizar import para poder acceder a estas clases directamente.


#### 4. ¿Qué significa que un método sea public static? ¿Por qué podemos escribir Matematicas.sumar(2, 3) sin crear nada antes?
public significa que el método puede ser utilizado desde otras clases, mientras que static significa que pertenece a la clase y no necesita crear un objeto para utilizarlo. Por eso podemos escribir Matematicas.sumar(2, 3) directamente, sin utilizar new, y obtener el resultado de la suma, que sería 5.
