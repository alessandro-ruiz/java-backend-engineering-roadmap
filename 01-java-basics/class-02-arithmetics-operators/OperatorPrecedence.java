public class OperatorPrecedence {
    public static void main(String[] args) {
        int resultadoA = 10 + 5 * 2;
        int resultadoB = (10 + 5) * 2;
        int resultadoC = 20 - 10 / 2;
        int resultadoD = (20 - 10) / 2;

        System.out.println("===== Precedencia de operadores =====");
        System.out.println("10 + 5 * 2 = " + resultadoA);
        System.out.println("(10 + 5) * 2 = " + resultadoB);
        System.out.println("20 - 10 / 2 = " + resultadoC);
        System.out.println("(20 - 10) / 2 = " + resultadoD);
    }
}