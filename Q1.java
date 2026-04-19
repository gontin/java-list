import java.util.Scanner;
import java.util.Locale;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        
        int n = sc.nextInt();
        int[] vet = new int[n];
        int soma = 0;
        
        for (int i = 0; i < n; i++) {
            vet[i] = sc.nextInt();
            soma += vet[i];
        }
        
        double media = (double) soma / n;
        int cont = 0;
        
        for (int i = 0; i < n; i++) {
            if (vet[i] > media) {
                cont++;
            }
        }
        
        System.out.println("Consumo total: " + soma);
        System.out.printf("Consumo medio: %.2f\n", media);
        System.out.println("Dias acima da media: " + cont);
        
        sc.close();
    }
}