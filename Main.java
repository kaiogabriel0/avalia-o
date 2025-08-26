package avaliação1;

import java.util.Scanner;

class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];

        // Receber as 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota do " + (i+1) + "º bimestre: ");
            notas[i] = scanner.nextDouble();
        }

        // Calcular médias bimestrais (já são as notas informadas)
        // Para o exemplo, consideramos as notas já bimestrais

        // Calcular médias semestrais
        double media1Semestre = (notas[0] + notas[1] + notas[2] + notas[3]) / 4;
        double media2Semestre = (notas[4] + notas[5] + notas[6] + notas[7]) / 4;

        // Calcular média final
        double mediaFinal = (media1Semestre + media2Semestre) / 2;

        // Exibir resultados
        System.out.println("\nResultados:");
        for (int i = 0; i < 8; i++) {
            System.out.printf("%dº Bimestre: %.2f\n", i+1, notas[i]);
        }
        System.out.printf("1º Semestre: %.2f\n", media1Semestre);
        System.out.printf("2º Semestre: %.2f\n", media2Semestre);
        System.out.printf("Média Final: %.2f\n", mediaFinal);

        scanner.close();
    }
}