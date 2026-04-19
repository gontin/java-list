import java.util.Scanner;

public class Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int l = sc.nextInt();
        int c = sc.nextInt();
        int[][] mat = new int[l][c];
        int maiorSoma = -1;
        
        for (int i = 0; i < l; i++) {
            int somaLinha = 0;
            for (int j = 0; j < c; j++) {
                mat[i][j] = sc.nextInt();
                somaLinha += mat[i][j];
            }
            System.out.println("Soma da linha " + i + ": " + somaLinha);
            if (somaLinha > maiorSoma) {
                maiorSoma = somaLinha;
            }
        }
        
        System.out.println("Maior soma: " + maiorSoma);
        
        sc.close();
    }
}