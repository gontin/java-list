import java.util.Scanner;
import java.util.Locale;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        
        int n = sc.nextInt();
        double[] vet = new double[n];
        double totalAntes = 0;
        double totalDepois = 0;
        
        for (int i = 0; i < n; i++) {
            vet[i] = sc.nextDouble();
            totalAntes += vet[i];
        }
        
        int p = sc.nextInt();
        double mult = 1.0 + (p / 100.0);
        
        System.out.println("Novos precos:");
        for (int i = 0; i < n; i++) {
            double novo = vet[i] * mult;
            totalDepois += novo;
            System.out.printf("%.2f ", novo);
        }
        System.out.println();
        
        System.out.printf("Total antes do reajuste: %.2f\n", totalAntes);
        System.out.printf("Total depois do reajuste: %.2f\n", totalDepois);
        
        sc.close();
    }
}