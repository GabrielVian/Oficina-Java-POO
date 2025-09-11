import java.util.Scanner;

// Exercício 4
// Leia o nome completo do usuário e imprima na tela a quantidade de letras no seu nome 
// (pesquise no Google sobre como conseguir o tamanho de uma string em Java)

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nome;

        System.out.println("Qual o seu nome completo?");
        nome = scanner.nextLine();

        int tamanho = nome.length(); // length() é usada para calcular o tamanho de uma string

        System.out.println(nome + " seu nome tem " + tamanho + " letras"); // ops, .length() não ignora espaços...

        // Qual o seu nome completo?
        // > Lucas Wasilewski
        // Lucas Wasilewski seu nome tem 16 letras
    }
}