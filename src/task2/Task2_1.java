package task2;

import java.lang.reflect.Method;

public class Task2_1 {
    public static void main(String[] args) {
        System.out.println("=== Задание 2.1 ===");
        System.out.println();

        // Получаем информацию о классе OldCalculator
        Class<?> clazz = OldCalculator.class;

        System.out.println("Анализируем класс: " + clazz.getSimpleName());
        System.out.println("----------------------------------------");

        // 1. Проверяем аннотацию у самого класса
        if (clazz.isAnnotationPresent(DeprecatedEx.class)) {
            // Получаем аннотацию класса
            DeprecatedEx classAnnotation = clazz.getAnnotation(DeprecatedEx.class);
            String message = classAnnotation.message();
            System.out.println("! класс '" + clazz.getSimpleName() +
                    "' устарел – альтернатива: '" + message + "'");
        }

        // 2. Получаем все методы класса
        Method[] methods = clazz.getDeclaredMethods();

        // 3. Проверяем каждый метод на наличие аннотации
        System.out.println();
        System.out.println("Проверяем методы:");
        for (Method method : methods) {
            if (method.isAnnotationPresent(DeprecatedEx.class)) {
                // Получаем аннотацию метода
                DeprecatedEx methodAnnotation = method.getAnnotation(DeprecatedEx.class);
                String message = methodAnnotation.message();
                System.out.println("! метод '" + method.getName() +
                        "()' устарел – альтернатива: '" + message + "'");
            } else {
                System.out.println("  метод '" + method.getName() + "()' - OK");
            }
        }

        System.out.println("----------------------------------------");
        System.out.println();

        // 4. Создаем объект и вызываем методы для демонстрации
        System.out.println("Вызов методов (они все еще работают):");
        System.out.println("----------------------------------------");

        OldCalculator calculator = new OldCalculator();

        // Вызываем устаревший метод
        System.out.print("Вызов sum(): ");
        calculator.sum(10, 5);

        // Вызываем обычный метод
        System.out.print("Вызов multiply(): ");
        calculator.multiply(4, 3);

        // Вызываем еще один устаревший метод
        System.out.print("Вызов oldMethod(): ");
        calculator.oldMethod();

        System.out.println("----------------------------------------");
        System.out.println("Примечание: методы помеченные @DeprecatedEx все еще работают,");
        System.out.println("аннотация только показывает предупреждение.");
    }
}
