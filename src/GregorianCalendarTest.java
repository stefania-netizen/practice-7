import java.util.GregorianCalendar;

public class GregorianCalendarTest {
    public static void main(String[] args) {
        // Часть 1: Отображение текущей даты
        GregorianCalendar currentDate = new GregorianCalendar();

        int currentYear = currentDate.get(GregorianCalendar.YEAR);
        int currentMonth = currentDate.get(GregorianCalendar.MONTH);
        int currentDay = currentDate.get(GregorianCalendar.DAY_OF_MONTH);

        System.out.println("=== Часть 1: Текущая дата ===");
        System.out.println("Текущий год: " + currentYear);
        System.out.println("Текущий месяц: " + (currentMonth + 1) + " (от 0 до 11: " + currentMonth + ")");
        System.out.println("Текущий день: " + currentDay);

        // Часть 2: Установка времени 1234567898765L
        GregorianCalendar customDate = new GregorianCalendar();
        customDate.setTimeInMillis(1234567898765L);

        int customYear = customDate.get(GregorianCalendar.YEAR);
        int customMonth = customDate.get(GregorianCalendar.MONTH);
        int customDay = customDate.get(GregorianCalendar.DAY_OF_MONTH);

        System.out.println("\n=== Часть 2: Дата для времени 1234567898765L ===");
        System.out.println("Год: " + customYear);
        System.out.println("Месяц: " + (customMonth + 1) + " (от 0 до 11: " + customMonth + ")");
        System.out.println("День: " + customDay);
        System.out.println("Полная дата: " + customDate.getTime());
    }
}