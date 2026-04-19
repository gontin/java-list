import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int[] vet = new int[n];
        int maior = -1;
        int menor = 9999999;
        int maiorDif = 0;
        
        for (int i = 0; i < n; i++) {
            vet[i] = sc.nextInt();
            if (vet[i] > maior) maior = vet[i];
            if (vet[i] < menor) menor = vet[i];
            
            if (i > 0) {
                int dif = vet[i] - vet[i-1];
                if (dif > maiorDif) {
                    maiorDif = dif;
                }
            }
        }
        
        System.out.println("Maior producao: " + maior);
        System.out.println("Menor producao: " + menor);
        System.out.println("Maior crescimento consecutivo: " + maiorDif);
        
        sc.close();
    }
}