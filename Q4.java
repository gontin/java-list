import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int[] vet = new int[n];
        
        for (int i = 0; i < n; i++) {
            vet[i] = sc.nextInt();
        }
        
        int x = sc.nextInt();
        int pos = -1;
        
        for (int i = 0; i < n; i++) {
            if (vet[i] == x) {
                pos = i;
                break;
            }
        }
        
        if (pos != -1) {
            System.out.println("Codigo encontrado");
            System.out.println("Primeira posicao: " + pos);
        } else {
            System.out.println("Codigo nao encontrado");
        }
        
        sc.close();
    }
}