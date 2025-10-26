import java.util.Scanner;

public class soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        // System.out.println(prima(n));
        while (n-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();

            int count = 0;
            for (int i = a; i <= b; i++) {
                if (hampir(i) && !prima(i)) {
                    count++;
                    // System.out.println(i);
                }
            }
            System.out.println(count);
        }
    }

    static boolean prima(int a) {
        for (int i = 2; i <= a / 2; i++) {
            if (a % i == 0) {
                return false;
            }
        }
        return true;
    }

    static boolean hampir(int a) {
        for (int i = 2; i <= a / 2; i++) {
            if (!prima(i) && a % i == 0) {
                return false;
            }
        }
        return true;
    }
}
