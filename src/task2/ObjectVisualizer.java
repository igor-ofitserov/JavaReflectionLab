package task2;

import java.lang.reflect.*;
import java.util.Scanner;

public class ObjectVisualizer {
    public static void inspect(Object obj) throws IllegalAccessException {
        Class<?> clazz = obj.getClass();
        System.out.println("Об'єкт типу: " + clazz.getName());

        System.out.println("\n[Стан полів]:");
        Field[] fields = clazz.getDeclaredFields();
        for (Field f : fields) {
            f.setAccessible(true); // Дозволяє бачити приватні поля
            System.out.println(f.getName() + " = " + f.get(obj));
        }

        System.out.println("\n[Доступні методи без параметрів]:");
        Method[] methods = clazz.getDeclaredMethods();
        for (int i = 0; i < methods.length; i++) {
            if (methods[i].getParameterCount() == 0 && Modifier.isPublic(methods[i].getModifiers())) {
                System.out.println(i + ") " + methods[i].getName());
            }
        }
    }

    public static void main(String[] args) throws Exception {
        DataContainer container = new DataContainer();
        inspect(container);
    }
}