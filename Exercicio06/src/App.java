// Nome:Joào Pedro Bastos Neves
// Matrícula: 1261948367
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double b;
        double h;

        System.out.print("Digite a base (em cm): ");
        b = entrada.nextDouble();

        System.out.print("Digite a altura (em cm): ");
        h = entrada.nextDouble();

        System.out.printf("Área do retângulo: %.2f cm²%n", b * h);

        entrada.close();
    }
}