import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Producto producto1 = new Producto("P001", "Laptop", 1500.0);
        Producto producto2 = new Producto("P002", "Mouse", 25.0);
        Producto producto3 = new Producto("P001", "Laptop Gaming", 2000.0);
        Producto producto4 = new Producto("P003", "Teclado", 75.0);
        
        System.out.println("\nComparación por referencia: " + (producto1 == producto3));
        System.out.println("\nComparación por contenido: " + producto1.equals(producto3));
        
        List<Producto> listaProductos = new ArrayList<>();
        listaProductos.add(producto1);
        listaProductos.add(producto2);
        listaProductos.add(producto4);
        
        System.out.println("\n¿Está producto3 en la lista? " + listaProductos.contains(producto3));
        
        if (!listaProductos.contains(producto3)) {
            listaProductos.add(producto3);
            System.out.println("Producto3 agregado a la lista.");
        } else {
            System.out.println("Producto3 NO se agregó porque ya existe un producto con el mismo código.");
        }
    }
}