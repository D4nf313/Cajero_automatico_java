import java.util.Scanner;

public class Facturacion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nombreProducto;
        double precioProducto;
        int cantidadComprar;
        final double IMPUESTO = 0.21;
        double dineroCliente;

        System.out.print("Ingresa el nombre del producto: ");
        nombreProducto = scanner.nextLine();

        System.out.print("Ingresa el precio del producto: ");
        precioProducto = scanner.nextDouble();

        System.out.print("Ingresa la cantidad a comprar: ");
        cantidadComprar = scanner.nextInt();

        System.out.print("Ingresa el dinero que tiene el cliente: ");
        dineroCliente = scanner.nextDouble();

        // 3. LÓGICA DE NEGOCIO

        double subtotal = precioProducto * cantidadComprar;

        double totalAPagar = subtotal * (1 + IMPUESTO);

        int totalRedondeado = (int) totalAPagar;

        //  VALIDACIÓN
        boolean puedeComprar = dineroCliente >= totalAPagar;

        //  SALIDA
        System.out.println("\n=== TICKET DE COMPRA ===");
        System.out.println("Producto: " + nombreProducto);
        System.out.println("Precio unitario: $" + precioProducto);
        System.out.println("Cantidad: " + cantidadComprar);
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Impuesto (21%): $" + (subtotal * IMPUESTO));
        System.out.println("Total a pagar: $" + totalAPagar);
        System.out.println("Total redondeado: $" + totalRedondeado + " (sin centavos)");
        System.out.println("Dinero del cliente: $" + dineroCliente);
        System.out.println("¿Compra aprobada?: " + puedeComprar);

        scanner.close();
    }
}