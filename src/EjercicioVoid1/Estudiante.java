package EjercicioVoid1;
import java.util.Scanner;

public class Estudiante {
    Scanner sc = new Scanner(System.in);
    String nombre;
    String carrera;
    int edad;

    public Estudiante(String nombre, String carrera, int edad){
        this.nombre = nombre;
        this.carrera = carrera;
        this.edad = edad;
    }

    public void registrarDatos(){
        System.out.println("Ingrese el nombre: ");
        this.nombre = sc.nextLine();

        System.out.println("Ingrese la carrera: ");
        this.carrera = sc.nextLine();

        System.out.println("Ingrese la edad: ");
        this.edad = sc.nextInt();
    }

    public void mostrarDatos(){
        System.out.println("=== INFORMACION DEL ESTUDIANTE ===");
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Carrera: "+this.carrera);
        System.out.println("Edad: "+this.edad);
    }
}
