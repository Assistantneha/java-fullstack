public class ArrayOperations {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50, 60};
        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }
        System.out.println("Sum of array elements: " + sum);
    }
}
