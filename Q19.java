import java.util.Scanner;

public class Q19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int[][] mat = new int[n][n];
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
        
        int somaRef = 0;
        for (int j = 0; j < n; j++) somaRef += mat[0][j];
        
        int inc = 0;
        for (int i = 0; i < n; i++) {
            int sl = 0;
            int scol = 0;
            for (int j = 0; j < n; j++) {
                sl += mat[i][j];
                scol += mat[j][i];
            }
            if (i > 0 && sl != somaRef) inc++;
            if (scol != somaRef) inc++;
        }
        
        int dp = 0;
        int ds = 0;
        for (int i = 0; i < n; i++) {
            dp += mat[i][i];
            ds += mat[i][n-1-i];
        }
        
        if (dp != somaRef) inc++;
        if (ds != somaRef) inc++;
        
        if (inc == 0) {
            System.out.println("Matriz consistente: sim");
            System.out.println("Valor comum das somas: " + somaRef);
        } else {
            System.out.println("Matriz consistente: nao");
            System.out.println("Quantidade de estruturas com soma diferente da primeira linha: " + inc);
        }
        
        sc.close();
    }
}