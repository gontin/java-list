import java.util.Scanner;
import java.lang.Math;

public class Q16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int[][] mat = new int[n][n];
        boolean simetrica = true;
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
        
        int maxDif = -1;
        int termMax = -1;
        
        for (int i = 0; i < n; i++) {
            int saidas = 0;
            int chegadas = 0;
            for (int j = 0; j < n; j++) {
                saidas += mat[i][j];
                chegadas += mat[j][i];
                if (mat[i][j] != mat[j][i]) simetrica = false;
            }
            System.out.println("Saidas do terminal " + i + ": " + saidas);
            System.out.println("Chegadas no terminal " + i + ": " + chegadas);
            
            int dif = Math.abs(saidas - chegadas);
            if (dif > maxDif) {
                maxDif = dif;
                termMax = i;
            }
        }
        
        System.out.println("Terminal com maior diferenca absoluta entre saidas e chegadas: " + termMax);
        System.out.println("Matriz simetrica: " + (simetrica ? "sim" : "nao"));
        
        sc.close();
    }
}