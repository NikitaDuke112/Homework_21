package app;

public class ArrayUtils {
    @MethodInfo(
            methodName = "sumArray",
            returnType = "int",
            description = "Calculates the sum in array."
    )
    @Author(name = "Nikita", surname = "Klochkov")
    public int sum(int[] array) {
        int sum = 0;

        for (int value : array) {
            sum += value;
        }

        return sum;
    }

    @MethodInfo(
            methodName = "multiArray",
            returnType = "int",
            description = "Calculates the multiplication in array."
    )
    @Author(name = "Nikita", surname = "Klochkov")
    public int multi(int[] array) {
        int multi = 1;

        for (int value : array) {
            multi *= value;
        }

        return multi;
    }
}
