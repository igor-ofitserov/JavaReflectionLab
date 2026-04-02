package task3;

import java.lang.reflect.Method;
import task2.DataContainer;

public class DynamicMethodRunner {

    /**
     * Метод для динамічного виклику методу за іменем та параметрами.
     */
    public static Object call(Object obj, String methodName, Object... params) throws Exception {
        Class<?>[] paramTypes = new Class[params.length];
        for (int i = 0; i < params.length; i++) {
            paramTypes[i] = params[i].getClass();
        }

        try {
            // Шукаємо метод у класі об'єкта
            Method method = obj.getClass().getMethod(methodName, paramTypes);
            return method.invoke(obj, params);
        } catch (NoSuchMethodException e) {
            // Якщо метод не знайдено, кидаємо наше власне виключення
            throw new FunctionNotFoundException("Метод '" + methodName + "' не знайдено в об'єкті " + obj.getClass().getSimpleName());
        }
    }

    public static void main(String[] args) {
        // Створюємо об'єкт для тестування (з пакету task2)
        DataContainer container = new DataContainer();

        System.out.println("--- Тестування динамічного виклику ---");

        try {
            // 1. Успішний виклик існуючого методу
            System.out.println("Спроба викликати 'showWelcomeMessage'...");
            call(container, "showWelcomeMessage");

            // 2. Спроба викликати неіснуючий метод
            System.out.println("\nСпроба викликати 'fakeMethod'...");
            call(container, "fakeMethod");

        } catch (FunctionNotFoundException e) {
            // Це повідомлення має з'явитися у консолі для звіту (червоним або з префіксом)
            System.err.println("ПОМИЛКА: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}