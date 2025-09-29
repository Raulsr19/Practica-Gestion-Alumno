# Explicacion del programa

Esta es la explicación del interior de mi programa.

## Controlador/ AlumnoService

Esta parte del programa se ocupa de ser el intermediario entre la interfaz y la base de datos del programa,
dentro de él, comenzamos con una variable ` dao ` que es la dependencia hacia la capa de acceso a datos, 
más abajo hay un constructor de la clase `AlumnoService` que nos permite pasar una implementación concreta
de `AlumnoDAO`. Ya más abajo encontramos unos metodos que validan que nombre y apellido no estén vacíos
y que la edad no sea negativa, si todo es correcto crea un objeto `Alumno` y lo manda a `dao` para insertarlo.
Por último está el metodo `listarAlumnos()` que recupera la lista de alumnos del DAO.

## Modelo/ Alumno

Primero encontramos anotaciones lombok `@DATA @AllArgsConstructor` que genera automaticamente getters y setters y un constructor
con los atributos de la clase. Cuando el usuario da de alta desde la consola la clase `AlumnoService` crea un objeto con los atributos
de esta clase y el DAO se ocupa de guardarlo y devuelve un lista de objeto `Alumnos`.

## Modelo/ AlumnoDAO

Esta clase es la interfaz del programa y todas las clases deben implementar sus metodos, lo primero que tiene es
` void insertar(Alumno alumno) throws IllegalAccessException;` que inserta un alumno en la base de datos cuando obtiene
un  objeto `Alumno` y también contiene un metodo para limpiar la lista y devolver la lista.

## Modelo/ AlumnoDAOImpl

Esta clase implementa la interfaz `AlumnosDAO` y es realmente la que maneja los datos en la memoria de la base de datos.
Contiene `storage` que implementa una lista de memoria donde se guardan los `Alumnos` y  tiene metodo insertar que comprueba 
que alumno no sea null (lanzaría un error si es asi) y si no lo es lo mete en el storage, y vuelve a tener los metodos para 
devolver la lista de alumnos y limpiarla.

## Vista/ AlumnoApp

En esta clase encontramos con el main la clase que establecerá contacto con el usuario y podemo encontrar todas las obciones 
que puede elegir el usuario las cuales llaman a los metodos que se encuentran en las clases `Alumno`, `AlumnoDAO` y `AlumnoService`.

## AlumnoDAOImplTest 

Aqui tenemos los Test de prueba de la clase `AlumnoDAOImpl`. La parte del `@BeforeEach` se asegura de que se ejecute antes que nada y 
crea una instancia con la clase a probar para asegurar que todas las pruebas empiezan con un DAO vacío, el primer test prueba listar e insertar 
funcionan correctamente. El segundo Test valida que la lógica del control de errores funciona correctamente.

## AlumnoServiceTest

Aqui tenemos los Test de prueba de la clase `AlumnoService`. El `@BeforeEach` hace los mismo que el Test anterior y a continuación el primer Test
prueba que `AlumnoService` pasa correctamente los datos al DAO, el segundo Test prueba que `AlumnoService`valida correctamente la entrada y no deja pasar 
datos inválidos al DAO, y el último Test prueba que el `AlumnoService`delegue correctamente en el DAO cuando se listan los alumnos.



