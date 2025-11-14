import java.util.Scanner;

public class ConversorTemperatura {

    public static void main(String[] args) {
        // 1. Solicitar a temperatura em Celsius ao usuário
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a temperatura em graus Celsius (°C): ");
        double celsius = scanner.nextDouble();

        // 2. Realizar as conversões para Fahrenheit e Kelvin
        // Fórmula Fahrenheit: (°C × 9/5) + 32
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;
        // Fórmula Kelvin: °C + 273.15
        double kelvin = celsius + 273.15;

        // 3. Exibir os resultados
        System.out.println("\n--- Resultados da Conversão ---");
        System.out.println("Temperatura Original: " + celsius + " °C");
        System.out.println("Convertida para Fahrenheit: " + fahrenheit + " °F");
        System.out.println("Convertida para Kelvin: " + kelvin + " K");

        // Fechar o scanner
        scanner.close();
    }
}
