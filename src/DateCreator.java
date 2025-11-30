import java.util.Date;
import java.util.Calendar;
import java.util.Scanner;

public class DateCreator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите данные для создания даты:");
        System.out.print("Год: ");
        int year = scanner.nextInt();

        System.out.print("Месяц (1-12): ");
        int month = scanner.nextInt();

        System.out.print("Число: ");
        int day = scanner.nextInt();

        System.out.print("Часы: ");
        int hours = scanner.nextInt();

        System.out.print("Минуты: ");
        int minutes = scanner.nextInt();

        // Создание объекта Date
        Calendar cal = Calendar.getInstance();
        cal.set(year, month - 1, day, hours, minutes, 0);
        Date date = cal.getTime();

        // Создание объекта Calendar
        Calendar calendar = Calendar.getInstance();
        calendar.set(year, month - 1, day, hours, minutes, 0);

        System.out.println("Созданный объект Date: " + date);
        System.out.println("Созданный объект Calendar: " + calendar.getTime());

        scanner.close();
    }
}