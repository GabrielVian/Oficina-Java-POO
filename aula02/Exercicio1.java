import java.util.Scanner;
// Exercício 1
// Leia um número do usuario e mostre o seu antecessor, sucessor, seu triplo, sua metade e seu resto de divisão por dois
public class Exercicio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int num;

        System.out.println("Digite um número");
        num = scanner.nextInt();

        int sucessor = num + 1;
        int antecessor = num - 1;
        int triplo = num * 3;
        float metade = num / 2;
        int divisor = num % 2;

        System.out.println("O número é " + num);
        System.out.println("Seu sucessor " + sucessor);
        System.out.println("Seu antecessor " + antecessor);
        System.out.println("Seu triplo " + triplo);
        System.out.println("Sua metade " + metade);
        System.out.println("O resto da divisão por 2 = " + divisor);

        //Digite um número
        // > 8
        // O número é 8
        // Seu sucessor 9
        // Seu antecessor 7
        // Seu triplo 24
        // Sua metade 4.0
        // O resto da divisão por 2 = 0
    }
}