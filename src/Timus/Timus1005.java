package Timus;
import java.util.Scanner;
public class Timus1005 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] w = new int[n];
        int total = 0;
        for (int i = 0; i < n; i++) {
            w[i] = in.nextInt();
            total += w[i];
        }
        int minDiff = total; // изначально максимально возможная разность
        // Перебираем все возможные маски (от 0 до 2^n - 1)
        int masks = 1 << n; // 2^n
        for (int mask = 0; mask < masks; mask++) {
            int sum1 = 0;
            for (int i = 0; i < n; i++) {
                // Если i-й бит установлен, камень идет в первую кучу
                if ((mask & (1 << i)) != 0) {
                    sum1 += w[i];
                }
            }
            int sum2 = total - sum1;
            int diff = Math.abs(sum1 - sum2);
            if (diff < minDiff) {
                minDiff = diff;
            }
        }
        System.out.println(minDiff);
        in.close();
    }
}
