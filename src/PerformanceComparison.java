import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class PerformanceComparison {
    public static void main(String[] args) {
        int elementsCount = 100000;

        // Сравнение добавления элементов
        System.out.println("=== СРАВНЕНИЕ ArrayList и LinkedList ===");

        // ArrayList - добавление в конец
        long startTime = System.nanoTime();
        List<Integer> arrayList = new ArrayList<>();
        for (int i = 0; i < elementsCount; i++) {
            arrayList.add(i);
        }
        long arrayListAddTime = System.nanoTime() - startTime;

        // LinkedList - добавление в конец
        startTime = System.nanoTime();
        List<Integer> linkedList = new LinkedList<>();
        for (int i = 0; i < elementsCount; i++) {
            linkedList.add(i);
        }
        long linkedListAddTime = System.nanoTime() - startTime;

        // Сравнение вставки в начало
        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            arrayList.add(0, i);
        }
        long arrayListInsertTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            linkedList.add(0, i);
        }
        long linkedListInsertTime = System.nanoTime() - startTime;

        // Сравнение поиска
        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            arrayList.get(i * 100);
        }
        long arrayListSearchTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            linkedList.get(i * 100);
        }
        long linkedListSearchTime = System.nanoTime() - startTime;

        // Сравнение удаления
        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            arrayList.remove(0);
        }
        long arrayListRemoveTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            linkedList.remove(0);
        }
        long linkedListRemoveTime = System.nanoTime() - startTime;

        // Вывод результатов
        System.out.println("Добавление " + elementsCount + " элементов:");
        System.out.println("ArrayList: " + arrayListAddTime / 1000000 + " мс");
        System.out.println("LinkedList: " + linkedListAddTime / 1000000 + " мс");

        System.out.println("\nВставка 1000 элементов в начало:");
        System.out.println("ArrayList: " + arrayListInsertTime / 1000000 + " мс");
        System.out.println("LinkedList: " + linkedListInsertTime / 1000000 + " мс");

        System.out.println("\nПоиск 1000 элементов:");
        System.out.println("ArrayList: " + arrayListSearchTime / 1000000 + " мс");
        System.out.println("LinkedList: " + linkedListSearchTime / 1000000 + " мс");

        System.out.println("\nУдаление 1000 элементов из начала:");
        System.out.println("ArrayList: " + arrayListRemoveTime / 1000000 + " мс");
        System.out.println("LinkedList: " + linkedListRemoveTime / 1000000 + " мс");
    }
}
