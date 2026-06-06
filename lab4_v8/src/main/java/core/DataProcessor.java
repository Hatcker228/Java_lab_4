package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DataProcessor {

    /**
     * Вариант 8: Сортирует только положительные элементы,
     * оставляя отрицательные и нули на своих местах.
     * Пример: { 9, -1, 3, 7, -5, -7, 1, 3 } → { 1, -1, 3, 3, -5, -7, 7, 9 }
     */
    public static List<Integer> processData(List<Integer> list) {
        // Запоминаем индексы положительных элементов
        List<Integer> positiveIndexes = new ArrayList<>();
        // Запоминаем сами положительные значения
        List<Integer> positiveValues = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) > 0) {
                positiveIndexes.add(i);
                positiveValues.add(list.get(i));
            }
        }

        // Сортируем только положительные значения
        Collections.sort(positiveValues);

        // Вставляем отсортированные значения обратно на те же индексы
        for (int i = 0; i < positiveIndexes.size(); i++) {
            list.set(positiveIndexes.get(i), positiveValues.get(i));
        }

        return list;
    }

    public static List<String> processPipeline(String[] inputLines) {
        List<Integer> numbers = new ArrayList<>();
        for (String line : inputLines) {
            try {
                numbers.add(Integer.parseInt(line.trim()));
            } catch (NumberFormatException e) {
                System.err.println("Ошибка: не число - " + line);
            }
        }

        processData(numbers);

        List<String> result = new ArrayList<>();
        for (Integer num : numbers) {
            result.add(String.valueOf(num));
        }

        return result;
    }
}
