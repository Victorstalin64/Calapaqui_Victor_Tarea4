package EjercicioReturn1;
import java.util.Scanner;
public class Calificacion {
    Scanner sc = new Scanner(System.in);
    String nombre;
    double nota1;
    double nota2;
    double nota3;

    public Calificacion(String nombre,double nota1,double nota2,double nota3){
        this.nombre = nombre;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    public void ingresarDatos(){
        System.out.println("Ingrese el nombre del estudiante: ");
        this.nombre = sc.nextLine();
        System.out.println("Ingrese la nota 1: ");
        this.nota1 = sc.nextDouble();
        System.out.println("Ingrese la nota 2: ");
        this.nota2 = sc.nextDouble();
        System.out.println("Ingrese la nota 3: ");
        this.nota3 = sc.nextDouble();
    }

    public double promedio(){
        return (this.nota1+this.nota2+this.nota3)/3;
    }

    public String estado(){
        if (promedio() >= 7) {
            return "Aprobado";
        } else {
            return "Reprobado";
        }
    }

    public void mostrarInformacion(){
        System.out.println("=== REPORTE ACADEMICO ===");
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Promedio final: "+promedio());
        System.out.println("Estado: "+estado());
    }
}
