import java.util.Scanner;
import java.util.Locale;

public class Q13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        
        int l = sc.nextInt();
        int c = sc.nextInt();
        int[][] mat = new int[l][c];
        int soma = 0;
        int maior = -1;
        
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                mat[i][j] = sc.nextInt();
                soma += mat[i][j];
                if (mat[i][j] > maior) maior = mat[i][j];
            }
        }
        
        int k = sc.nextInt();
        int cont = 0;
        
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                if (mat[i][j] > k) cont++;
            }
        }
        
        double media = (double) soma / (l * c);
        
        System.out.printf("Media dos elementos: %.2f\n", media);
        System.out.println("Maior elemento: " + maior);
        System.out.println("Quantidade acima de " + k + ": " + cont);
        
        sc.close();
    }
}