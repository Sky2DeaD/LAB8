public class MathOperations {

    public int findMinPositive(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array is empty");
        }
        int minVal = arr[0];
        for (int x : arr) {
            if (x <= 0) {
                throw new IllegalArgumentException("All elements must be positive");
            }
            if (x < minVal) {
                minVal = x;
            }
        }
        return minVal;
    }

    public int sumNegative(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array is empty");
        }
        int sum = 0;
        for (int x : arr) {
            if (x >= 0) {
                throw new IllegalArgumentException("All elements must be negative");
            }
            sum += x;
        }
        return sum;
    }

    public long fibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Index cannot be negative");
        }
        if (n == 0) return 0;
        if (n == 1) return 1;
        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            long next = a + b;
            a = b;
            b = next;
        }
        return b;
    }

    public double calcCurrent(double voltage, double resistance) {
        if (resistance <= 0.0) {
            throw new IllegalArgumentException("Resistance must be greater than zero");
        }
        return voltage / resistance;
    }
}
