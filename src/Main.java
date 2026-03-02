//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {

    public static int multiplicar(int a, int b) {
        // Caso base
        if (b == 0) {
            return 0;
        }

        // Se b for positivo
        if (b > 0) {
            return a + multiplicar(a, b - 1);
        }

        // Se b for negativo
        return -multiplicar(a, -b);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada dos valores
        System.out.print("Digite o valor de A: ");
        int a = scanner.nextInt();

        System.out.print("Digite o valor de B: ");
        int b = scanner.nextInt();

        // Chamada da função recursiva
        int resultado = multiplicar(a, b);

        // Saída
        System.out.println("Resultado de " + a + " x " + b + " = " + resultado);

        scanner.close();
    }
}
