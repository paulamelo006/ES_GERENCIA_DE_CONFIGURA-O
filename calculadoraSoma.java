import java.util.Scanner;

public class CalculadoraSoma {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.print("Digite o primeiro número: ");
        double num1 = entrada.nextDouble();
        
        System.out.print("Digite o segundo número: ");
        double num2 = entrada.nextDouble();
        
        double soma = num1 + num2;
        
        System.out.println("A soma é: " + soma);
        
        entrada.close();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        double num1 = scanner.nextDouble();
        System.out.print("Digite o segundo número: ");
        double num2 = scanner.nextDouble();
        
        double resultado = num1 * num2;
        System.out.println("Resultado: " + resultado);
    }
    }
}