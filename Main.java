import java.util.Scanner;

public class Main {
    static long multiply(int a, int b) {
        long result = 0;
        long value = a;
        // Переводим в long до взятия модуля, чтобы учесть минимум int
        long count = Math.abs((long) b);

        while (count > 0) {
            // Если число нечётное, добавляем одну копию value
            if ((count & 1) == 1) {
                result += value;
            }
            value <<= 1;
            count >>= 1;
        }

        return b < 0 ? -result : result;
    }

    static long multiplyRecursive(int a, int b) {
        if (b == 0) return 0;
        long half = multiplyRecursive(a, b / 2);
        long result = half + half;
        if (b % 2 == 1) result += a;
        if (b % 2 == -1) result -= a;
        return result;
    }

    static long multiplyByBits(int a, int b) {
        long n = Math.abs((long) b);
        long result = 0;
        // Берём только те разряды, где стоит единица
        while (n > 0) {
            int bit = Long.numberOfTrailingZeros(n);
            result += (long) a << bit;
            n &= n - 1;
        }
        return b < 0 ? -result : result;
    }

    static long multiplyFromLeft(int a, int b) {
        long n = Math.abs((long) b);
        long result = 0;
        for (long bit = Long.highestOneBit(n); bit > 0; bit >>= 1) {
            result += result;
            if ((n & bit) != 0) result += a;
        }
        return b < 0 ? -result : result;
    }

    static long multiplyByDigits(int a, int b) {
        long n = Math.abs((long) b);
        long value = a;
        long result = 0;
        while (n > 0) {
            int digit = (int) (n % 10);
            for (int i = 0; i < digit; i++) {
                result += value;
            }
            n /= 10;
            // Для следующего разряда увеличиваем число в 10 раз (8 + 2)
            if (n > 0) value = (value << 3) + (value << 1);
        }
        return b < 0 ? -result : result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите два целых числа: ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.println("Удвоение: " + multiply(a, b));
        System.out.println("Рекурсия: " + multiplyRecursive(a, b));
        System.out.println("По единичным битам: " + multiplyByBits(a, b));
        System.out.println("От старшего бита: " + multiplyFromLeft(a, b));
        System.out.println("По десятичным цифрам: " + multiplyByDigits(a, b));
    }
}
