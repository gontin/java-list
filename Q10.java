import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int l = sc.nextInt();
        int c = sc.nextInt();
        int[][] mat = new int[l][c];
        
        int maxL = -1;
        int idxL = -1;
        
        for (int i = 0; i < l; i++) {
            int somaL = 0;
            for (int j = 0; j < c; j++) {
                mat[i][j] = sc.nextInt();
                somaL += mat[i][j];
            }
            System.out.println("Soma da linha " + i + ": " + somaL);
            if (somaL > maxL) {
                maxL = somaL;
                idxL = i;
            }
        }
        
        int maxC = -1;
        int idxC = -1;
        
        for (int j = 0; j < c; j++) {
            int somaC = 0;
            for (int i = 0; i < l; i++) {
                somaC += mat[i][j];
            }
            System.out.println("Soma da coluna " + j + ": " + somaC);
            if (somaC > maxC) {
                maxC = somaC;
                idxC = j;
            }
        }
        
        System.out.println("Linha com maior soma: " + idxL);
        System.out.println("Coluna com maior soma: " + idxC);
        
        sc.close();
    }
}