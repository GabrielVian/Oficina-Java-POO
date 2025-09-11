import java.util.Scanner;

// Exercício 5
// Pesquise no Google como usar o método printf da class System.
// Então leia a hora, minuto e segundos do usuário e exiba no formato "HH:MM:SS"

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int hora, minuto, segundo;

        System.out.println("Que horas são?");
        hora = scanner.nextInt();

        System.out.println("Quais os minutos?");
        minuto = scanner.nextInt();


        System.out.println("Quais os segundos?");
        segundo = scanner.nextInt();

        System.out.printf("Agora são %d:%d:%d", hora, minuto, segundo);

        // Que horas são?
        // > 9
        // Quais os minutos?
        // > 46
        // Quais os segundos?
        // > 37
        // Agora são 9:46:37
    }
}