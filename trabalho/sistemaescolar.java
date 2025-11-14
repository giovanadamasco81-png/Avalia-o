
java
import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];
        double[] bimestres = new double[4];
        double[] semestres = new double[2];

        // Entrada das notas
        for (int i = 0; i < 8; i++) {
  System.out.print("Digite a nota " + (i + 1) + ": ");
  notas[i] = scanner.nextDouble();
        }

        // Cálculo das médias bimestrais
        for (int i = 0; i < 4; i++) {
  bimestres[i] = (notas[2 * i] + notas[2 * i + 1]) / 2;
        }

        // Cálculo das médias semestrais
        for (int i = 0; i < 2; i++) {
  semestres[i] = (bimestres[2 * i] + bimestres[2 * i + 1]) / 2;
        }

        // Cálculo da média final
        double mediaFinal = (semestres[0] + semestres[1]) / 2;

        // Exibição dos resultados
        System.out.println("\nResultados:");
        for (int i = 0; i < 4; i++) {
  System.out.println((i + 1) + "º Bimestre: " + bimestres[i]);
        }
        for (int i = 0; i < 2; i++) {
  System.out.println((i + 1) + "º Semestre: " + semestres[i]);
        }
        System.out.println("Média Final: " + mediaFinal);
        scanner.close();
    }
}