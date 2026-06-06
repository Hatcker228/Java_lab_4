package core;

import java.util.ArrayList;
import java.util.List;

public class DataProcessor {

    public static List<Integer> processData(List<Integer> list) {
        int left = 0;
        int right = list.size() - 1;

        while (left < right) {
            int temp = list.get(left);
            list.set(left, list.get(right));
            list.set(right, temp);
            left++;
            right--;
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