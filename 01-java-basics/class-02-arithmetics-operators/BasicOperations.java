public class BasicOperations {
    public static void main(String[] args) {
        int numeroA = 10;
        int numeroB = 3;

        int suma = numeroA + numeroB;
        int resta = numeroA - numeroB;
        int multiplicacion = numeroA * numeroB;
        int division = numeroA / numeroB;
        int residuo = numeroA % numeroB;

        System.out.println("===== Operaciones básicas =====");
        System.out.println("Número A: " + numeroA);
        System.out.println("Número B: " + numeroB);
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicación: " + multiplicacion);
        System.out.println("División entera: " + division);
        System.out.println("Residuo: " + residuo);
    }
}