package task1;

import java.util.function.Predicate;

public class Task1_2 {
    public static void main(String[] args) {
        System.out.println("=== Задание 1.2 ===");

        // 1. Проверка что строка не null
        Predicate<String> isNotNull = (String str) -> {
            return str != null;
        };

        // 2. Проверка что строка не пустая
        Predicate<String> isNotEmpty = (String str) -> {
            return !str.isEmpty();
        };

        // 3. Объединяем через and()
        Predicate<String> isValid = isNotNull.and(isNotEmpty);

        // Тестируем разные строки
        String[] testStrings = {null, "", "Hello", "   ", "World", "Java"};

        System.out.println("Результаты проверок:");
        for (String str : testStrings) {
            String displayStr = (str == null) ? "null" : "\"" + str + "\"";
            boolean result = isValid.test(str);
            System.out.println(displayStr + " -> " + result);
        }
    }
}