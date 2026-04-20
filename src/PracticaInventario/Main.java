package PracticaInventario;

public class Main {
    void main(){
        Inventario inventario = new Inventario("","","",0.0,0,0);
        inventario.ingresarDatos();
        inventario.mostarInformacion();
        inventario.setPrecio(95);
        inventario.setStock(5);
        inventario.mostarInformacion();
        inventario.setStock(-3);
        inventario.mostarInformacion();
        inventario.setStock(0);
        inventario.mostarInformacion();
    }
}
