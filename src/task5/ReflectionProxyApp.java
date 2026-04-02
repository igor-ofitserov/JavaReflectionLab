package task5;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

// 1. Інтерфейс, який ми будемо "проксіювати"
interface Service {
    void executeTask(String taskName);
}

// 2. Реальний об'єкт (Target)
class ServiceImpl implements Service {
    @Override
    public void executeTask(String taskName) {
        try {
            // Імітація роботи (затримка 150 мс)
            Thread.sleep(150);
            System.out.println("   [Виконання]: Робота над '" + taskName + "' завершена.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

// 3. Універсальний обробник для Профілювання та Трасування
class PerformanceHandler implements InvocationHandler {
    private final Object target;

    public PerformanceHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        // Трасування: логуємо вхідні дані
        System.out.println(">>> ТРАСУВАННЯ: Виклик методу '" + method.getName() + "'");
        if (args != null && args.length > 0) {
            System.out.println("    Аргументи: " + args[0]);
        }

        // Профілювання: заміряємо час
        long startTime = System.nanoTime();

        // Виклик реального методу
        Object result = method.invoke(target, args);

        long endTime = System.nanoTime();
        long duration = (endTime - startTime) / 1_000_000; // переводимо в мілісекунди

        System.out.println(">>> ПРОФІЛЮВАННЯ: Метод виконано за " + duration + " мс\n");

        return result;
    }
}

public class ReflectionProxyApp {
    public static void main(String[] args) {
        // Створюємо реальний об'єкт
        Service realService = new ServiceImpl();

        // Створюємо динамічний проксі
        Service proxyService = (Service) Proxy.newProxyInstance(
                Service.class.getClassLoader(),
                new Class<?>[]{Service.class},
                new PerformanceHandler(realService)
        );

        // Викликаємо метод через проксі
        System.out.println("--- Запуск тестування Proxy ---");
        proxyService.executeTask("Аналіз бази даних");
        proxyService.executeTask("Генерація звіту");
    }
}