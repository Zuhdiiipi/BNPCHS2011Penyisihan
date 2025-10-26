import java.util.Scanner;

public class soal1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int t = sc.nextInt();

            double result = Math.pow(t,3) - Math.pow(t-2,3);
             System.out.println((int)result);
        }
    }
}
