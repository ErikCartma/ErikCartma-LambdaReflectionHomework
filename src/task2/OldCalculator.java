package task2;

// Помечаем весь класс как устаревший
@DeprecatedEx(message = "Используйте новый класс NewCalculator вместо этого")
public class OldCalculator {

    // Помечаем метод как устаревший
    @DeprecatedEx(message = "Используйте метод add(int a, int b)")
    public void sum(int a, int b) {
        System.out.println("Сумма " + a + " + " + b + " = " + (a + b));
    }

    // Обычный метод без аннотации
    public void multiply(int a, int b) {
        System.out.println("Произведение " + a + " * " + b + " = " + (a * b));
    }

    // Еще один устаревший метод
    @DeprecatedEx(message = "Этот метод больше не нужен, используйте divide()")
    public void oldMethod() {
        System.out.println("Это старый метод, который не рекомендуется использовать");
    }
}