package app;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws InvocationTargetException, IllegalAccessException {
        Class<?> arrayUtilsClass = ArrayUtils.class;

        for (Method method : arrayUtilsClass.getDeclaredMethods()) {
            System.out.println("Method: " + method.getName() + "\n");

            if (method.isAnnotationPresent(MethodInfo.class)) {
                MethodInfo methodInfo = method.getAnnotation(MethodInfo.class);
                System.out.println("Method Info:");
                System.out.println("Name: " + methodInfo.methodName());
                System.out.println("Return Type: " + methodInfo.returnType());
                System.out.println("Description: " + methodInfo.description());
            }

            if (method.isAnnotationPresent(Author.class)) {
                Author author = method.getAnnotation(Author.class);
                System.out.println("Author Info:");
                System.out.println("Author: " + author.name() + " " + author.surname());
            }

            ArrayUtils utils = new ArrayUtils();
            int[] data = {1, 2, 3, 4, 5};
            System.out.println("Example method");
            if (method.getName().equals("sum")) {
                int sum = (int) method.invoke(utils, data);
                System.out.println("Sum of array " + Arrays.toString(data) + " is " + sum);
            } else if (method.getName().equals("multi")) {
                int multi = (int) method.invoke(utils, data);
                System.out.println("Multi of array " + Arrays.toString(data) + " is " + multi);
            }

            System.out.println();
        }
    }
}
