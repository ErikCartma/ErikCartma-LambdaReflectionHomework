package task1;

import java.util.function.Predicate;

public class Task1_3 {
    public static void main(String[] args) {
        System.out.println("=== Задание 1.3 ===");

        // Проверка: начинается с J или N
        Predicate<String> startsWithJOrN = (String str) -> {
            if (str == null || str.isEmpty()) {
                return false;
            }
            char firstLetter = str.charAt(0);
            return firstLetter == 'J' || firstLetter == 'N';
        };

        // Проверка: заканчивается на A
        Predicate<String> endsWithA = (String str) -> {
            if (str == null || str.isEmpty()) {
                return false;
            }
            char lastLetter = str.charAt(str.length() - 1);
            return lastLetter == 'A';
        };

        // Объединяем оба условия
        Predicate<String> checkCondition = startsWithJOrN.and(endsWithA);

        // Тестируем
        String[] testStrings = {"Java", "Nova", "Python", "JAVA", "Nebula", "Jana", "Nina", "Julia"};

        System.out.println("Проверка строк (начинаются с J/N и заканчиваются на A):");
        for (String str : testStrings) {
            if (checkCondition.test(str)) {
                System.out.println("✓ " + str + " - подходит");
            } else {
                System.out.println("✗ " + str + " - не подходит");
            }
        }
    }
}