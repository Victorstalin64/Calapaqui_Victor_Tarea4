package PracticaInventario;

import java.util.Scanner;

public class Inventario {
    public String codigoProducto;
    public String nombre;
    public String categoria;
    private double precio;
    private int stock;
    private int stockMinimo;

    Scanner sc = new Scanner(System.in);

    public Inventario(String codigoProducto, String nombre, String categoria, double precio, int stock, int stockMinimo){
        this.codigoProducto = codigoProducto;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
        this.stockMinimo = stockMinimo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio>0) {
            this.precio = precio;
        }else{
            System.out.println("El precio no puede ser negativo");
        }
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("El stock no puede ser negativo");
        }
    }

    public String obtenerEstado() {
        if (this.stock == 0) {
            return "Producto agotado";
        } else if (this.stock < this.stockMinimo) {
            return "Requiere reposicion";
        } else if (this.stock < 0) {
            return "El stock no puede ser menor a cero";
        } else {
            return "Stock suficiente";
        }
    }

    public void ingresarDatos(){
        System.out.println("Ingrese el codigo del producto: ");
        this.codigoProducto = sc.nextLine();
        System.out.println("Ingrese el nombre del producto: ");
        this.nombre = sc.nextLine();
        System.out.println("Ingrese la categoria del producto: ");
        this.categoria = sc.nextLine();
        System.out.println("Ingrese el precio del producto: ");
        this.precio = sc.nextDouble();
        System.out.println("Ingrese el stock del producto: ");
        this.stock = sc.nextInt();
        System.out.println("Ingrese el stock minimo del producto: ");
        this.stockMinimo = sc.nextInt();
    }

    public void mostarInformacion(){
        System.out.println("=== DATOS DEL PRODUCTO ===");
        System.out.println("Codigo: "+this.codigoProducto);
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Categoria: "+this.categoria);
        System.out.println("Precio unitario: "+this.precio);
        System.out.println("Stock disponible: "+this.stock);
        System.out.println("Stock minimo: "+this.stockMinimo);
        System.out.println(obtenerEstado());;
    }
}
