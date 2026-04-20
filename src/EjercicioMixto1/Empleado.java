package EjercicioMixto1;

import java.util.Scanner;

public class Empleado {
    Scanner sc = new Scanner(System.in);

    String nombre;
    int horasTrabajadas;
    double pagoHora;

    public Empleado(String nombre, int horasTrabajadas, double pagoHora){
        this.nombre = nombre;
        this.horasTrabajadas = horasTrabajadas;
        this.pagoHora = pagoHora;
    }
    public void ingresoDatos(){
        System.out.println("Ingrese el nombre: ");
        this.nombre = sc.nextLine();
        System.out.println("Ingrese las horas trabajadas: ");
        this.horasTrabajadas = sc.nextInt();
        System.out.println("Ingrese el pago por hora: ");
        this.pagoHora = sc.nextDouble();
    }

    public double sueldoBase(){
        return this.horasTrabajadas*this.pagoHora;
    }
    public double bono(){
        if (this.horasTrabajadas > 150) {
            return 20;
        }else{
            return 0.0;
        }
    }

    public  double sueldoFinal(){
        return sueldoBase()+bono();
    }

    public void mostrarInformacion(){
        System.out.println("=== REPORTE DE EMPLEADO ===");
        System.out.println("Nombre: "+nombre);
        System.out.println("Sueldo base: "+sueldoBase());
        System.out.println("Bono: "+bono());
        System.out.println("Sueldo final: "+sueldoFinal());
    }
}
