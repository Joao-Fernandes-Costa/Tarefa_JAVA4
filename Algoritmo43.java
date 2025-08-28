import java.util.Scanner;

public class Algoritmo43 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Declaração de variáveis
        double num, logaritmo;
        
        // Solicita e lê o número
        System.out.print("Entre com o logaritmando: ");
        num = scanner.nextDouble();
        
        // Calcula o logaritmo na base 10
        logaritmo = Math.log10(num);
        
        // Imprime o resultado
        System.out.println("\nLogaritmo: " + logaritmo);
        
        scanner.close();
    }
}