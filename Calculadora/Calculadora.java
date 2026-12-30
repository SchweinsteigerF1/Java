// Calculadora simples em java
import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculadora {

    public static void calcular() {
        try (Scanner scan = new Scanner(System.in)) {
            System.out.println("Lista de operadores");
            String[] menu = {
                "(+) -- Adição",
                "(-) -- Subtração",
                "(*) -- Multiplicação",
                "(/) -- Divisão"
            };
            for (String linha : menu) {
                System.out.println(linha);
            }
            System.out.print("Digite aqui um operador da lista: ");
            String opr = scan.nextLine().trim();
            if (!opr.equals("+") && !opr.equals("-") && !opr.equals("*") && !opr.equals("/")) {
                System.out.println("Erro: Operador inválido!");
                return;
            }
            double num1, num2;
            try {
                System.out.print("Digite aqui o primeiro numero: ");
                num1 = scan.nextDouble();
                System.out.print("Digite o segundo numero: ");
                num2 = scan.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Erro: Digite apenas números válidos (use vírgula ou ponto conforme o idioma do seu sistema).");
                return;
            }
            double result = 0;
            switch (opr) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    if (num2 == 0) {
                        System.out.println("Erro: Não da pra dividir por zero SEU ANIMAL!");
                        return;
                    }
                    result = num1 / num2;
                    break;
            }
            
            System.out.println("O resultado é " + result);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("JavaC - Java Calculator");
        calcular();
    }
}
