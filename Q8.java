import java.util.Scanner;
import java.util.Locale;

public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        
        int l = sc.nextInt();
        int c = sc.nextInt();
        double[][] mat = new double[l][c];
        int aprovados = 0;
        
        for (int i = 0; i < l; i++) {
            double somaL = 0;
            for (int j = 0; j < c; j++) {
                mat[i][j] = sc.nextDouble();
                somaL += mat[i][j];
            }
            double mediaL = somaL / c;
            System.out.printf("Media do aluno %d: %.2f\n", i, mediaL);
            if (mediaL >= 7.0) aprovados++;
        }
        
        for (int j = 0; j < c; j++) {
            double somaC = 0;
            for (int i = 0; i < l; i++) {
                somaC += mat[i][j];
            }
            System.out.printf("Media da avaliacao %d: %.2f\n", j, (somaC / l));
        }
        
        System.out.println("Quantidade de alunos aprovados: " + aprovados);
        
        sc.close();
    }
}