package EjercicioReturn2;
import java.util.Scanner;
public class Planilla {
    Scanner sc = new Scanner(System.in);
    String nombre;
    double consumo;
    double costoKW;

    public Planilla(String nombre, double consumo, double costoKW){
        this.nombre = nombre;
        this.consumo =consumo;
        this.costoKW = costoKW;

    }

    public void ingresarDatos(){
        System.out.println("Ingrese el nombre: ");
        this.nombre = sc.nextLine();
        System.out.println("Ingrese el consumo: ");
        this.consumo = sc.nextDouble();
        System.out.println("Ingrese el costo por KW: ");
        this.costoKW = sc.nextDouble();
    }

    public double subtotal(){
        return this.consumo*this.costoKW;
    }

    public double IVA(){
        return subtotal()*0.15;
    }

    public double total(){
        return subtotal()+IVA();
    }

    public void mostrarInformacion(){
        System.out.println("=== PLANILLA DE LUZ ===");
        System.out.println("Cliente: "+this.nombre);
        System.out.println("Subtotal: "+subtotal());
        System.out.println("IVA: "+IVA());
        System.out.println("Total a pagar: "+total());
    }
}
