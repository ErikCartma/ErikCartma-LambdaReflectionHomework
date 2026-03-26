package task1;

// Функциональный интерфейс с одним методом
interface Printable {
    void print();
}

public class Task1_1 {
    public static void main(String[] args) {
        System.out.println("=== Задание 1.1 ===");

        // Создаем лямбда выражение
        Printable printer = () -> {
            System.out.println("Привет, я лямбда-выражение!");
        };

        // Вызываем метод
        printer.print();

        // Еще один пример с параметром (хотя интерфейс без параметров)
        Printable anotherPrinter = () -> {
            String message = "Еще один способ";
            System.out.println(message);
        };

        anotherPrinter.print();
    }
}