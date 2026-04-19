import java.util.Scanner;
import java.lang.Math;

public class Q17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int l = sc.nextInt();
        int c = sc.nextInt();
        int[][] mat = new int[l][c];
        
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
        
        int maiorSomaL = Integer.MIN_VALUE;
        int idxL = -1;
        for (int i = 0; i < l; i++) {
            int maxAtual = mat[i][0];
            int maxTotal = mat[i][0];
            for (int j = 1; j < c; j++) {
                maxAtual = Math.max(mat[i][j], maxAtual + mat[i][j]);
                maxTotal = Math.max(maxTotal, maxAtual);
            }
            if (maxTotal > maiorSomaL) {
                maiorSomaL = maxTotal;
                idxL = i;
            }
        }
        
        int maiorSomaC = Integer.MIN_VALUE;
        int idxC = -1;
        for (int j = 0; j < c; j++) {
            int maxAtual = mat[0][j];
            int maxTotal = mat[0][j];
            for (int i = 1; i < l; i++) {
                maxAtual = Math.max(mat[i][j], maxAtual + mat[i][j]);
                maxTotal = Math.max(maxTotal, maxAtual);
            }
            if (maxTotal > maiorSomaC) {
                maiorSomaC = maxTotal;
                idxC = j;
            }
        }
        
        System.out.println("Maior soma contigua em linha: " + maiorSomaL);
        System.out.println("Linha da maior soma contigua: " + idxL);
        System.out.println("Maior soma contigua em coluna: " + maiorSomaC);
        System.out.println("Coluna da maior soma contigua: " + idxC);
        
        sc.close();
    }
}