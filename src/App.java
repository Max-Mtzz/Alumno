//Codigo creado por Max Martìnez
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        //Inicializamos la lista con la clase Alumnos
        List<Alumno> alumnos = new ArrayList<>();

        //Creamos los objetos(Alumnos)
        Alumno a1 = new Alumno(1, "Samuel", 60);
        Alumno a2 = new Alumno(2, "Max", 80);
        Alumno a3 = new Alumno(3, "Jorge", 40);
        Alumno a4 = new Alumno(4, "Diego", 100);
        Alumno a5 = new Alumno(5, "Sylvanna", 50);
        Alumno a6 = new Alumno(6, "Murat", 80);

        //Los añadimos a la lista
        alumnos.add(a1);
        alumnos.add(a2);
        alumnos.add(a3);
        alumnos.add(a4);
        alumnos.add(a5);
        alumnos.add(a6);

        //Inicalizamos la variable promedio en 0
        double promedio = 0;

        //El bucle for contabiliza y le suma a promedio las calificaciones
        for (Alumno alumno : alumnos) {
            promedio += alumno.calificacion;
        }

        //Hacemos el recorrido de los alumnos que hay
        for (Alumno alumno : alumnos) {
            System.out.println(alumno);
        }

        //Generamos el promedio del grupo
        double promediof = promedio/ alumnos.size();
        System.out.println("Promedio general de los estudiantes: "+promediof);
        System.out.println("------------------------------------------");

        //Con la funcion removeIf removemos a los alumnos con calificacion menor a 60
        alumnos.removeIf(Alumno -> Alumno.getCalificacion() < 60);
        
        //Imprimimos la nueva lista
        for (Alumno alumno : alumnos) {
            System.out.println(alumno);
        }

    }
}