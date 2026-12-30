import java.util.Scanner;

public class Verificacao {
    public static void main(String[] args) throws InterruptedException {
        Scanner scan = new Scanner(System.in);
        System.out.print("Antes de entrar diga sua idade: ");
        int idadeDigitada = scan.nextInt();

        System.out.println("Tem certeza que essa idade ta certa? Idade: " + idadeDigitada);
        System.out.println("(1) - Sim");
        System.out.println("(2) - Não");
        int numeroDigitado = scan.nextInt();

        if (numeroDigitado == 2) {
            main(args);
            return;
        }

        System.out.println("Um segundo");
        Thread.sleep(2000);

        if (idadeDigitada <= 0 || idadeDigitada > 100) {
            System.out.println("Ate parece");
        } else if (idadeDigitada == 17) {
            System.out.println("Quase lá, moleque! Volta ano que vem.");
        } else if (idadeDigitada >= 18) {
            System.out.println("Pode entrar");
        } else {
            System.out.println("Vaza daqui!");
        }

        scan.close();
    }
}
