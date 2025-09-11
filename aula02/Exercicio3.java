import java.util.Scanner;

// Exercício 3
// Leia o nome, altura e peso do usuário e calcule seu IMC

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nome;
        float altura;
        float peso;

        System.out.println("Qual o seu nome?");
        nome = scanner.nextLine();

        System.out.println("Qual a sua altura? (utilize . ao invés da ,)");
        altura = scanner.nextFloat();


        System.out.println("Qual o seu peso? (utilize . ao invés da ,)");
        peso = scanner.nextFloat();

        float imc = peso / (altura * altura); // IMC = PESO / ALTURA²

        System.out.println("Olá, " + nome + ", seu IMC é de " + imc);
        // Qual o seu nome?
        // > Lucas
        // Qual a sua altura? (utilize . ao invés da ,)
        // > 1.79
        // Qual o seu peso? (utilize . ao invés da ,)
        // > 75.4
        // Olá, Lucas, seu IMC é de 23.53235
    }
}