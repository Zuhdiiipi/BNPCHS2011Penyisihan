import java.util.Scanner;

public class soal2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int a = sc.nextInt();
            int d = sc.nextInt();
            // int array[] = new int[a];
            int sum = 0;
            boolean cek = false;
            for (int j = 0; j < a; j++) {
                int input = sc.nextInt();
                if (input == 0) {
                    cek = true;
                }
            }
            for (int j = 2; j <= d; j++) {
                if (cek) {
                    sum += Math.pow(a, j-1)*(a-1);
                } else {
                    sum += Math.pow(a,j);                    
                }
            }
            System.out.println(sum + a);

        }
    }
}
