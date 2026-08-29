import java.util.Scanner;
public class ej2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Ingresa el precio del producto: ");
        double precio = scanner.nextDouble();
        
        double iva = precio * 0.21;
        double precioConIva = precio + iva;
        
        System.out.println("El precio total con IVA es: " + precioConIva);
    }
    
}
