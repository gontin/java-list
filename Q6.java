import java.util.Scanner;
import java.util.Locale;
import java.util.Arrays;

public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        
        int n = sc.nextInt();
        double[] vet = new double[n];
        
        for (int i = 0; i < n; i++) {
            vet[i] = sc.nextDouble();
        }
        
        double[] copia = vet.clone();
        Arrays.sort(copia);
        
        double menor = copia[0];
        double maior = copia[n-1];
        
        System.out.printf("Melhor tempo: %.1f\n", menor);
        System.out.printf("Pior tempo: %.1f\n", maior);
        System.out.println("Tres melhores tempos:");
        System.out.printf("%.1f %.1f %.1f\n", copia[0], copia[1], copia[2]);
        
        sc.close();
    }
}