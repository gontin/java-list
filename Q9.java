import java.util.Scanner;

public class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int[][] mat = new int[n][n];
        int dp = 0;
        int ds = 0;
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = sc.nextInt();
                if (i == j) dp += mat[i][j];
                if (i + j == n - 1) ds += mat[i][j];
            }
        }
        
        int somaTotal = dp + ds;
        if (n % 2 != 0) {
            int meio = n / 2;
            somaTotal -= mat[meio][meio];
        }
        
        System.out.println("Soma da diagonal principal: " + dp);
        System.out.println("Soma da diagonal secundaria: " + ds);
        System.out.println("Soma total das diagonais sem repetir o centro: " + somaTotal);
        
        sc.close();
    }
}