public class PurchaseTotal {
    public static void main(String[] args) {
        String producto = "Mesa plegable";
        double precioUnitario = 350.00;
        int cantidad = 2;
        double porcentajeDescuento = 10;

        double subtotal = precioUnitario * cantidad;
        double descuento = subtotal * porcentajeDescuento / 100;
        double total = subtotal - descuento;

        System.out.println("===== Total de compra =====");
        System.out.println("Producto: " + producto);
        System.out.println("Precio unitario: " + precioUnitario + " Bs");
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Subtotal: " + subtotal + " Bs");
        System.out.println("Descuento: " + descuento + " Bs");
        System.out.println("Total a pagar: " + total + " Bs");
    }
}