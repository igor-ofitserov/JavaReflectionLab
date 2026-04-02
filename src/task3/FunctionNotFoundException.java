package task3;

/**
 * Власне виключення для ситуацій, коли метод не знайдено в об'єкті.
 */
public class FunctionNotFoundException extends Exception {
    public FunctionNotFoundException(String message) {
        super(message);
    }
}