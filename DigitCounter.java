public class DigitCounter {
    public static void main(String[] args) {
        int number = 12345678;
        int count = 0;
        while (number != 0) {
            number /= 10;  // Last digit remove karo
            count++;
        }
        System.out.println("Number of digits: " + count);
    }
}
