package task1;

import java.lang.reflect.*;
import java.util.Scanner;

public class TypeInspector {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть повне ім'я класу (наприклад, java.lang.String):");
        String className = scanner.nextLine();

        try {
            // Отримуємо об'єкт Class за іменем
            Class<?> clazz = Class.forName(className);
            printClassSummary(clazz);
        } catch (ClassNotFoundException e) {
            System.err.println("Помилка: Клас '" + className + "' не знайдено.");
        }
    }

    public static void printClassSummary(Class<?> clazz) {
        System.out.println("\n--- Аналіз типу: " + clazz.getName() + " ---");

        // 1. Пакет
        Package pkg = clazz.getPackage();
        System.out.println("Пакет: " + (pkg != null ? pkg.getName() : "default"));

        // 2. Модифікатори та заголовок
        int mods = clazz.getModifiers();
        System.out.print("Опис: " + Modifier.toString(mods) + " class " + clazz.getSimpleName());

        if (clazz.getSuperclass() != null) {
            System.out.println(" extends " + clazz.getSuperclass().getSimpleName());
        } else {
            System.out.println();
        }

        // 3. Поля
        System.out.println("\n[Оголошені поля]:");
        for (Field field : clazz.getDeclaredFields()) {
            System.out.println("  " + Modifier.toString(field.getModifiers()) + " " +
                    field.getType().getSimpleName() + " " + field.getName());
        }

        // 4. Конструктори
        System.out.println("\n[Конструктори]:");
        for (Constructor<?> c : clazz.getDeclaredConstructors()) {
            System.out.print("  " + Modifier.toString(c.getModifiers()) + " " + clazz.getSimpleName() + "(");
            Class<?>[] params = c.getParameterTypes();
            for (int i = 0; i < params.length; i++) {
                System.out.print(params[i].getSimpleName() + (i < params.length - 1 ? ", " : ""));
            }
            System.out.println(")");
        }

        // 5. Методи
        System.out.println("\n[Методи класу]:");
        for (Method m : clazz.getDeclaredMethods()) {
            System.out.print("  " + Modifier.toString(m.getModifiers()) + " " +
                    m.getReturnType().getSimpleName() + " " + m.getName() + "(");
            Class<?>[] params = m.getParameterTypes();
            for (int i = 0; i < params.length; i++) {
                System.out.print(params[i].getSimpleName() + (i < params.length - 1 ? ", " : ""));
            }
            System.out.println(")");
        }
    }
}