package EjercicioVoid2;
import java.util.Scanner;

public class Producto {
    Scanner sc = new Scanner(System.in);
    String nombre;
    double precio;
    int cantidad;

    public Producto(String nombre, double precio, int cantidad){
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }
    public void registrarDatos(){
        System.out.println("Ingrese el nombre del producto: ");
        this.nombre = sc.nextLine();

        System.out.println("Ingrese el precio del producto: ");
        this.precio = sc.nextFloat();

        System.out.println("Ingrese la cantidad del producto: ");
        this.cantidad = sc.nextInt();
    }
    public void mostrarFactura(){
        System.out.println("=== FACTURA ===");
        System.out.println("Producto: "+this.nombre);
        System.out.println("Precio unitario: "+this.precio);
        System.out.println("Cantidad: "+this.cantidad);
        System.out.println("Total a pagar: "+(this.precio*this.cantidad));
    }
}
