import java.util.Scanner;

public class Q20 {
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
        
        int k = sc.nextInt();
        int maxComp = 0;
        int linhaIdx = -1;
        int idxIni = -1;
        int idxFim = -1;
        
        for (int i = 0; i < l; i++) {
            int compAtual = 0;
            int iniAtual = -1;
            
            for (int j = 0; j < c; j++) {
                if (mat[i][j] > k) {
                    if (compAtual == 0) iniAtual = j;
                    compAtual++;
                    if (compAtual > maxComp) {
                        maxComp = compAtual;
                        linhaIdx = i;
                        idxIni = iniAtual;
                        idxFim = j;
                    }
                } else {
                    compAtual = 0;
                }
            }
        }
        
        System.out.println("Maior sequencia acima de " + k + ": " + maxComp);
        System.out.println("Linha da sequencia: " + linhaIdx);
        System.out.println("Indice inicial: " + idxIni);
        System.out.println("Indice final: " + idxFim);
        
        sc.close();
    }
}