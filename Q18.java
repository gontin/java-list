import java.util.Scanner;

public class Q18 {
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
        
        int picos = 0;
        int maxPico = Integer.MIN_VALUE;
        int maxI = -1;
        int maxJ = -1;
        
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                boolean e_pico = true;
                if (i > 0 && mat[i][j] <= mat[i-1][j]) e_pico = false;
                if (i < l-1 && mat[i][j] <= mat[i+1][j]) e_pico = false;
                if (j > 0 && mat[i][j] <= mat[i][j-1]) e_pico = false;
                if (j < c-1 && mat[i][j] <= mat[i][j+1]) e_pico = false;
                
                if (e_pico) {
                    picos++;
                    if (mat[i][j] > maxPico) {
                        maxPico = mat[i][j];
                        maxI = i;
                        maxJ = j;
                    }
                }
            }
        }
        
        System.out.println("Quantidade de pontos de pico: " + picos);
        System.out.println("Posicao do maior ponto de pico: " + maxI + " " + maxJ);
        System.out.println("Valor do maior ponto de pico: " + maxPico);
        
        sc.close();
    }
}