package EjercicioMixto2;
import java.util.Scanner;
public class Pedido {
    Scanner sc = new Scanner(System.in);
    String cliente;
    String plato;
    double precio;
    int cantidad;

    public Pedido(String cliente, String plato,double precio, int cantidad){
        this.cliente = cliente;
        this.plato = plato;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public void ingresarDatos(){
        System.out.println("Ingrese el nombre del cliente: ");
        this.cliente = sc.nextLine();
        System.out.println("Ingrese el nombre del plato: ");
        this.plato = sc.nextLine();
        System.out.println("Ingrese el precio del plato: ");
        this.precio = sc.nextDouble();
        System.out.println("Ingrese la cantidad: ");
        this.cantidad = sc.nextInt();
    }

    public double subtotal(){
        return this.precio*this.cantidad;
    }

    public double descuento(){
        if (subtotal() >25) {
            return subtotal()*0.10;
        }else{
            return 0.0;
        }
    }

    public double total(){
        return subtotal()-descuento();
    }

    public void mostrarIndormacion(){
        System.out.println("=== CUENTA DEL PEDIDO ===");
        System.out.println("Cliente: "+this.cliente);
        System.out.println("Plato: "+this.plato);
        System.out.println("Precio: "+this.precio);
        System.out.println("Cantidad: "+this.cantidad);
        System.out.println("Subtotal: "+subtotal());
        System.out.println("Descuento: "+descuento());
        System.out.println("Total final: "+total());
    }
}
