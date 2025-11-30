import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Scanner;

public class DateComparison {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");

        System.out.print("Введите дату в формате дд.мм.гггг: ");
        String inputDateStr = scanner.nextLine();

        try {
            Date userDate = sdf.parse(inputDateStr);
            Date currentDate = new Date();

            System.out.println("Текущая дата: " + sdf.format(currentDate));
            System.out.println("Введенная дата: " + sdf.format(userDate));

            if (userDate.before(currentDate)) {
                System.out.println("Введенная дата РАНЬШЕ текущей");
            } else if (userDate.after(currentDate)) {
                System.out.println("Введенная дата ПОЗЖЕ текущей");
            } else {
                System.out.println("Даты РАВНЫ");
            }
        } catch (ParseException e) {
            System.out.println("Ошибка: неверный формат даты");
        }

        scanner.close();
    }
}