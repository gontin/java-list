import java.util.Scanner;
import java.util.Locale;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        
        int n = sc.nextInt();
        double[] vet = new double[n];
        double soma = 0;
        double maior = -1;
        double menor = 999999;
        int cont = 0;
        
        for (int i = 0; i < n; i++) {
            vet[i] = sc.nextDouble();
            soma += vet[i];
            
            if (vet[i] > maior) maior = vet[i];
            if (vet[i] < menor) menor = vet[i];
            if (vet[i] >= 7.0) cont++;
        }
        
        double media = soma / n;
        
        System.out.printf("Maior nota: %.1f\n", maior);
        System.out.printf("Menor nota: %.1f\n", menor);
        System.out.printf("Media da turma: %.2f\n", media);
        System.out.println("Quantidade de aprovados: " + cont);
        
        sc.close();
    }
}