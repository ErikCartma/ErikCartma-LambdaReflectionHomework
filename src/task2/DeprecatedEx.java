package task2;

import java.lang.annotation.*;

// Аннотация будет доступна во время выполнения программы
@Retention(RetentionPolicy.RUNTIME)
// Аннотацию можно применять к классам и методам
@Target({ElementType.TYPE, ElementType.METHOD})
public @interface DeprecatedEx {
    // Поле с сообщением об альтернативе
    String message();
}