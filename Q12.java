import java.util.Scanner;

public class Q12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int l = sc.nextInt();
        int c = sc.nextInt();
        int[] arr = new int[l * c];
        int idx = 0;
        
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                arr[idx++] = sc.nextInt();
            }
        }
        
        int r = sc.nextInt();
        int s = sc.nextInt();
        
        if (l * c != r * s) {
            System.out.println("Reorganizacao impossivel");
        } else {
            System.out.println("Matriz reorganizada:");
            idx = 0;
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < s; j++) {
                    System.out.print(arr[idx++] + (j == s - 1 ? "" : " "));
                }
                System.out.println();
            }
        }
        
        sc.close();
    }
}