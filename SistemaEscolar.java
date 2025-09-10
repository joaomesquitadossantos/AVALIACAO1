import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];
        double[] mediasBimestrais = new double[4];
        double[] mediasSemestrais = new double[2];

        System.out.println("Digite as 8 notas anuais do aluno:");

        // Receber as 8 notas anuais
        for (int i = 0; i < 8; i++) {
            System.out.print((i + 1) + "º Nota: ");
            notas[i] = scanner.nextDouble();
        }

        // Calcular médias bimestrais (duas notas por bimestre)
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[2*i] + notas[2*i + 1]) / 2;
        }

        // Calcular médias semestrais (duas médias bimestrais por semestre)
        for (int i = 0; i < 2; i++) {
            mediasSemestrais[i] = (mediasBimestrais[2*i] + mediasBimestrais[2*i + 1]) / 2;
        }

        // Calcular média final (média das duas médias semestrais)
        double mediaFinal = (mediasSemestrais[0] + mediasSemestrais[1]) / 2;

        // Exibir os resultados
        System.out.println("\nResultados:");
        System.out.println("1º Bimestre: " + mediasBimestrais[0]);
        System.out.println("2º Bimestre: " + mediasBimestrais[1]);
        System.out.println("1º Semestre: " + mediasSemestrais[0]);
        System.out.println("----------------------");
        System.out.println("3º Bimestre: " + mediasBimestrais[2]);
        System.out.println("4º Bimestre: " + mediasBimestrais[3]);
        System.out.println("2º Semestre: " + mediasSemestrais[1]);
        System.out.println("----------------------");
        System.out.println("Média Final: " + mediaFinal);

        scanner.close();
    }
}
