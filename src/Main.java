import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;
public class Main {
    public static void main(String[] args) {
        Scanner dado = new Scanner(System.in);
        int quantidadeDados;
        System.out.print("Digite quantos dados você quer girar?(O dado é padrão D6) :");
        quantidadeDados = dado.nextInt();
        int somaDosDados = 0;
        System.out.println("Rolando " + quantidadeDados + " dados...");
        for (int contador = 0; contador < quantidadeDados; contador++) {
            int resultadoDoDado = ThreadLocalRandom.current().nextInt(1, 7);
            System.out.println("Resultado do dado " + (contador + 1) + ": " + resultadoDoDado);
            somaDosDados = somaDosDados + resultadoDoDado;
        }
        System.out.println("A soma total dos dados foi: " + somaDosDados);
        dado.close();
    }
}