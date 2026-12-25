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

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите два целых числа: ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.println("Произведение: " + multiply(a, b));
    }
}
