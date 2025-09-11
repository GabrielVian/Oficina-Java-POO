import java.util.Scanner;

// Exercício 2
// Leia o nome e o ano de nascimento do usuário e imprima na tela uma mensagem dizendo sua idade 

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nome;
        int ano_de_nascimento;

        System.out.println("Qual o seu nome?");
        nome = scanner.nextLine();

        System.out.println("Qual seu ano de nascimento?");
        ano_de_nascimento = scanner.nextInt();

        int idade = 2025 - ano_de_nascimento;

        System.out.println("Olá, " + nome + ", você nasceu em " + ano_de_nascimento + " por isso tem " + idade + " anos");
        // Qual o seu nome?
        // > Lucas
        // Qual seu ano de nascimento?
        // > 2004
        // Olá, Lucas, você nasceu em 2004 por isso tem 21 anos

    }
}