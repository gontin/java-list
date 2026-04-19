import java.util.Scanner;
import java.util.Locale;

public class Q14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        
        int l = sc.nextInt();
        int c = sc.nextInt();
        int[][] mat = new int[l][c];
        int somaTotal = 0;
        int maxSomaL = -1;
        int idxL = -1;
        
        for (int i = 0; i < l; i++) {
            int somaL = 0;
            for (int j = 0; j < c; j++) {
                mat[i][j] = sc.nextInt();
                somaL += mat[i][j];
                somaTotal += mat[i][j];
            }
            if (somaL > maxSomaL) {
                maxSomaL = somaL;
                idxL = i;
            }
        }
        
        int minSomaC = 9999999;
        int idxC = -1;
        for (int j = 0; j < c; j++) {
            int somaC = 0;
            for (int i = 0; i < l; i++) {
                somaC += mat[i][j];
            }
            if (somaC < minSomaC) {
                minSomaC = somaC;
                idxC = j;
            }
        }
        
        double media = (double) somaTotal / (l * c);
        int cont = 0;
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                if (mat[i][j] > media) cont++;
            }
        }
        
        System.out.println("Linha com maior soma: " + idxL);
        System.out.println("Coluna com menor soma: " + idxC);
        System.out.printf("Media geral: %.2f\n", media);
        System.out.println("Quantidade acima da media: " + cont);
        
        sc.close();
    }
}