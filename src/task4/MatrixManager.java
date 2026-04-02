package task4;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MatrixManager {
    public static Object resizeArray(Object oldArray, int newSize) {
        int oldSize = Array.getLength(oldArray);
        Class<?> elementType = oldArray.getClass().getComponentType();
        Object newArray = Array.newInstance(elementType, newSize);
        int preserveLength = Math.min(oldSize, newSize);
        if (preserveLength > 0) System.arraycopy(oldArray, 0, newArray, 0, preserveLength);
        return newArray;
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3};
        numbers = (int[]) resizeArray(numbers, 5);
        System.out.println("Розширений масив: " + Arrays.toString(numbers));
    }
}