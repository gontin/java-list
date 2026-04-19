import java.util.Scanner;

public class Q15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int[][] mat = new int[n][n];
        boolean diagZero = true;
        int maxFora = -1;
        int idxI = -1;
        int idxJ = -1;
        int minSomaL = 9999999;
        int linhaMin = -1;
        
        for (int i = 0; i < n; i++) {
            int somaL = 0;
            for (int j = 0; j < n; j++) {
                mat[i][j] = sc.nextInt();
                somaL += mat[i][j];
                
                if (i == j && mat[i][j] != 0) diagZero = false;
                if (i != j && mat[i][j] > maxFora) {
                    maxFora = mat[i][j];
                    idxI = i;
                    idxJ = j;
                }
            }
            if (somaL < minSomaL) {
                minSomaL = somaL;
                linhaMin = i;
            }
        }
        
        System.out.println("Diagonal principal com zeros: " + (diagZero ? "sim" : "nao"));
        System.out.println("Maior valor fora da diagonal: " + maxFora + " (" + idxI + "," + idxJ + ")");
        System.out.println("Linha com menor soma: " + linhaMin);
        
        sc.close();
    }
}