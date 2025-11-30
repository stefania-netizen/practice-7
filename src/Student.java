import java.util.Date;
import java.text.SimpleDateFormat;

public class Student {
    private String name;
    private Date birthDate;

    public Student(String name, Date birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }

    public String getName() {
        return name;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public String getFormattedBirthDate(String formatType) {
        SimpleDateFormat sdf;

        switch (formatType.toLowerCase()) {
            case "short":
                sdf = new SimpleDateFormat("dd.MM.yy");
                break;
            case "medium":
                sdf = new SimpleDateFormat("dd MMM yyyy");
                break;
            case "full":
                sdf = new SimpleDateFormat("EEEE, d MMMM yyyy 'г.'");
                break;
            default:
                sdf = new SimpleDateFormat("dd.MM.yyyy");
        }

        return sdf.format(birthDate);
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', birthDate=" + getFormattedBirthDate("medium") + "}";
    }

    // Тестовый метод
    public static void main(String[] args) {
        Student student = new Student("Петров", new Date());
        System.out.println(student.toString());
        System.out.println("Короткий формат: " + student.getFormattedBirthDate("short"));
        System.out.println("Средний формат: " + student.getFormattedBirthDate("medium"));
        System.out.println("Полный формат: " + student.getFormattedBirthDate("full"));
    }
}