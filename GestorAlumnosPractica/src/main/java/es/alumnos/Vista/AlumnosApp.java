package es.alumnos.Vista;

import es.alumnos.Modelo.AlumnoDAO;
import es.alumnos.Modelo.Alumno;
import es.alumnos.Modelo.AlumnoDAOImpl;
import es.alumnos.Controlador.AlumnoService;



import java.util.List;
import java.util.Scanner;

public class AlumnosApp{
    private static final int INSERTAR = 1;
    private static final int LISTAR = 2;
    private static final int SALIR = 0;

    private static final String MENU = ("\n-----Menu-----");
    private static final String INSERTAR_ALUMNO = (INSERTAR+"Insertar alumno");
    private static final String LISTAR_ALUMNO =(LISTAR+"Listar alumno");
    private static final String SALIR_MENU = (SALIR+"Salir del menu");
    private static final String SELECCION_OPCION = ("Selecciona una opcion: ");
    private static final String DESPEDIDA = ("¡¡Hasta pronto!!");
    private static final String ALUMNO_INSERTADO = ("Alumno insertado.");
    private static final String EDAD_INVALIDA =("Edad invalida.");
    private static final String ERROR =("Error: ");
    private static final String NO_REGISTRADOS =("No hay alumnos registrados.");
    private static final String LISTA = ("\nLista de alumnos: ");
    private static final String OPCION_INVALIDA = ("Opcion no valida.");

    private static final String NOMBRE = ("Nombre: ");
    private static final String APELLIDOS = ("Apellidos: ");
    private static final String EDAD = ("Edad: ");

    public static void main(String[] args){
        AlumnoDAO dao = new AlumnoDAOImpl();
        AlumnoService service = new AlumnoService(dao);
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println(MENU);
            System.out.println(INSERTAR_ALUMNO);
            System.out.println(LISTAR_ALUMNO);
            System.out.println(SALIR_MENU);
            System.out.print(SELECCION_OPCION);
            String opt = sc.nextLine().trim();
            if (SALIR == Integer.parseInt(opt)){
                System.out.println(DESPEDIDA);
            }else if (INSERTAR == Integer.parseInt(opt)){
                System.out.println(NOMBRE);
                String nombre = sc.nextLine();
                System.out.println(APELLIDOS);
                String apellidos = sc.nextLine();
                System.out.println(EDAD);
                String edadStr = sc.nextLine();
                try {
                    int edad = Integer.parseInt(edadStr.trim());
                    service.altaAlumno(nombre, apellidos, edad);
                    System.out.println(ALUMNO_INSERTADO); 
                    
                } catch (NumberFormatException ex) {
                    System.out.println(EDAD_INVALIDA);
                } catch (Exception ex){
                    System.out.println(ERROR+ex.getMessage());
                }

            }else if (LISTAR == Integer.parseInt(opt)){
                List<Alumno> lista = service.listarAlumnos();
                if (lista.isEmpty()){
                    System.out.println(NO_REGISTRADOS);
                }else {
                    System.out.println(LISTA);
                    for (int i = 0; i < lista.size(); i++){
                        Alumno a = lista.get(i);
                        System.out.printf("%d) %s %s, %d años%n", i+1, a.getNombre(), a.getApellidos(), a.getEdad());

                    }
                }
            }else{
                System.out.println(OPCION_INVALIDA);
            }
            sc.close();
        }
    }

}