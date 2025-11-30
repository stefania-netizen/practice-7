import java.util.Date;
import java.text.SimpleDateFormat;

public class DeveloperInfo {
    public static void main(String[] args) {
        String developerName = "Иванов";
        Date startDate = new Date();

        // Имитация времени сдачи задания (через 2 недели)
        Date endDate = new Date(startDate.getTime() + 14 * 24 * 60 * 60 * 1000L);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        System.out.println("Фамилия разработчика: " + developerName);
        System.out.println("Дата и время получения задания: " + sdf.format(startDate));
        System.out.println("Дата и время сдачи задания: " + sdf.format(endDate));
    }
}