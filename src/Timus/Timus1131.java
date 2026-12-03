package Timus;
import java.util.Scanner;
public class Timus1131 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long n = in.nextLong();
        long k = in.nextLong();
        if (n == 1) {
            System.out.println(0);
            in.close();
            return;
        }
        if (k == 1) {
            System.out.println(n - 1);
            in.close();
            return;
        }
        long computers = 1;
        long hours = 0;
        // Пока количество компьютеров меньше K+1 и меньше N, удваиваем
        while (computers < k + 1 && computers < n) {
            computers *= 2;
            hours++;
        }
        if (computers >= n) {
            System.out.println(hours);
        } else {
            long remaining = n - computers;
            hours += (remaining + k - 1) / k; // округление вверх
            System.out.println(hours);
        }
        in.close();
    }
}
