import java.util.Date;

public class DateTest {
    public static void main(String[] args) {
        long[] timeValues = {10000L, 100000L, 1000000L, 10000000L,
                100000000L, 1000000000L, 10000000000L};

        System.out.println("=== Класс Date ===");
        for (long time : timeValues) {
            Date date = new Date(time);
            System.out.println("Время " + time + " мс: " + date.toString());
        }
    }
}
