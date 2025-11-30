import java.util.Random;

public class RandomTest {
    public static void main(String[] args) {
        Random random = new Random(1000);

        System.out.println("=== Класс Random (начальное значение 1000) ===");
        System.out.println("Первые 50 случайных чисел от 0 до 100:");

        for (int i = 1; i <= 50; i++) {
            System.out.print(random.nextInt(100) + " ");
            if (i % 10 == 0) {
                System.out.println(); // Переход на новую строку каждые 10 чисел
            }
        }
    }
}